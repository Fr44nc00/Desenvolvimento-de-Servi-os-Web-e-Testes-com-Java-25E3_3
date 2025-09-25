package org.example.controller;

import io.javalin.Javalin;
import io.javalin.http.Context;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Controller {
    public Controller(Javalin app) {
        app.get("/hello", this::hello);
        app.get("/status", this::status);
        app.post("/echo", this::echo);
        app.get("/saudacao/{nome}", this::saudacao);
    }

    public void hello(Context context) {
        context.result("Hello, Javalin!");
    }

    public void status(Context context) {
        String timestamp = ZonedDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        context.json(Map.of("status", "ok", "timestamp", timestamp));
    }

    public void echo(Context context) {
        Map<String, Object> requestBody = context.bodyAsClass(Map.class);
        context.json(requestBody);
    }

    public void saudacao(Context context) {
        String nome = context.pathParam("nome");
        context.json(Map.of("mensagem", "Olá, " + nome + "!"));
    }

}
