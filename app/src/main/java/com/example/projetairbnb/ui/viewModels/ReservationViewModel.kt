package com.example.projetairbnb.ui.viewModels

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.bdd.dao.LocationDao
import com.example.projetairbnb.bdd.entity.LocationEntity
import com.example.projetairbnb.repositories.FirebaseChatRepository
import com.example.projetairbnb.service.ReservationService
import com.example.projetairbnb.bdd.NetworkUtils
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class ReservationViewModel(
    private val dao: LocationDao,
    private val apiService: ReservationService,
    private val context: Context
) : ViewModel() {

    companion object {
        private const val TAG = "ReservationViewModel"
    }

    private val _reservations = mutableStateListOf<LocationEntity>()
    val reservations = _reservations

    private val _isLoading = mutableStateOf(false)
    val isLoading = _isLoading

    private val _error = mutableStateOf<String?>(null)
    val error = _error

    private val _isOffline = mutableStateOf(false)
    val isOffline = _isOffline

    private val _reservationSuccess = mutableStateOf(false)
    val reservationSuccess = _reservationSuccess

    // Draft reservation for payment flow
    private var draftReservation: LocationEntity? = null

    fun verifyAndSetDraft(
        apartmentId: Long,
        startDate: Long,
        endDate: Long,
        userId: String,
        adults: Int,
        kids: Int,
        babies: Int,
        price: Float,
        host: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (endDate <= startDate) {
                onError("Check-out date must be after check-in date")
                return@launch
            }
            _isLoading.value = true
            val existingReservations = dao.getByApartmentId(apartmentId)
            val hasOverlap = existingReservations.any { existing ->
                // Check if new range overlaps with existing range
                // (StartA <= EndB) and (EndA >= StartB)
                val overlap = (startDate < existing.endDate) && (endDate > existing.startDate)
                overlap
            }

            if (hasOverlap) {
                onError("These dates are already booked.")
            } else {
                draftReservation = LocationEntity(
                    apartmentId = apartmentId,
                    startDate = startDate,
                    endDate = endDate,
                    userId = userId,
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis(),
                    adults = adults,
                    kids = kids,
                    babies = babies,
                    price = price,
                    host = host
                )
                Log.d(TAG, "verifyAndSetDraft: Draft set for apartment $apartmentId")
                onSuccess()
            }
            _isLoading.value = false
        }
    }

    fun confirmDraftReservation(id:String) {
        draftReservation?.let { reservation ->
            Log.d(TAG, "confirmDraftReservation: Creating reservation from draft")
            val cid = listOf(id, reservation.host).sorted().joinToString("_")


            FirebaseChatRepository().createConversation(cid, listOf(id, reservation.host))
            createReservation(
               apartmentId = reservation.apartmentId,
               startDate = reservation.startDate,
               endDate = reservation.endDate,
               userId = reservation.userId,
               adults = reservation.adults,
               kids = reservation.kids,
               babies = reservation.babies,
               price = reservation.price,
                host = reservation.host
            )
            draftReservation = null // Clear draft
        } ?: Log.e(TAG, "confirmDraftReservation: No draft found!")
    }

    // ========== CREATE RESERVATION ==========

    fun createReservation(
        apartmentId: Long,
        startDate: Long,
        endDate: Long,
        userId: String,
        adults: Int,
        kids: Int,
        babies: Int,
        price: Float,
        host: String
    ) {
        Log.d(TAG, "createReservation: Starting reservation creation")
        Log.d(TAG, "createReservation: apartmentId=$apartmentId, startDate=$startDate, endDate=$endDate")
        Log.d(TAG, "createReservation: userId=$userId, adults=$adults, kids=$kids, babies=$babies, price=$price")

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _reservationSuccess.value = false

            val currentTime = System.currentTimeMillis()
            val reservation = LocationEntity(
                apartmentId = apartmentId,
                startDate = startDate,
                endDate = endDate,
                userId = userId,
                createdAt = currentTime,
                updatedAt = currentTime,
                adults = adults,
                kids = kids,
                babies = babies,
                price = price,
                host = host
            )
            Log.d(TAG, "createReservation: LocationEntity created: $reservation")

            if (hasNetwork()) {
                Log.d(TAG, "createReservation: Network available - calling API")
                try {
                    val createdReservation = apiService.createReservation(reservation)
                    Log.d(TAG, "createReservation: API success - response: $createdReservation")
                    
                    dao.insert(createdReservation)
                    Log.d(TAG, "createReservation: Saved to local database")
                    
                    _reservations.add(createdReservation)
                    _reservationSuccess.value = true
                    _error.value = "Reservation created successfully"
                    Log.d(TAG, "createReservation: Reservation completed successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "createReservation: API error - ${e.stackTraceToString()}", e)
                    handleApiError(e)
                    createReservationLocally(reservation)
                }
            } else {
                Log.d(TAG, "createReservation: No network - saving locally")
                createReservationLocally(reservation)
            }

            _isLoading.value = false
            Log.d(TAG, "createReservation: Finished - isLoading=false")
        }
    }

    private suspend fun createReservationLocally(reservation: LocationEntity) {
        Log.d(TAG, "createReservationLocally: Saving reservation to local DB")
        dao.insert(reservation)
        _reservations.add(reservation)
        _reservationSuccess.value = true
        _error.value = "Saved locally - Will sync when online"
        _isOffline.value = true
        Log.d(TAG, "createReservationLocally: Saved successfully, marked as offline")
    }

    // ========== LOAD RESERVATIONS ==========

    fun loadUserReservations(userId: String) {
        Log.d(TAG, "loadUserReservations: Loading reservations for userId=$userId")
        
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            if (hasNetwork()) {
                Log.d(TAG, "loadUserReservations: Network available - calling API")
                try {
                    val response = apiService.getReservationsByUser(userId)
                    Log.d(TAG, "loadUserReservations: API success - ${response.data.size} reservations")
                    
                    _reservations.clear()

                    _reservations.addAll(response.data)
                    _isOffline.value = false
                    Log.d(TAG, "loadUserReservations: Reservations loaded from API")
                } catch (e: Exception) {
                    Log.e(TAG, "loadUserReservations: API error - ${e.message}", e)
                    handleApiError(e)
                    loadFromLocal(userId)
                }
            } else {
                Log.d(TAG, "loadUserReservations: No network - loading from local DB")
                _isOffline.value = true
                loadFromLocal(userId)
            }

            _isLoading.value = false
            Log.d(TAG, "loadUserReservations: Finished - ${_reservations.size} reservations loaded")
        }
    }

    private suspend fun loadFromLocal(userId: String) {
        Log.d(TAG, "loadFromLocal: Loading from local DB for userId=$userId")
        val localReservations = dao.getByUserId(userId)
        Log.d(TAG, "loadFromLocal: Found ${localReservations.size} local reservations")
        _reservations.clear()
        _reservations.addAll(localReservations)
    }

    // ========== DELETE RESERVATION ==========

    fun deleteReservation(reservation: LocationEntity) {
        Log.d(TAG, "deleteReservation: Deleting reservation id=${reservation.id}")

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            if (hasNetwork()) {
                Log.d(TAG, "deleteReservation: Network available - calling API")
                try {
                    apiService.deleteReservation(reservation.id)
                    Log.d(TAG, "deleteReservation: API delete success")
                    _error.value = "Reservation cancelled successfully"
                } catch (e: Exception) {
                    Log.e(TAG, "deleteReservation: API error - ${e.message}", e)
                    _error.value = "Deleted locally (API unavailable)"
                    _isOffline.value = true
                }
                dao.delete(reservation)
                _reservations.remove(reservation)
                Log.d(TAG, "deleteReservation: Removed from local DB and list")
            } else {
                Log.d(TAG, "deleteReservation: No network - deleting locally only")
                dao.delete(reservation)
                _reservations.remove(reservation)
                _error.value = "Deleted locally"
                _isOffline.value = true
            }

            _isLoading.value = false
            Log.d(TAG, "deleteReservation: Finished")
        }
    }

    // ========== ERROR HANDLING ==========

    private fun handleApiError(exception: Exception) {
        Log.e(TAG, "handleApiError: Handling error - ${exception::class.simpleName}: ${exception.message}")
        
        _error.value = when (exception) {
            is UnknownHostException -> {
                _isOffline.value = true
                Log.e(TAG, "handleApiError: UnknownHostException - No internet")
                "No internet connection"
            }
            is SocketTimeoutException -> {
                Log.e(TAG, "handleApiError: SocketTimeoutException - Request timeout")
                "Request timeout - Server too slow"
            }
            is IOException -> {
                _isOffline.value = true
                Log.e(TAG, "handleApiError: IOException - ${exception.message}")
                "Connection error: ${exception.message}"
            }
            is HttpException -> {
                val code = exception.code()
                Log.e(TAG, "handleApiError: HttpException - code=$code")
                when (code) {
                    400 -> "Invalid request (400)"
                    401 -> "Unauthorized (401)"
                    403 -> "Access denied (403)"
                    404 -> "Not found (404)"
                    500 -> "Server error (500)"
                    else -> "HTTP error $code"
                }
            }
            else -> {
                Log.e(TAG, "handleApiError: Unknown error - ${exception.message}")
                "Unexpected error: ${exception.message}"
            }
        }
    }

    // ========== UTILITIES ==========

    private fun hasNetwork(): Boolean {
        val networkAvailable = NetworkUtils.isNetworkAvailable(context)
        Log.d(TAG, "hasNetwork: $networkAvailable")
        return networkAvailable
    }

    fun setError(message: String) {
        _error.value = message
    }
    /*
    fun clearError() {
        Log.d(TAG, "clearError: Clearing error message")
        _error.value = null
    }
    */
    fun resetSuccess() {
        Log.d(TAG, "resetSuccess: Resetting success state")
        _reservationSuccess.value = false
    }
}

