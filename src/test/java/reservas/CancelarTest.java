package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;

/**
 * Pruebas de la HU-02 · Cancelar una reserva.
 */
public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime jueves10am = LocalDateTime.of(2026, 12, 10, 10, 0);

    @Test
    public void cancelacionATiempoLiberaLaboratorioYLimite() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", jueves10am, 2);
        LocalDateTime exactamenteUnaHoraAntes = LocalDateTime.of(2026, 12, 10, 9, 0);

        servicio.cancelar(r.getId(), "ana", exactamenteUnaHoraAntes);

        assertNull(servicio.buscar(r.getId()));
        assertTrue(servicio.estaLibre("LAB-1", jueves10am, jueves10am.plusHours(2)));
        assertEquals(0, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelacionTardiaSeRechaza() {
        // Verifica: CA-07
        Reserva r = servicio.reservar("ana", "LAB-1", jueves10am, 1);
        LocalDateTime cincuentaYNueveMinutosAntes = LocalDateTime.of(2026, 12, 10, 9, 1);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "ana", cincuentaYNueveMinutosAntes));
        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", e.getMessage());
    }

    @Test
    public void cancelacionDeReservaDeOtraPersonaSeRechaza() {
        // Verifica: CA-08
        Reserva r = servicio.reservar("ana", "LAB-1", jueves10am, 1);
        LocalDateTime dosHorasAntes = LocalDateTime.of(2026, 12, 10, 8, 0);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "luis", dosHorasAntes));
        assertEquals("Solo quien hizo la reserva puede cancelarla", e.getMessage());
    }

    @Test
    public void cancelacionDeReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        LocalDateTime dosHorasAntes = LocalDateTime.of(2026, 12, 10, 8, 0);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", dosHorasAntes));
        assertEquals("La reserva no existe", e.getMessage());
    }
}
