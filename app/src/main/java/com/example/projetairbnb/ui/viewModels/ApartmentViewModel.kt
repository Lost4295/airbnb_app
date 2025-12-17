package com.example.projetairbnb.ui.viewModels

import android.content.Context
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.R
import com.example.projetairbnb.bdd.dao.ApartmentDao
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.service.ApartmentService
import com.example.projetairbnb.utils.NetworkUtils
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class ApartmentViewModel(
    private val dao: ApartmentDao,
    private val apiService: ApartmentService,
    private val context: Context
) : ViewModel() {

    private val _apartments = mutableStateListOf<ApartmentEntity>()
    var apartments = _apartments
    val user1Id = "GBtEwaoczEYpkI879eCH4FfWHwg2"
    val user2Id = "KZvpEdIYIARnHieX0trirjNCmLi2"

    // Hardcoded mock data for testing until database is ready
    private val mockApartments = listOf(
        ApartmentEntity(
            1,
            "Cozy Apartment in Paris",
            description = "A lovely apartment in the heart of Paris.",
            price = 120.0f,
            rating = 4.5f,
            images = listOf("terasseappartparis"),
            address = "123 Rue de Rivoli",
            city = "Paris",
            createdAt = System.currentTimeMillis(),
            host = user1Id
        ),
        ApartmentEntity(
            2,
            "Modern Loft in New York",
            description = "A stylish loft in downtown New York.",
            price = 200.0f,
            rating = 4.8f,
            images = listOf("terasseappartparis"),
            address = "456 Broadway",
            city = "New York",
            createdAt = System.currentTimeMillis(),
            host = user1Id

        ),
        ApartmentEntity(
            3,
            "Beach House in Miami",
            description = "A beautiful beach house with ocean views.",
            price = 250.0f,
            rating = 4.7f,
            images = listOf("terasseappartparis"),
            address = "789 Ocean Drive",
            city = "Miami",
            createdAt = System.currentTimeMillis(),
            host = user1Id

        ),
        ApartmentEntity(
            4,
            "Mountain Cabin in Denver",
            description = "A cozy cabin in the mountains.",
            price = 150.0f,
            rating = 4.6f,
            images = listOf("terasseappartparis"),
            address = "321 Mountain Road",
            city = "Denver",
            createdAt = System.currentTimeMillis(),
            host = user2Id

        ),
        ApartmentEntity(
            5,
            "Luxury Villa in Los Angeles",
            description = "A luxurious villa with a private pool.",
            price = 300.0f,
            rating = 4.9f,
            images = listOf("terasseappartparis"),
            address = "555 Sunset Blvd",
            city = "Los Angeles",
            createdAt = System.currentTimeMillis(),
            host = user2Id

        ),
        ApartmentEntity(
            6,
            "Charming Studio in Paris",
            description = "A charming studio near the Eiffel Tower.",
            price = 95.0f,
            rating = 4.3f,
            images = listOf("terasseappartparis"),
            address = "10 Avenue de la Bourdonnais",
            city = "Paris",
            createdAt = System.currentTimeMillis(),
            host = user2Id

        )
    )

    // État de chargement
    private val _isLoading = mutableStateOf(false)
    val isLoading = _isLoading

    // Message d'erreur
    private val _error = mutableStateOf<String?>(null)
    val error = _error

    // État du réseau
    private val _isOffline = mutableStateOf(false)
    val isOffline = _isOffline

    // Nombre de modifications en attente de synchronisation
    private val _pendingSyncCount = mutableStateOf(0)
    val pendingSyncCount = _pendingSyncCount

    init {
        loadApartments()
        updatePendingSyncCount()
    }

    // ========== CHARGEMENT DES DONNÉES ==========

    fun loadApartments() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            if (hasNetwork()) {
                // Mode ONLINE : Charger depuis l'API
                Log.d("LoadApartments", "Mode ONLINE : chargement depuis l'API")
                loadFromApi()
            } else {
                Log.d("LoadApartments", "Mode OFFLINE : chargement depuis Room")
                // Mode OFFLINE : Charger depuis Room
                _isOffline.value = true
                loadFromLocal()
            }

            _isLoading.value = false
        }
    }


    private suspend fun loadFromApi() {
        Log.d("LoadApartmentsGet", "test")

        try {
            val apiApartments = apiService.getApartments().data

            Log.d("LoadApartmentsGet", apiApartments.toString())

            // Succès : Mettre à jour Room avec les données de l'API
            dao.deleteAll()
            dao.insertAll(apiApartments)

            // Mettre à jour l'UI
            _apartments.clear()
            _apartments.addAll(apiApartments)

            _isOffline.value = false

        } catch (e: Exception) {
            Log.e("LoadApartmentsGet", e.toString())
            handleApiError(e)
            // Fallback sur les données locales
            loadFromLocal()
        }
    }

    private suspend fun loadFromLocal() {
        val localApartments = dao.getAll()
        _apartments.clear()

        if (localApartments.isEmpty()) {
            // Utiliser les données mock si aucune donnée locale n'est disponible
            _apartments.addAll(mockApartments)
            _error.value = "Mode démo - Données de démonstration affichées"
        } else {
            _apartments.addAll(localApartments)
            _error.value = "Mode hors ligne - Données locales affichées"
        }
    }

    // ========== AJOUTER UN APPARTEMENT ==========

    fun addApartment(apartment: ApartmentEntity) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            if (hasNetwork()) {
                // Mode ONLINE : Ajouter via l'API
                Log.d("AddApartment", "Mode ONLINE : ajout via l'API")
                try {
                    val addedApartment = apiService.addApartment(apartment)

                    // Sauvegarder dans Room
                    dao.insert(addedApartment)
                    _apartments.add(addedApartment)

                    _error.value = "Appartement ajouté avec succès"

                } catch (e: Exception) {
                    handleApiError(e)
                    Log.e("AddApartment", error.value!!)
                    Log.d("AddApartment", "Fallback : ajout local")
                    // Fallback : Sauvegarder localement
                    addApartmentLocally(apartment)
                }
            } else {
                // Mode OFFLINE : Sauvegarder localement
                Log.d("AddApartment", "Mode OFFLINE : ajout local")
                addApartmentLocally(apartment)
            }

            _isLoading.value = false
            updatePendingSyncCount()
        }
    }

    private suspend fun addApartmentLocally(apartment: ApartmentEntity) {
        val localApartment = apartment.copy(needsSync = true)
        val id: Long = dao.insert(localApartment)
        _apartments.add(localApartment.copy(id = id))

        _error.value = "Sauvegardé localement - Synchronisation en attente"
        _isOffline.value = true
    }

    // ========== METTRE À JOUR UN APPARTEMENT ==========

    fun updateApartment(apartment: ApartmentEntity) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            if (hasNetwork()) {
                // Mode ONLINE : Mettre à jour via l'API
                try {
                    apiService.updateApartment(apartment)

                    // Mettre à jour Room
                    dao.update(apartment.copy(needsSync = false))

                    // Mettre à jour l'UI
                    val index = _apartments.indexOfFirst { it.id == apartment.id }
                    if (index != -1) {
                        _apartments[index] = apartment.copy(needsSync = false)
                    }

                    _error.value = "Appartement modifié avec succès"

                } catch (e: Exception) {
                    handleApiError(e)
                    // Fallback : Mettre à jour localement
                    updateApartmentLocally(apartment)
                }
            } else {
                // Mode OFFLINE : Mettre à jour localement
                updateApartmentLocally(apartment)
            }

            _isLoading.value = false
            updatePendingSyncCount()
        }
    }

    private suspend fun updateApartmentLocally(apartment: ApartmentEntity) {
        val localApartment = apartment.copy(needsSync = true)
        dao.update(localApartment)

        val index = _apartments.indexOfFirst { it.id == apartment.id }
        if (index != -1) {
            _apartments[index] = localApartment
        }

        _error.value = "Modifié localement - Synchronisation en attente"
        _isOffline.value = true
    }

    // ========== SUPPRIMER UN APPARTEMENT ==========

    fun deleteApartment(apartment: ApartmentEntity) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            if (hasNetwork()) {
                // Mode ONLINE : Supprimer via l'API
                try {
                    apiService.deleteApartment(apartment.id)

                    // Supprimer de Room
                    dao.delete(apartment)
                    _apartments.remove(apartment)

                    _error.value = "Appartement supprimé avec succès"

                } catch (e: Exception) {
                    handleApiError(e)
                    // Fallback : Marquer comme supprimé localement
                    deleteApartmentLocally(apartment)
                }
            } else {
                // Mode OFFLINE : Marquer comme supprimé localement
                deleteApartmentLocally(apartment)
            }

            _isLoading.value = false
            updatePendingSyncCount()
        }
    }

    private suspend fun deleteApartmentLocally(apartment: ApartmentEntity) {
        if (apartment.needsSync && apartment.id.toInt() == 0) {
            // Si l'appartement n'a jamais été synchronisé, on peut le supprimer
            dao.delete(apartment)
            _apartments.remove(apartment)
        } else {
            // Sinon, marquer comme supprimé pour synchronisation future
            val deletedApartment = apartment.copy(
                isDeleted = true,
                needsSync = true
            )
            dao.update(deletedApartment)
            _apartments.remove(apartment)
        }

        _error.value = "Supprimé localement - Synchronisation en attente"
        _isOffline.value = true
    }

    // ========== SYNCHRONISATION ==========

    fun syncPendingChanges() {
        viewModelScope.launch {
            if (!hasNetwork()) {
                _error.value = "Pas de connexion - Impossible de synchroniser"
                return@launch
            }

            _isLoading.value = true
            _error.value = null

            try {
                val pendingApartments = dao.getPendingSync()
                var syncSuccess = 0
                var syncFailed = 0

                pendingApartments.forEach { apartment ->
                    try {
                        when {
                            // Appartement supprimé
                            apartment.isDeleted -> {
                                apiService.deleteApartment(apartment.id)
                                dao.delete(apartment)
                                syncSuccess++
                            }
                            // Nouvel appartement (pas encore sur le serveur)
                            apartment.id.toInt() == 0 -> {
                                val added = apiService.addApartment(apartment)
                                dao.delete(apartment)
                                dao.insert(added.copy(needsSync = false))
                                syncSuccess++
                            }
                            // Appartement modifié
                            else -> {
                                apiService.updateApartment(apartment)
                                dao.update(apartment.copy(needsSync = false))
                                syncSuccess++
                            }
                        }
                    } catch (e: Exception) {
                        syncFailed++
                        // Continuer avec les autres éléments
                    }
                }

                // Recharger les données après synchronisation
                loadFromApi()

                if (syncFailed == 0) {
                    _error.value = "Synchronisation réussie ($syncSuccess éléments)"
                } else {
                    _error.value = "Sync partielle : $syncSuccess OK, $syncFailed échecs"
                }

            } catch (e: Exception) {
                handleApiError(e)
            }

            _isLoading.value = false
            updatePendingSyncCount()
        }
    }

    // ========== RAFRAÎCHIR ==========

    fun refresh() {
        loadApartments()
    }

    // ========== GESTION DES ERREURS API ==========

    private fun handleApiError(exception: Exception) {
        _error.value = when (exception) {
            is UnknownHostException -> {
                _isOffline.value = true
                "Pas de connexion Internet"
            }

            is SocketTimeoutException -> {
                "Délai d'attente dépassé - Serveur trop lent"
            }

            is IOException -> {
                _isOffline.value = true
                "Erreur de connexion : ${exception.message}"
            }

            is HttpException -> {
                when (exception.code()) {
                    400 -> "Requête invalide (400)"
                    401 -> "Non autorisé - Vérifiez vos identifiants (401)"
                    403 -> "Accès refusé (403)"
                    404 -> "Ressource introuvable (404)"
                    500 -> "Erreur serveur (500)"
                    502 -> "Serveur indisponible (502)"
                    503 -> "Service temporairement indisponible (503)"
                    else -> "Erreur HTTP ${exception.code()}"
                }
            }

            else -> {
                "Erreur inattendue : ${exception.message}"
            }
        }
    }

    // ========== UTILITAIRES ==========

    private fun hasNetwork(): Boolean {
        return NetworkUtils.isNetworkAvailable(context)
    }

    private fun updatePendingSyncCount() {
        viewModelScope.launch {
            val count = dao.getPendingSync().size
            _pendingSyncCount.value = count
        }
    }

    fun filteredApartments(query: String): List<ApartmentEntity> {
        return if (query.isEmpty()) apartments
        else apartments.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true) ||
                    it.city.contains(query, ignoreCase = true)
        }
    }

    fun clearError() {
        _error.value = null
    }


}