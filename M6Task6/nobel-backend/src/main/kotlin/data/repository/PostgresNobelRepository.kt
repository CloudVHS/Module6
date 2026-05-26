package com.success.data.repository

import com.success.data.database.LaureatesTable
import com.success.data.database.PrizesTable
import com.success.data.database.PrizesTable.awardYear
import com.success.domain.model.Laureate
import com.success.domain.model.NobelPrize
import com.success.domain.repository.NobelRepository
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

class PostgresNobelRepository : NobelRepository {
    override suspend fun getAllPrizes(): List<NobelPrize> = newSuspendedTransaction {
        PrizesTable.selectAll().map { row ->
            NobelPrize(
                awardYear = row[PrizesTable.awardYear],
                category = row[PrizesTable.category],
                categoryFullName = row[PrizesTable.fullName] ?: row[PrizesTable.category],
                laureates = getLaureatesForPrize(row[PrizesTable.id])
            )
        }
    }

    override suspend fun getPrizeByYearAndCategory(year: String, category: String): NobelPrize? = newSuspendedTransaction {
        PrizesTable.selectAll().where { (awardYear eq year) and (PrizesTable.category eq category) }
            .firstOrNull()?.let { row ->
            NobelPrize(
                awardYear = row[PrizesTable.awardYear],
                category = row[PrizesTable.category],
                categoryFullName = row[PrizesTable.fullName] ?: row[PrizesTable.category],
                laureates = getLaureatesForPrize(row[PrizesTable.id])
            )
        }
    }

    override suspend fun getLaureatesByYearAndCategory(year: String, category: String): List<Laureate> = newSuspendedTransaction {
        val prizeId = PrizesTable.selectAll().where { (awardYear eq year) and (PrizesTable.category eq category) }.firstOrNull()?.get(PrizesTable.id) ?: return@newSuspendedTransaction emptyList()

        getLaureatesForPrize(prizeId)
    }

    private suspend fun getLaureatesForPrize(prizeId: String): List<Laureate> = newSuspendedTransaction {
        LaureatesTable.selectAll().where { LaureatesTable.prizeId eq prizeId }.map { row ->
            Laureate(
                id = row[LaureatesTable.id],
                fullName = row[LaureatesTable.fullName],
                motivation = row[LaureatesTable.motivation] ?: "",
                portion = row[LaureatesTable.portion] ?: ""
            )
        }
    }
}