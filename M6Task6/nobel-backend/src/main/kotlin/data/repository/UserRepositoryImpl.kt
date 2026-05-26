package com.success.data.repository

import com.success.data.database.UserPrizesTable
import com.success.data.database.UsersTable
import com.success.data.database.PrizesTable
import com.success.domain.model.NobelPrize
import com.success.domain.model.User
import com.success.domain.repository.UserRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.time.LocalDateTime

class UserRepositoryImpl : UserRepository {

    override suspend fun findByUsername(username: String): User? = newSuspendedTransaction {
        UsersTable.selectAll().where { UsersTable.username eq username }
            .firstOrNull()
            ?.let { row ->
                User(
                    id = row[UsersTable.id],
                    username = row[UsersTable.username],
                    passwordHash = row[UsersTable.passwordHash],
                    role = row[UsersTable.role]
                )
            }
    }

    override suspend fun getUserFavorites(username: String): List<NobelPrize> = newSuspendedTransaction {
        val user = findByUsername(username) ?: return@newSuspendedTransaction emptyList()

        (UserPrizesTable innerJoin PrizesTable)
            .selectAll().where { UserPrizesTable.userId eq user.id }
            .map { row ->
                NobelPrize(
                    awardYear = row[PrizesTable.awardYear],
                    category = row[PrizesTable.category],
                    categoryFullName = row[PrizesTable.fullName] ?: row[PrizesTable.category],
                    laureates = emptyList()
                )
            }
    }

    override suspend fun addFavorite(username: String, prizeId: String): Boolean = newSuspendedTransaction {
        val user = findByUsername(username) ?: return@newSuspendedTransaction false

        val prizeExists = PrizesTable.selectAll().where { PrizesTable.id eq prizeId }.any()
        if (!prizeExists) return@newSuspendedTransaction false

        UserPrizesTable.insertIgnore {
            it[userId] = user.id
            it[this.prizeId] = prizeId
            it[addedAt] = LocalDateTime.now()
        }
        true
    }

    override suspend fun removeFavorite(username: String, prizeId: String) = newSuspendedTransaction {
        val user = findByUsername(username) ?: return@newSuspendedTransaction

        UserPrizesTable.deleteWhere {
            (userId eq user.id) and (UserPrizesTable.prizeId eq prizeId)
        }
    }
}