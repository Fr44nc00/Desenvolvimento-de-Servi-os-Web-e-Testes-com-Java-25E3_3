package org.example;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        JavalinServer js = new JavalinServer(7000);

        Javalin app = js.getApp();

        js.start();
    }
}