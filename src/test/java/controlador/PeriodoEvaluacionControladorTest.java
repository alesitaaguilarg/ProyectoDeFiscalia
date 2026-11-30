package controlador;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Verificación de RF 05 (control del periodo de evaluación). */
class PeriodoEvaluacionControladorTest {

    private final PeriodoEvaluacionControlador controlador = new PeriodoEvaluacionControlador();
    private final LocalDate inicio = LocalDate.of(2026, 11, 2);

    @Test
    @DisplayName("RF 05: el periodo puede durar hasta 30 días")
    void periodoMaximo30Dias() {
        assertTrue(controlador.validarPeriodo(inicio, inicio.plusDays(29)));
        assertFalse(controlador.validarPeriodo(inicio, inicio.plusDays(30)));
    }

    @Test
    @DisplayName("RF 05: la fecha de fin no puede ser anterior a la de inicio")
    void finAnteriorAInicio() {
        assertFalse(controlador.validarPeriodo(inicio, inicio.minusDays(1)));
        assertFalse(controlador.validarPeriodo(null, inicio));
    }

    @Test
    @DisplayName("RF 05: solo se puede evaluar dentro del periodo vigente")
    void fechaDentroDelPeriodo() {
        LocalDate fin = inicio.plusDays(20);
        assertTrue(controlador.validarFechaActual(inicio, inicio, fin));
        assertTrue(controlador.validarFechaActual(fin, inicio, fin));
        assertFalse(controlador.validarFechaActual(fin.plusDays(1), inicio, fin));
        assertFalse(controlador.validarFechaActual(inicio.minusDays(1), inicio, fin));
    }
}
