package com.example.socketFunctions

import io.ktor.websocket.CloseReason
import io.ktor.websocket.Frame
import io.ktor.websocket.WebSocketSession
import io.ktor.websocket.close
import io.ktor.websocket.readText

suspend fun Calculadora(session: WebSocketSession){
    session.send(Frame.Text("Escribe dos numeros"))
    for (frame in session.incoming) {
        if (frame is Frame.Text) {
            var datos : String = frame.readText().trim()
            println(datos)
            var result = 0
            var num1 = 0
            var num2 = 0
            if(datos.contains("+")) {
                val lista = datos.split("+")
                num1 = lista[0].toInt()
                num2 = lista[1].toInt()
                result = num1+num2
            }else if(datos.contains("/")){
                val lista = datos.split("/")
                num1 = lista[0].toInt()
                num2 = lista[1].toInt()
                result = num1+num2
            }
            println(result)
            session.send(Frame.Text("Resultdo es "+result.toString()))
        }
    }
}

