package rutazero.model;

import java.util.List;

/**
 * Una Ruta es una combinación de uno o varios trayectos.
 * Aquí sumaremos los costes y tiempos totales.
 */
public record Ruta(
        List<Trayecto> trayectos
) {
    // Cálculo automático del precio total de la combinación
    public double precioTotal() {
        return trayectos.stream()
                .mapToDouble(Trayecto::precio)
                .sum();
    }

    // Cálculo del tiempo total desde la salida del primero hasta la llegada del último
    public long duracionTotalMinutos() {
        if (trayectos.isEmpty()) return 0;

        var primeraSalida = trayectos.get(0).salida();
        var ultimaLlegada = trayectos.get(trayectos.size() - 1).llegada();

        return java.time.Duration.between(primeraSalida, ultimaLlegada).toMinutes();
    }
}