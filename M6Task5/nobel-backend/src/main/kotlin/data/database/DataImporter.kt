package com.success.data.database

import com.success.data.remote.NobelApiService
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.insertIgnore
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

class DataImporter {
    private val apiService = NobelApiService()

    suspend fun importPrizes() {
        val response = apiService.fetchPrizes()
        val prizes = response.nobelPrizes
        println("Awards received: ${prizes.size}")

        newSuspendedTransaction {
            prizes.forEach { prize ->
                val generatedId = "${prize.awardYear}_${prize.category?.en ?: "unknown"}"

                println("Inserted: ID=$generatedId, Year=${prize.awardYear}")

                PrizesTable.insert {
                    it[id] = generatedId
                    it[awardYear] = prize.awardYear
                    it[category] = prize.category?.en ?: ""
                    it[fullName] = prize.fullName?.en
                    it[motivation] = prize.motivation
                }

                prize.laureates?.forEach { laureate ->
                    LaureatesTable.insertIgnore {
                        it[this.id] = laureate.id.ifEmpty { "${generatedId}_${laureate.fullName?.en?.take(20)}" }
                        it[prizeId] = generatedId
                        it[fullName] = laureate.fullName?.en ?: "Unknown"
                        it[portion] = laureate.portion
                        it[motivation] = laureate.motivation?.en
                        it[portraitUrl] = laureate.portraitUrl
                    }
                }
            }
            println("Import completed!")
        }
    }
}