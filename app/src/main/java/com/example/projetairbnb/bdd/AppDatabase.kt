import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.projetairbnb.bdd.Converters
import com.example.projetairbnb.bdd.dao.ApartmentDao
import com.example.projetairbnb.bdd.dao.ConversationDao
import com.example.projetairbnb.bdd.dao.LocationDao
import com.example.projetairbnb.bdd.dao.MessageDao
import com.example.projetairbnb.bdd.dao.UserDao
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.bdd.entity.ConversationEntity
import com.example.projetairbnb.bdd.entity.LocationEntity
import com.example.projetairbnb.bdd.entity.MessageEntity
import com.example.projetairbnb.bdd.entity.UserEntity


@Database(
    entities = [
        ApartmentEntity::class,
        ConversationEntity::class,
        LocationEntity::class,
        MessageEntity::class,
        UserEntity::class,
    ], version = 9
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun apartmentDao(): ApartmentDao
    abstract fun conversationDao(): ConversationDao
    abstract fun locationDao(): LocationDao
    abstract fun messageDao(): MessageDao
    abstract fun userDao(): UserDao
}