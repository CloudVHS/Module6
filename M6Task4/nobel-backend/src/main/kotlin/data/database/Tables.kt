package com.success.data.database

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime

object UsersTable : Table("users") {
    val id = integer("id").autoIncrement()
    val username = varchar("username", 100)
    val passwordHash = varchar("password_hash", 255)
    val role = varchar("role", 50).default("user")
    override val primaryKey = PrimaryKey(id)
}

object PrizesTable : Table("prizes") {
    val id = varchar("id", 50)
    val awardYear = varchar("award_year", 4)
    val category = varchar("category", 50)
    val fullName = varchar("full_name", 255).nullable()
    val motivation = text("motivation").nullable()
    val detailLink = text("detail_link").nullable()
    override val primaryKey = PrimaryKey(id)
}

object LaureatesTable : Table("laureates") {
    val id = varchar("id", 50)
    val prizeId = varchar("prize_id", 50).references(PrizesTable.id)
    val fullName = varchar("full_name", 255)
    val portion = varchar("portion", 10).nullable()
    val motivation = text("motivation").nullable()
    val portraitUrl = text("portrait_url").nullable()
    override val primaryKey = PrimaryKey(id)
}

object UserPrizesTable : Table("user_prizes") {
    val userId = integer("user_id").references(UsersTable.id)
    val prizeId = varchar("prize_id", 50).references(PrizesTable.id)
    val addedAt = datetime("added_at")
    override val primaryKey = PrimaryKey(userId, prizeId)
}