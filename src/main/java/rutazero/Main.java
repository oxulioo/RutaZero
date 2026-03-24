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
        } catch (Exception e) {
            System.out.println("Error al conectar con amadeus: ");
            e.printStackTrace();
        }
    }
}