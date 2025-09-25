import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.testtools.JavalinTest;
import okhttp3.Response;
import org.example.JavalinServer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MensalistaTest {
    private final ObjectMapper mapper = new ObjectMapper();
    
    @Test
    void testandoEndpointHello() {
        JavalinTest.test(new JavalinServer().getApp(), (server, client) -> {
            var resp = client.get("/hello");
            assertEquals(200, resp.code());
            assertEquals("Hello, Javalin!", resp.body().string());
        });
    }

    @Test
    void testandoPostMensalistaRetornaStatus201() {
        JavalinTest.test(new JavalinServer().getApp(), (server, client) -> {
            String jsonDeMensalista = "{\"matricula\":\"321\", \"nome\":\"Teste1\"}";
            var resp = client.post("/mensalista/novo", jsonDeMensalista);
            assertEquals(201, resp.code());
        });
    }

    @Test
    void testandoGetMensalistaPorMatricula() throws Exception {
        String novoMensalista = "{\"matricula\":\"222\", \"nome\":\"Teste2\"}";

        JavalinTest.test(new JavalinServer().getApp(), (server, client) -> {
            try (Response postResp = client.post("/mensalista/novo", novoMensalista)) {
                assertEquals(201, postResp.code());
            }

            try (Response resp = client.get("/mensalista/222")) {
                assertEquals(200, resp.code());

                String body = resp.body() != null ? resp.body().string() : null;
                JsonNode jsonNode = mapper.readTree(body);
                assertEquals("222", jsonNode.get("matricula").asText());
                assertEquals("Teste2", jsonNode.get("nome").asText());
            }
        });
    }


    @Test
    void testandoGetTodosMensalistas() throws Exception {
        JavalinTest.test(new JavalinServer().getApp(), (server, client) -> {
            String jsonDeMensalista = "{\"matricula\":\"333\", \"nome\":\"Teste3\"}";
            client.post("/mensalista", jsonDeMensalista);

            var resp = client.get("/mensalista");
            assertEquals(200, resp.code());

            JsonNode jsonNode = mapper.readTree(resp.body().string());
            assertTrue(jsonNode.isArray());
            assertFalse(jsonNode.isEmpty());
        });
    }
}
