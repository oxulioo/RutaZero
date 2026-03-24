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

    public String buscarVuelos(String token, String origen, String destino, String fecha) throws Exception {
        // Construcción de la URL con los parámetros
        String url = "https://test.api.amadeus.com/v2/shopping/flight-offers?originLocationCode=" + origen
                + "&destinationLocationCode=" + destino
                + "&departureDate=" + fecha
                + "&adults=1&currencyCode=EUR";
        // Preparamos la petición GET con la autorización
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
                .header("Authorization", "Bearer " + token).GET().build();
        // Enviamos la petición y recogemos la respuesta
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public void procesarVuelos(String jsonTexto)  throws Exception {
        // Convertimos el texto en un árbol navegable
        JsonNode raiz = objectMapper.readTree(jsonTexto);

        // Entramos en el array "data" y seleccionamos el primer vuelo (el 0)
        JsonNode primerVuelo = raiz.get("data").get(0);

        // Navegamos hasta el precio y lo extraemos como texto
        String precio = primerVuelo.get("price").get("total").asText();

        System.out.println("El precio del vuelo es: " + precio + " EUR");
    }
    
}