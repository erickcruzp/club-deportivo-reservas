package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.DeportistaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.ReservaService;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaServiceTest {

    private ReservaService servicio;

    @BeforeEach
    void setUp() {
        DeportistaRepository deportistaRepo = new DeportistaRepository();
        CanchaRepository canchaRepo = new CanchaRepository();
        servicio = new ReservaService(deportistaRepo, canchaRepo);
    }

    // CP01: No hay cupos disponibles en la cancha
    @Test
    void noDebeReservarSinCuposDisponibles() {
        boolean resultado = servicio.puedeReservar(0, true, 0);
        assertFalse(resultado, "No debe reservar porque no hay cupos disponibles");
    }

    // CP02: Deportista inactivo (no habilitado en el club)
    @Test
    void noDebeReservarSiDeportistaInactivo() {
        boolean resultado = servicio.puedeReservar(1, false, 0);
        assertFalse(resultado, "No debe reservar porque el deportista esta inactivo");
    }

    // CP03: Limite de reservas activas alcanzado (2 o mas)
    @Test
    void noDebeReservarSiTieneDosReservasActivas() {
        boolean resultado = servicio.puedeReservar(1, true, 2);
        assertFalse(resultado, "No debe reservar porque ya tiene 2 reservas activas");
    }

    // CP04: Reserva exitosa (todas las condiciones se cumplen)
    @Test
    void debeReservarSiCumpleTodasLasCondiciones() {
        boolean resultado = servicio.puedeReservar(1, true, 0);
        assertTrue(resultado, "Debe reservar porque cumple todas las condiciones");
    }

    // CP05: Limite inferior (1 reserva activa, aun puede reservar)
    @Test
    void debeReservarSiTieneUnaReservaActiva() {
        boolean resultado = servicio.puedeReservar(1, true, 1);
        assertTrue(resultado, "Debe reservar porque tiene menos de 2 reservas activas");
    }

    // CP06: Deportista inexistente en el repositorio
    @Test
    void noDebeReservarSiDeportistaNoExiste() {
        boolean resultado = servicio.evaluarReservaPorId(99L, 1, 0);
        assertFalse(resultado, "No debe reservar porque el deportista no existe");
    }

    // CP07: Deportista existente y activo (Futbol) - reserva permitida
    @Test
    void debeReservarDeportistaActivoExistente() {
        boolean resultado = servicio.evaluarReservaPorId(1L, 2, 0);
        assertTrue(resultado, "Debe reservar porque el deportista existe y esta activo");
    }

    // CP08: Deportista existente pero inactivo (Basquet) - reserva denegada
    @Test
    void noDebeReservarDeportistaInactivoExistente() {
        boolean resultado = servicio.evaluarReservaPorId(2L, 2, 0);
        assertFalse(resultado, "No debe reservar porque el deportista esta inactivo");
    }

    // CP09: Calcular costo cancha Futbol (60 * 2 horas)
    @Test
    void debeCalcularCostoFutbol() {
        double monto = servicio.calcularMonto(1, 2);
        assertEquals(120.0, monto, 0.001);
    }

    // CP10: Calcular costo cancha Basquet (45 * 1 hora)
    @Test
    void debeCalcularCostoBasquet() {
        double monto = servicio.calcularMonto(2, 1);
        assertEquals(45.0, monto, 0.001);
    }

    // CP11: Calcular costo cancha Voley (35 * 3 horas)
    @Test
    void debeCalcularCostoVoley() {
        double monto = servicio.calcularMonto(3, 3);
        assertEquals(105.0, monto, 0.001);
    }

    // CP12: Costo invalido si horas es 0
    @Test
    void noDebeCalcularCostoConHorasInvalidas() {
        double monto = servicio.calcularMonto(1, 0);
        assertEquals(-1, monto, 0.001);
    }

    // CP13: Costo invalido si cancha no existe
    @Test
    void noDebeCalcularCostoCanchaInexistente() {
        double monto = servicio.calcularMonto(99, 2);
        assertEquals(-1, monto, 0.001);
    }
}
