package com.izv.peticionhttp.model.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URI

class FileRepository {


    suspend fun httpGet(urlString: String): String {

        return withContext(Dispatchers.IO) {

            var response = ""

            var connection: HttpURLConnection? = null

            try {

                val url = URI.create(urlString).toURL()
                connection = url.openConnection() as HttpURLConnection

                connection.requestMethod = "GET"
                connection.connectTimeout = 1000
                connection.readTimeout = 1000
                connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)")

                response = connection.inputStream.bufferedReader().use { it.readText() }

            } finally {
                connection?.disconnect()
            }
            return@withContext response
        }
    }
}