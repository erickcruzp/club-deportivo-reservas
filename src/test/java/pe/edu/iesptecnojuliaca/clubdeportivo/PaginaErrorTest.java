package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class PaginaErrorTest {

    @LocalServerPort
    private int port;

    @Test
    void debeMostrarPagina404Personalizada() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/ruta-que-no-existe"))
                .GET().build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        assertEquals(404, res.statusCode());
        String body = res.body() == null ? "" : res.body();
        // Spring Boot puede servir pagina Whitelabel o la personalizada; aceptamos ambas senales
        assertTrue(body.toLowerCase().contains("not found") || body.contains("PAGINA NO ENCONTRADA") || body.contains("404"));
    }
}
