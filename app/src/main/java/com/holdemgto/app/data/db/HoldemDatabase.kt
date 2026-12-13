package com.holdemgto.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.holdemgto.app.data.GtoPreflopRepository
import com.holdemgto.app.model.Position
import com.holdemgto.app.model.PreflopScenario
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Database(
    entities = [PreflopSpotEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HoldemDatabase : RoomDatabase() {
    abstract fun preflopSpotDao(): PreflopSpotDao

    companion object {
        const val EXPECTED_SPOT_COUNT = 9126 // 3 stacks x 6 positions x 3 scenarios x 169 hands
        private val seedMutex = Mutex()

        @Volatile
        private var INSTANCE: HoldemDatabase? = null

        fun getInstance(context: Context): HoldemDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HoldemDatabase::class.java,
                    "holdem_gto.db"
                ).build().also { INSTANCE = it }
            }
        }

        // 프로세스 수명 동안 시딩 완료를 캐시해 매트릭스 로드/연습 스팟 로드마다
        // COUNT 쿼리를 다시 날리지 않는다. 캐시된 카운트는 시딩 완료 시점 값이다.
        @Volatile
        private var seededCount: Int = -1

        suspend fun ensureSeeded(db: HoldemDatabase): Int {
            seededCount.takeIf { it >= EXPECTED_SPOT_COUNT }?.let { return it }
            val dao = db.preflopSpotDao()
            val current = dao.countAll()
            if (current >= EXPECTED_SPOT_COUNT) {
                seededCount = current
                return current
            }

            return seedMutex.withLock {
                seededCount.takeIf { it >= EXPECTED_SPOT_COUNT }?.let { return@withLock it }
                val recheck = dao.countAll()
                if (recheck >= EXPECTED_SPOT_COUNT) {
                    seededCount = recheck
                    return@withLock recheck
                }

                val allSpots = ArrayList<PreflopSpotEntity>(EXPECTED_SPOT_COUNT)
                for (stack in GtoPreflopRepository.SUPPORTED_STACKS) {
                    for (pos in Position.entries) {
                        for (sc in PreflopScenario.entries) {
                            val matrix = GtoPreflopRepository.getMatrix(sc, pos, stackBb = stack)
                            for (cell in matrix) {
                                allSpots.add(
                                    PreflopSpotEntity(
                                        stackBb = stack,
                                        position = pos.name,
                                        scenario = sc.name,
                                        handLabel = cell.label,
                                        row = cell.row,
                                        col = cell.col,
                                        highRankIdx = cell.highRank.idx,
                                        lowRankIdx = cell.lowRank.idx,
                                        handType = cell.handType.name,
                                        combos = cell.combos,
                                        raiseFreq = cell.freq.raise,
                                        callFreq = cell.freq.call,
                                        foldFreq = cell.freq.fold,
                                        note = cell.note
                                    )
                                )
                            }
                        }
                    }
                }
                dao.insertAll(allSpots)
                dao.countAll().also { seededCount = it }
            }
        }
    }
}
