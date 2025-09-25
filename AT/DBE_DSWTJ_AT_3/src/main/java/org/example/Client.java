package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URISyntaxException;

public class Client {
    private final String baseUrl = "http://localhost:7000";

    private HttpURLConnection gerarConn(String urlBase, String recurso, String metodo)
            throws URISyntaxException, IOException {
        String sUri = urlBase + recurso;
        URI uri = new URI(sUri);
        URL url = uri.toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(metodo);

        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Accept", "application/json");

        return conn;
    }

    private String tratarResposta(HttpURLConnection conn) throws IOException {
        BufferedReader br;
        if (conn.getResponseCode() >= 200 && conn.getResponseCode() < 300) {
            br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        } else {
            br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
        }

        StringBuilder sbResposta = new StringBuilder();
        String linha;
        while ((linha = br.readLine()) != null) {
            sbResposta.append(linha);
        }
        br.close();
        conn.disconnect();
        return sbResposta.toString();
    }

    private void configurarCorpo(HttpURLConnection conn, String corpo) throws IOException {
        conn.setDoOutput(true);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(corpo.getBytes());
            os.flush();
        }
    }

    public String chamarTodosMensalistas() throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarConn(baseUrl, "/mensalista", "GET");
        return tratarResposta(conn);
    }

    // GET /mensalista/{matricula}
    public String chamarMensalistaPorMatricula(int matricula) throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarConn(baseUrl, "/mensalista/" + matricula, "GET");
        return tratarResposta(conn);
    }

    // POST /mensalista/novo
    public String inserirMensalista(int matricula, String nome) throws IOException, URISyntaxException {
        HttpURLConnection conn = gerarConn(baseUrl, "/mensalista/novo", "POST");

        // Cria o corpo JSON
        String corpo = String.format("{\"matricula\": %d, \"nome\": \"%s\"}", matricula, nome);
        configurarCorpo(conn, corpo);

        return tratarResposta(conn);
    }
}
