import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.projetairbnb.bdd.dao.ApartmentDao
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.bdd.presets.Converters


@Database(entities = [ApartmentEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun apartmentDao(): ApartmentDao
}