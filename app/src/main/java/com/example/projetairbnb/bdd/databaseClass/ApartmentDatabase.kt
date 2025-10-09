import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projetairbnb.bdd.dao.ApartmentDao
import com.example.projetairbnb.bdd.entity.ApartmentEntity

@Database(entities = [ApartmentEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun apartmentDao(): ApartmentDao
}