package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.iesptecnojuliaca.clubdeportivo.model.Cancha;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.CanchaService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CanchaServiceTest {

    private CanchaService service;

    @BeforeEach
    void setUp() {
        service = new CanchaService(new CanchaRepository());
    }

    @Test
    void debeObtenerCanchaDeFutbolPorId() {
        Cancha resultado = service.obtenerCancha(1);
        assertEquals("Cancha Municipal 1", resultado.getNombre());
        assertEquals("Futbol", resultado.getDeporte());
    }

    @Test
    void debeListarTresCanchasDeportes() {
        assertEquals(3, service.listarCanchas().size());
    }

    @Test
    void debeObtenerCanchaDeVoleyPorId() {
        Cancha resultado = service.obtenerCancha(3);
        assertNotNull(resultado);
        assertEquals("Voley", resultado.getDeporte());
        assertEquals("Arena", resultado.getTipo());
    }

    @Test
    void debeFiltrarPorFutbol() {
        List<Cancha> futbol = service.listarPorDeporte("Futbol");
        assertEquals(1, futbol.size());
        assertEquals("Futbol", futbol.get(0).getDeporte());
    }

    @Test
    void debeFiltrarPorBasquet() {
        List<Cancha> basquet = service.listarPorDeporte("Basquet");
        assertEquals(1, basquet.size());
        assertEquals("Coliseo Central", basquet.get(0).getNombre());
    }

    @Test
    void debeFiltrarPorVoley() {
        List<Cancha> voley = service.listarPorDeporte("Voley");
        assertEquals(1, voley.size());
        assertEquals("Voley", voley.get(0).getDeporte());
    }

    @Test
    void debeListarTodosCuandoDeporteEsNulo() {
        assertEquals(3, service.listarPorDeporte(null).size());
    }

    @Test
    void debeListarTodosCuandoDeporteEsTodos() {
        assertEquals(3, service.listarPorDeporte("Todos").size());
    }

    @Test
    void debeRetornarNullParaIdInexistente() {
        assertNull(service.obtenerCancha(99));
    }
}
