package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.Test;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.DeportistaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.ReservaService;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaServiceTest {

    // CP01: No hay cupos disponibles en la cancha
    @Test
    void noDebeReservarSinCuposDisponibles() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.puedeReservar(0, true, 0);

        // Assert
        assertFalse(resultado, "No debe reservar porque no hay cupos disponibles");
    }

    // CP02: Deportista inactivo (no habilitado en el club)
    @Test
    void noDebeReservarSiDeportistaInactivo() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.puedeReservar(1, false, 0);

        // Assert
        assertFalse(resultado, "No debe reservar porque el deportista está inactivo");
    }

    // CP03: Límite de reservas activas alcanzado (2 o más)
    @Test
    void noDebeReservarSiTieneDosReservasActivas() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.puedeReservar(1, true, 2);

        // Assert
        assertFalse(resultado, "No debe reservar porque ya tiene 2 reservas activas");
    }

    // CP04: Reserva exitosa (todas las condiciones se cumplen)
    @Test
    void debeReservarSiCumpleTodasLasCondiciones() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.puedeReservar(1, true, 0);

        // Assert
        assertTrue(resultado, "Debe reservar porque cumple todas las condiciones");
    }

    // CP05: Límite inferior (1 reserva activa, aún puede reservar)
    @Test
    void debeReservarSiTieneUnaReservaActiva() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.puedeReservar(1, true, 1);

        // Assert
        assertTrue(resultado, "Debe reservar porque tiene menos de 2 reservas activas");
    }

    // CP06: Deportista inexistente en el repositorio
    @Test
    void noDebeReservarSiDeportistaNoExiste() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act
        boolean resultado = servicio.evaluarReservaPorId(99L, 1, 0);

        // Assert
        assertFalse(resultado, "No debe reservar porque el deportista no existe");
    }

    // CP07: Deportista existente y activo (Futbol) - reserva permitida
    @Test
    void debeReservarDeportistaActivoExistente() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act (id 1 = Luis Quispe, Futbol, activo)
        boolean resultado = servicio.evaluarReservaPorId(1L, 2, 0);

        // Assert
        assertTrue(resultado, "Debe reservar porque el deportista existe y está activo");
    }

    // CP08: Deportista existente pero inactivo (Basquet) - reserva denegada
    @Test
    void noDebeReservarDeportistaInactivoExistente() {
        // Arrange
        DeportistaRepository repo = new DeportistaRepository();
        ReservaService servicio = new ReservaService(repo);

        // Act (id 2 = Ana Mamani, Basquet, inactivo)
        boolean resultado = servicio.evaluarReservaPorId(2L, 2, 0);

        // Assert
        assertFalse(resultado, "No debe reservar porque el deportista está inactivo");
    }
}
