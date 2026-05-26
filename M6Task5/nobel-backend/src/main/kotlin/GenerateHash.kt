package com.success

import at.favre.lib.crypto.bcrypt.BCrypt

fun main() {
    val hash = BCrypt.withDefaults().hashToString(12, "admin".toCharArray())
    println(hash)
}
