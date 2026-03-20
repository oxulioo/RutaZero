package rutazero.service;

import rutazero.model.Ruta;
import rutazero.model.Trayecto;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class BuscadorService {

    /**
     * Busca la ruta más barata entre una lista de rutas posibles.
     * Aquí es donde la IA empezará a trabajar en el futuro.
     */
    public Optional<Ruta> encontrarRutaMasEconomica(List<Ruta> todasLasRutas) {
        return todasLasRutas.stream()
                .min(Comparator.comparingDouble(Ruta::precioTotal));
    }

    /**
     * Filtra rutas que no superen un tiempo máximo (ej: no quiero viajes de 20 horas).
     */
    public List<Ruta> filtrarPorDuracionMax(List<Ruta> rutas, long minutosMax) {
        return rutas.stream()
                .filter(r -> r.duracionTotalMinutos() <= minutosMax)
                .toList();
    }
}