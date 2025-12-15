package com.fit2081.assignment3.data

import android.content.Context
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import com.fit2081.assignment3.data.daos.UserDao
import com.fit2081.assignment3.data.daos.FoodIntakeDao
import com.fit2081.assignment3.data.daos.GenAiTipDao
import com.fit2081.assignment3.data.entities.GenAiTip
import com.fit2081.assignment3.data.entities.User
import com.fit2081.assignment3.data.entities.FoodIntake
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * The Room database for NutriTrack.
 *
 * On first creation, it seeds the [User] table by reading the provided CSV
 * (users.csv) exactly once.
 *
 * **AI Declaration:**
 * This class and its CSV ↔ entity mappings were generated
 * with AI assistance (ChatGPT) to faithfully mirror the CSV header fields.
 */
@Database(entities = [User::class, FoodIntake::class, GenAiTip::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun foodIntakeDao(): FoodIntakeDao
    abstract fun genAiTipDao(): GenAiTipDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(ctx: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(ctx).also { INSTANCE = it }
            }

        private val _onSeedDone = CompletableDeferred<Unit>()

        private fun buildDatabase(ctx: Context) =
            Room.databaseBuilder(ctx, AppDatabase::class.java, "nutritrack.db")
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            INSTANCE?.let { database ->
                                seedFromCsv(ctx, database.userDao())
                            }
                            _onSeedDone.complete(Unit)
                        }
                    }
                })
                .build()

        private suspend fun seedFromCsv(ctx: Context, userDao: UserDao) {
            val users = mutableListOf<User>()
            BufferedReader(InputStreamReader(ctx.assets.open("users.csv"))).useLines { lines ->
                lines.drop(1).forEach { line ->
                    val cols = line.split(",")
                    users += User(
                        userId                             = cols[1].trim(),
                        phoneNumber                        = cols[0].trim(),
                        name                               = "",
                        sex                                = cols[2].trim(),
                        password                           = "",

                        heifaTotalScoreMale                = cols[3].toFloat(),
                        heifaTotalScoreFemale              = cols[4].toFloat(),
                        discretionaryHeifaScoreMale        = cols[5].toFloat(),
                        discretionaryHeifaScoreFemale      = cols[6].toFloat(),
                        discretionaryServeSize             = cols[7].toFloat(),

                        vegetablesHeifaScoreMale           = cols[8].toFloat(),
                        vegetablesHeifaScoreFemale         = cols[9].toFloat(),
                        vegetablesWithLegumesServeSize     = cols[10].toFloat(),
                        legumesAllocatedVegetables         = cols[11].toFloat(),
                        vegetablesVariationScore           = cols[12].toFloat(),
                        vegetablesCruciferous              = cols[13].toFloat(),
                        vegetablesTuberAndBulb             = cols[14].toFloat(),
                        vegetablesOther                    = cols[15].toFloat(),
                        legumes                            = cols[16].toFloat(),
                        vegetablesGreen                    = cols[17].toFloat(),
                        vegetablesRedAndOrange             = cols[18].toFloat(),

                        fruitHeifaScoreMale                = cols[19].toFloat(),
                        fruitHeifaScoreFemale              = cols[20].toFloat(),
                        fruitServeSize                     = cols[21].toFloat(),
                        fruitVariationScore                = cols[22].toFloat(),
                        fruitPome                          = cols[23].toFloat(),
                        fruitTropicalAndSubtropical        = cols[24].toFloat(),
                        fruitBerry                         = cols[25].toFloat(),
                        fruitStone                         = cols[26].toFloat(),
                        fruitCitrus                        = cols[27].toFloat(),
                        fruitOther                         = cols[28].toFloat(),

                        grainsCerealsHeifaScoreMale        = cols[29].toFloat(),
                        grainsCerealsHeifaScoreFemale      = cols[30].toFloat(),
                        grainsCerealsServeSize             = cols[31].toFloat(),
                        grainsCerealsNonWholeGrains        = cols[32].toFloat(),

                        wholeGrainsHeifaScoreMale          = cols[33].toFloat(),
                        wholeGrainsHeifaScoreFemale        = cols[34].toFloat(),
                        wholeGrainsServeSize               = cols[35].toFloat(),

                        meatAlternativesHeifaScoreMale     = cols[36].toFloat(),
                        meatAlternativesHeifaScoreFemale   = cols[37].toFloat(),
                        meatAlternativesWithLegumesServeSize = cols[38].toFloat(),
                        legumesAllocatedMeatAlternatives   = cols[39].toFloat(),

                        dairyAlternativesHeifaScoreMale    = cols[40].toFloat(),
                        dairyAlternativesHeifaScoreFemale  = cols[41].toFloat(),
                        dairyAlternativesServeSize         = cols[42].toFloat(),

                        sodiumHeifaScoreMale               = cols[43].toFloat(),
                        sodiumHeifaScoreFemale             = cols[44].toFloat(),
                        sodiumMgMilligrams                 = cols[45].toFloat(),

                        alcoholHeifaScoreMale              = cols[46].toFloat(),
                        alcoholHeifaScoreFemale            = cols[47].toFloat(),
                        alcoholStandardDrinks              = cols[48].toFloat(),

                        waterHeifaScoreMale                = cols[49].toFloat(),
                        waterHeifaScoreFemale              = cols[50].toFloat(),
                        water                              = cols[51].toFloat(),
                        waterTotalMl                       = cols[52].toFloat(),
                        beverageTotalMl                    = cols[53].toFloat(),

                        sugarHeifaScoreMale                = cols[54].toFloat(),
                        sugarHeifaScoreFemale              = cols[55].toFloat(),
                        sugar                              = cols[56].toFloat(),

                        saturatedFatHeifaScoreMale         = cols[57].toFloat(),
                        saturatedFatHeifaScoreFemale       = cols[58].toFloat(),
                        saturatedFat                       = cols[59].toFloat(),

                        unsaturatedFatHeifaScoreMale       = cols[60].toFloat(),
                        unsaturatedFatHeifaScoreFemale     = cols[61].toFloat(),
                        unsaturatedFatServeSize            = cols[62].toFloat()
                    )
                }
            }
            userDao.insertAll(users)
        }
    }
}