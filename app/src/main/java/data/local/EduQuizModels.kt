package com.kelompok4.eduquiz.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

@Entity(tableName = "soal")
data class SoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val pertanyaan: String,
    val opsiA: String,
    val opsiB: String,
    val opsiC: String,
    val opsiD: String,
    val jawabanBenar: String, // "A", "B", "C", atau "D"
    val bobot: Int = 1
)

@Entity(tableName = "hasil_ujian")
data class HasilUjianEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val namaPeserta: String,
    val nimPeserta: String = "",
    val jumlahBenar: Int,
    val totalSoal: Int,
    val nilai: Double, // skala 0.0 - 100.0
    val tanggalMillis: Long
)

@Dao
interface SoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSoal(soal: SoalEntity): Long

    @Query("SELECT * FROM soal ORDER BY id DESC")
    suspend fun getAllSoal(): List<SoalEntity>

    @Query("DELETE FROM soal WHERE id = :id")
    suspend fun deleteSoalById(id: Long)
}

@Dao
interface HasilUjianDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHasil(hasil: HasilUjianEntity): Long

    @Query("SELECT * FROM hasil_ujian ORDER BY nilai DESC, tanggalMillis DESC")
    suspend fun getAllHasilDesc(): List<HasilUjianEntity>

    @Query("DELETE FROM hasil_ujian")
    suspend fun deleteAllHasil()
}

@Database(
    entities = [SoalEntity::class, HasilUjianEntity::class],
    version = 2,
    exportSchema = false
)
abstract class EduQuizDatabase : RoomDatabase() {
    abstract fun soalDao(): SoalDao
    abstract fun hasilUjianDao(): HasilUjianDao

    companion object {
        @Volatile
        private var INSTANCE: EduQuizDatabase? = null

        fun getInstance(context: Context): EduQuizDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    EduQuizDatabase::class.java,
                    "eduquiz_smart_exam.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}