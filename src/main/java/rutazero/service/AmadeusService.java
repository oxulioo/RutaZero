package rutazero.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.cdimascio.dotenv.Dotenv;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;

public class AmadeusService {

    private final Dotenv dotenv =  Dotenv.load();
    private final String apiKey = dotenv.get("AMADEUS_API_KEY");
    private final String apiSecret = dotenv.get("AMADEUS_API_SECRET");

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Este método hace lo mismo que el POST en Postman:
     * Envía las llaves y nos devuelve el Token de acceso.
     */
    public String obtenerToken() throws Exception {
        String url = "https://test.api.amadeus.com/v1/security/oauth2/token";
        String cuerpoPeticion = "grant_type=client_credentials&client_id=" + apiKey + "&client_secret=" + apiSecret;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(BodyPublishers.ofString(cuerpoPeticion))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        // Usamos Jackson para leer el JSON de respuesta y sacar solo el token
        JsonNode nodoJson = objectMapper.readTree(response.body());
        return nodoJson.get("access_token").asText();
    }
}