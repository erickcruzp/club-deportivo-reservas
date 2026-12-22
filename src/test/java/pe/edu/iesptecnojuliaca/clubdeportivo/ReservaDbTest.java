package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.ReservaDbRepository;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sesion 15: Pruebas con base de datos (H2 en memoria + JdbcTemplate).
 * Verifica esquema, datos semilla, CRUD, restricciones y consultas.
 */
@SpringBootTest
public class ReservaDbTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ReservaDbRepository reservaDbRepository;

    @Test
    void debeCargarEsquemaYDatosSemilla() {
        Integer canchas = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM canchas", Integer.class);
        Integer deportistas = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM deportistas", Integer.class);
        Integer reservas = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM reservas", Integer.class);

        assertEquals(3, canchas);
        assertEquals(3, deportistas);
        assertTrue(reservas != null && reservas >= 2);
    }

    @Test
    void debeConsultarCanchasPorDeporte() {
        List<Map<String, Object>> futbol = jdbcTemplate.queryForList(
                "SELECT nombre, deporte, tarifa_hora FROM canchas WHERE deporte = ?", "Futbol");
        assertEquals(1, futbol.size());
        assertEquals("Cancha Municipal 1", futbol.get(0).get("NOMBRE"));
        assertEquals(60.0, ((Number) futbol.get(0).get("TARIFA_HORA")).doubleValue(), 0.001);
    }

    @Test
    void debeInsertarYListarReserva() {
        int antes = reservaDbRepository.contar();
        int filas = reservaDbRepository.insertar(1L, 2, "2026-05-01", 2, "PENDIENTE");
        assertEquals(1, filas);
        assertEquals(antes + 1, reservaDbRepository.contar());

        List<Map<String, Object>> reservas = reservaDbRepository.listar();
        assertTrue(reservas.stream().anyMatch(r -> "PENDIENTE".equals(r.get("estado")) && "2026-05-01".equals(r.get("fecha"))));
    }

    @Test
    void debeActualizarEstadoReserva() {
        reservaDbRepository.insertar(3L, 1, "2026-05-02", 1, "PENDIENTE");
        // obtener el id insertado (max id)
        Integer id = jdbcTemplate.queryForObject("SELECT MAX(id) FROM reservas", Integer.class);
        assertNotNull(id);

        int updated = reservaDbRepository.actualizarEstado(id, "CONFIRMADA");
        assertEquals(1, updated);

        String estado = jdbcTemplate.queryForObject("SELECT estado FROM reservas WHERE id = ?", String.class, id);
        assertEquals("CONFIRMADA", estado);
    }

    @Test
    void debeEliminarReserva() {
        reservaDbRepository.insertar(1L, 3, "2026-05-03", 1, "PENDIENTE");
        Integer id = jdbcTemplate.queryForObject("SELECT MAX(id) FROM reservas", Integer.class);
        assertNotNull(id);
        int antes = reservaDbRepository.contar();

        int deleted = reservaDbRepository.eliminar(id);
        assertEquals(1, deleted);
        assertEquals(antes - 1, reservaDbRepository.contar());
    }

    @Test
    void debeConsultarReservasPorDeporteJoin() {
        List<Map<String, Object>> futbol = reservaDbRepository.buscarPorDeporte("Futbol");
        assertFalse(futbol.isEmpty());
        assertTrue(futbol.stream().allMatch(r -> ((Number) r.get("idCancha")).intValue() == 1));
    }

    @Test
    void debeCalcularMontoPorDeporte() {
        // Monto = suma(horas * tarifa_hora) de reservas del deporte Futbol
        Double montoFutbol = reservaDbRepository.totalMontoPorDeporte("Futbol");
        assertNotNull(montoFutbol);
        // La semilla incluye 1 reserva de Futbol (2h * S/60 = 120). Puede ser mayor si otros tests insertaron.
        assertTrue(montoFutbol >= 120.0);
        assertEquals(0.0, montoFutbol % 60.0, 0.001);
    }

    @Test
    void debeRespetarRestriccionForeignKey() {
        assertThrows(Exception.class, () -> {
            jdbcTemplate.update("INSERT INTO reservas (id_deportista, id_cancha, fecha, horas, estado) VALUES (?, ?, ?, ?, ?)",
                    999L, 1, "2026-06-01", 1, "PENDIENTE");
        });
    }
}
