package rutazero;

import rutazero.model.Ruta;
import rutazero.model.Trayecto;
import rutazero.service.AmadeusService;
import rutazero.service.BuscadorService;

import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AmadeusService amadeus = new AmadeusService();
        try{
            System.out.println("Conectando con Amadeus...");
            String miToken = amadeus.obtenerToken();
            System.out.println("Tu pase VIP es: " + miToken);

            // Buscamos vuelos de Santiago a Madrid para el 1 de junio de 2026
            System.out.println("Buscando vuelos SCQ -> MAD...");
            String jsonVuelos = amadeus.buscarVuelos(miToken, "SCQ", "MAD", "2026-06-01");

            // Imprimimos los primeros 500 caracteres para no saturar la consola
            System.out.println("Respuesta recibida:");
            System.out.println(jsonVuelos.substring(0, Math.min(jsonVuelos.length(), 500)) + "...");
        } catch (Exception e) {
            System.out.println("Error al conectar con amadeus: ");
            e.printStackTrace();
        }
    }
}