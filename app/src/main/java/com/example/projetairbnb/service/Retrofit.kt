import com.example.projetairbnb.service.PaymentApi
import com.example.projetairbnb.service.ApartmentService
import com.example.projetairbnb.service.ImageApi
import com.example.projetairbnb.service.NotificationApi
import com.example.projetairbnb.service.ReservationService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object RetrofitInstance {
    const val BASE_URL = "https://winning-sheep-only.ngrok-free.app/"

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(createOkHttpClient()) // Client HTTP avec timeouts
            .build()
    }

    private fun createOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    // .addHeader("Authorization", "Bearer YOUR_TOKEN")
                    .addHeader("Content-Type", "application/json")
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    val paymentApi: PaymentApi by lazy {
        retrofit.create(PaymentApi::class.java)
    }

    val apartmentApi: ApartmentService by lazy {
        retrofit.create(ApartmentService::class.java)
    }
    val notificationApi: NotificationApi by lazy {
        retrofit.create(NotificationApi::class.java)
    }

    val imageApi: ImageApi by lazy {
        retrofit.create(ImageApi::class.java)
    }
    val reservationApi: ReservationService by lazy {
        retrofit.create(ReservationService::class.java)
    }
}