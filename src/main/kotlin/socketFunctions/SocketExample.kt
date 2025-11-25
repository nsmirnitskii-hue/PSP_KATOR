package com.example.socketFunctions

import io.ktor.websocket.CloseReason
import io.ktor.websocket.Frame
import io.ktor.websocket.WebSocketSession
import io.ktor.websocket.close
import io.ktor.websocket.readText

suspend fun SocketExample(session: WebSocketSession) {
    for (frame in session.incoming) {
        if (frame is Frame.Text) {
            val text = frame.readText().trim()
            session.send(Frame.Text("Has dicho: $text"))
            if (text.equals("adios", ignoreCase = true)) {
                session.close(CloseReason(CloseReason.Codes.NORMAL, "Cliente ha dicho adios"))
            }
        }
    }
}