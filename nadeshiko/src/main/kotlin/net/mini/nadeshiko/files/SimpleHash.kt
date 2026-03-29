package net.mini.nadeshiko.files

import java.io.File
import java.io.InputStream
import java.security.MessageDigest

object SimpleHash {
    fun sha256(file: File): String {
        return file.inputStream().use { sha256(it) }
    }

    fun sha256(input: InputStream): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val buffer = ByteArray(8192)
        var read = input.read(buffer)
        while (read != -1) {
            digest.update(buffer, 0, read)
            read = input.read(buffer)
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }
}