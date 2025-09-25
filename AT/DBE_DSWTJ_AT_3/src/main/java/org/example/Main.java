package org.example;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        JavalinServer js = new JavalinServer(7000);

        Javalin app = js.getApp();

        js.start();

        Thread.sleep(500);

        Client client = new Client();

        try {
            System.out.println("Inserindo mensalista:");
            System.out.println(client.inserirMensalista(2, "João Silva"));

            System.out.println("\nTodos os mensalistas:");
            System.out.println(client.chamarTodosMensalistas());

            System.out.println("\nBuscar mensalista matrícula 1:");
            System.out.println(client.chamarMensalistaPorMatricula(1));
        } catch (Exception e) {
            System.err.println("Ocorreu um erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}