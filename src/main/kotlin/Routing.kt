package com.example

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/"){
            call.respondText("Hi Utpal")
        }
        post("/"){
            call.respondText("HI Krishna")
        }
        get("/users/{id}") {  //path parametar
        val id = call.parameters["id"]
        call.respondText("User ID: $id")

        get("/users/{userId}/orders/{orderId}"){ //Multipath parametar

            val userId=call.parameters["userId"]
            val orderId=call.parameters["orderId"]
            call.respondText("User:$userId, Order:$orderId") 
        }
        get("/search"){
            val name=call.request.queryParameters["name"]
            val page=call.request.queryParameters["page"]?.toIntOrNull()?:1
            call.respondText("Searching for: $name, Page: $page")
        }
        put("users/{id}"){
            call.respondText("Product ${call.parameters["id"]} update")
        }

        delete("users/{id}"){
            call.respondText("Product ${call.parameters["id"]} deleted")
        }
    
    }
}
}

  
      


