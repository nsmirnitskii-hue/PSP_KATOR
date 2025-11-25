package com.example.socketFunctions

import io.ktor.websocket.CloseReason
import io.ktor.websocket.Frame
import io.ktor.websocket.WebSocketSession
import io.ktor.websocket.close
import io.ktor.websocket.readText

suspend fun Ping(session: WebSocketSession) {
    for (frame in session.incoming) {
        if (frame is Frame.Text) {
            val text = frame.readText().trim()
            if (text.equals("Ping", ignoreCase = true)) {
                session.send(Frame.Text("Pong"))

            }
        }
    }
}