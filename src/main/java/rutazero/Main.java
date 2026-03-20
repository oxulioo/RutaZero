package rutazero;

import rutazero.model.Ruta;
import rutazero.model.Trayecto;
import rutazero.service.BuscadorService;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BuscadorService buscador = new BuscadorService();

        // Simulamos un Vuelo Santiago -> Madrid
        Trayecto vuelo = new Trayecto("V001", "SCQ", "MAD", "Iberia", "Vuelo", 50.0,
                LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(3).plusMinutes(10));

        // Simulamos un Bus Santiago -> Madrid
        Trayecto bus = new Trayecto("B001", "SCQ", "MAD", "Alsa", "Bus", 25.0,
                LocalDateTime.now().plusHours(1), LocalDateTime.now().plusHours(10));

        // Creamos las dos opciones de ruta
        Ruta rutaAvion = new Ruta(List.of(vuelo));
        Ruta rutaBus = new Ruta(List.of(bus));

        List<Ruta> opciones = List.of(rutaAvion, rutaBus);

        // Probamos el buscador
        buscador.encontrarRutaMasEconomica(opciones).ifPresent(mejor -> {
            System.out.println("La mejor opción por precio es: " + mejor.precioTotal() + "€");
            System.out.println("Duración: " + mejor.duracionTotalMinutos() + " minutos.");
        });
    }
}