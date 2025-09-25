package org.example;

import io.javalin.Javalin;
import org.example.controller.Controller;
import org.example.controller.MensalistaController;

public class JavalinServer {
    private Javalin app;
    private int port = 7000;

    public JavalinServer() {
        this.app = Javalin.create();
        new Controller(this.getApp());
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
