package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.Test;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.CanchaService;

import static org.junit.jupiter.api.Assertions.*;

public class CanchaServiceTest {

    @Test
    void debeObtenerCanchaDeFutbolPorId() {
        // Arrange
        CanchaRepository repo = new CanchaRepository();
        CanchaService service = new CanchaService(repo);

        // Act
        Cancha resultado = service.obtenerCancha(1);

        // Assert
        assertEquals("Cancha Municipal 1", resultado.getNombre());
        assertEquals("Futbol", resultado.getDeporte());
    }

    @Test
    void debeListarTresCanchasDeportes() {
        // Arrange
        CanchaRepository repo = new CanchaRepository();
        CanchaService service = new CanchaService(repo);

        // Act & Assert
        assertEquals(3, service.listarCanchas().size());
    }

    @Test
    void debeObtenerCanchaDeVoleyPorId() {
        // Arrange
        CanchaRepository repo = new CanchaRepository();
        CanchaService service = new CanchaService(repo);

        // Act
        Cancha resultado = service.obtenerCancha(3);

        // Assert
        assertNotNull(resultado);
        assertEquals("Voley", resultado.getDeporte());
        assertEquals("Arena", resultado.getTipo());
    }
}
