package pe.edu.iesptecnojuliaca.clubdeportivo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ReservaDbRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReservaDbRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Map<String, Object>> reservaMapper = (rs, rowNum) -> Map.of(
            "id", rs.getInt("id"),
            "idDeportista", rs.getLong("id_deportista"),
            "idCancha", rs.getInt("id_cancha"),
            "fecha", rs.getString("fecha"),
            "horas", rs.getInt("horas"),
            "estado", rs.getString("estado")
    );

    public List<Map<String, Object>> listar() {
        return jdbcTemplate.query("SELECT id, id_deportista, id_cancha, fecha, horas, estado FROM reservas ORDER BY id", reservaMapper);
    }

    public int contar() {
        Integer total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM reservas", Integer.class);
        return total == null ? 0 : total;
    }

    public int insertar(Long idDeportista, int idCancha, String fecha, int horas, String estado) {
        return jdbcTemplate.update(
                "INSERT INTO reservas (id_deportista, id_cancha, fecha, horas, estado) VALUES (?, ?, ?, ?, ?)",
                idDeportista, idCancha, fecha, horas, estado
        );
    }

    public int actualizarEstado(int id, String nuevoEstado) {
        return jdbcTemplate.update("UPDATE reservas SET estado = ? WHERE id = ?", nuevoEstado, id);
    }

    public int eliminar(int id) {
        return jdbcTemplate.update("DELETE FROM reservas WHERE id = ?", id);
    }

    public List<Map<String, Object>> buscarPorDeporte(String deporte) {
        return jdbcTemplate.query(
                "SELECT r.id, r.id_deportista, r.id_cancha, r.fecha, r.horas, r.estado " +
                        "FROM reservas r JOIN canchas c ON r.id_cancha = c.id " +
                        "WHERE c.deporte = ? ORDER BY r.id",
                reservaMapper, deporte
        );
    }

    public Double totalMontoPorDeporte(String deporte) {
        return jdbcTemplate.queryForObject(
                "SELECT SUM(r.horas * c.tarifa_hora) FROM reservas r JOIN canchas c ON r.id_cancha = c.id WHERE c.deporte = ?",
                Double.class, deporte
        );
    }
}
