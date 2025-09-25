package org.example.controller;

import io.javalin.Javalin;
import io.javalin.http.Context;
import org.example.Mensalista;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.HashMap;

public class MensalistaController {
    Map<Integer, Mensalista> mensalistas = new HashMap<>();

    public MensalistaController(Javalin app) {
        Mensalista inicial = new Mensalista(1, "Mateus Franco");
        mensalistas.put(inicial.getMatricula(), inicial);

        app.get("/mensalista", this::chamarTodosMensalistas);
        app.get("/mensalista/{matricula}", this::chamarMensalistaPorMatricula);
        app.post("/mensalista/novo", this::inserirMensalista);
    }

    public void chamarTodosMensalistas(Context context) {
        List<Mensalista> lista = new ArrayList<>();
        for (Mensalista m : this.mensalistas.values()) {
            if (!m.isDeleted()) {
                lista.add(m);
            }
        }

        if (!lista.isEmpty()) {
            context.status(200).json(lista);
        } else {
            context.status(204).result("Nenhum mensalista encontrado.");
        }
    }

    public void chamarMensalistaPorMatricula(Context context) {
        String matriculaStr = context.pathParam("matricula");
        int matricula = Integer.parseInt(matriculaStr);
        Mensalista mensalista = mensalistas.get(matricula);

        if (mensalista != null) {
            context.status(200);
            context.json(mensalista);
        } else {
            context.status(204);
            context.result("Nenhum mensalista com a matrícula " + matricula + ".");
        }
    }

    public void inserirMensalista(Context context) {
        try {
            Map<String, Object> body = context.bodyAsClass(Map.class);
            if (body == null
                    || body.get("matricula") == null
                    || body.get("nome") == null
                    || body.get("nome").toString().isBlank()) {
                context.status(400).json(Map.of("error", "dados inválidos"));
                return;
            }

            int matricula;
            try {
                matricula = Integer.parseInt(body.get("matricula").toString());
            } catch (NumberFormatException e) {
                context.status(400).json(Map.of("error", "a matricula deve ser um inteiro"));
                return;
            }
            String nome = body.get("nome").toString();

            if (mensalistas.containsKey(matricula) && !mensalistas.get(matricula).isDeleted()) {
                context.status(409).json(Map.of("error", "matrícula já existe"));
                return;
            }

            Mensalista m = new Mensalista(matricula, nome);
            mensalistas.put(matricula, m);
            context.status(201).json(m);
        } catch (Exception e) {
            context.status(500).json(Map.of("error", "erro interno"));
        }
    }
}
