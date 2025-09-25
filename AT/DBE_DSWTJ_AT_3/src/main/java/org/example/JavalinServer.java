package org.example;

import io.javalin.Javalin;

public class JavalinServer {
    private Javalin app;
    private int port = 7000;

    public JavalinServer() {
        this.app = Javalin.create();
        new MensalistaController(this.getApp());
    }

    public JavalinServer(int port) {
        this();
        this.port = port;
    }

    public void start() {
        this.app.start(this.port);
    }

    public Javalin getApp() {
        return app;
    }

}
