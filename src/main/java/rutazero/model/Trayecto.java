package rutazero.model;

import java.time.LocalDateTime;

/**
 * Representa un tramo de viaje individual (un vuelo, un bus, un tren).
 * Usamos 'record' de Java 25 para un modelo de datos inmutable y limpio.
 */
public record Trayecto(
        String id,
        String origen,
        String destino,
        String operador,      // Ejemplo: "Ryanair", "Alsa", "Renfe"
        String tipoTransporte, // "Vuelo", "Bus", "Tren"
        double precio,
        LocalDateTime salida,
        LocalDateTime llegada
) {
    // Método de ayuda para calcular la duración en minutos
    public long duracionMinutos() {
        return java.time.Duration.between(salida, llegada).toMinutes();
    }
}