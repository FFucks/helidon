package com.ffucks;

import io.helidon.webserver.WebServer;
import io.helidon.webserver.http.HttpRouting;

import java.util.function.Consumer;

public class Application {

    public static void main(String[] args) {

        UserService userService = new UserService();

        WebServer server = WebServer.builder()
                .routing((Consumer<HttpRouting.Builder>) routing())
                .port(8080)
                .build();

        server.start();

        System.out.println("Helidon running on http://localhost:8080");
    }

    private static HttpRouting routing() {

        UserService userService = new UserService();

        return HttpRouting.builder()
                .get("/users", userService.getUsers())
                .post("/users", userService.createUser())
                .build();
    }
}
