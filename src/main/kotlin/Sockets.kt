package com.example

import com.example.socketFunctions.Calculadora
import com.example.socketFunctions.Ping
import com.example.socketFunctions.SocketExample
import io.ktor.serialization.gson.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import java.time.Duration
import kotlin.time.Duration.Companion.seconds

fun Application.configureSockets() {
    install(WebSockets) {
        pingPeriod = 15.seconds
        timeout = 15.seconds
        maxFrameSize = Long.MAX_VALUE
        masking = false
    }
    routing {
        webSocket("/ws") { // websocketSession
            SocketExample(this)
        }
        webSocket("/ping") { // websocketSession
            Ping(this)
        }
        webSocket("/sum") { // websocketSession
            Calculadora(this)
        }
    }
}
