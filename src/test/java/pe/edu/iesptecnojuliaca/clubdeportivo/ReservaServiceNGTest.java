package pe.edu.iesptecnojuliaca.clubdeportivo;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.CanchaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.repository.DeportistaRepository;
import pe.edu.iesptecnojuliaca.clubdeportivo.service.ReservaService;

/**
 * Sesion 14: Pruebas con TestNG + DataProvider.
 * Ejecutar: .\mvnw.cmd test -Ptestng
 */
public class ReservaServiceNGTest {

    private ReservaService service;

    @BeforeClass
    public void setUp() {
        service = new ReservaService(new DeportistaRepository(), new CanchaRepository());
    }

    @DataProvider(name = "casosReserva")
    public Object[][] casosReserva() {
        return new Object[][]{
                // idDeportista, cupos, reservasActivas, esperado
                {1L, 2, 0, true},
                {2L, 2, 0, false},   // inactivo
                {99L, 2, 0, false},  // no existe
                {1L, 0, 0, false},   // sin cupos
                {3L, 1, 2, false},   // limite
                {1L, 1, 1, true}
        };
    }

    @Test(dataProvider = "casosReserva")
    public void debeValidarReservaConDataProvider(Long idDeportista, int cupos, int reservasActivas,
                                                  boolean esperado) {
        boolean resultado = service.evaluarReservaPorId(idDeportista, cupos, reservasActivas);
        Assert.assertEquals(resultado, esperado, "Resultado inesperado para deportista " + idDeportista);
    }

    @DataProvider(name = "casosCosto")
    public Object[][] casosCosto() {
        return new Object[][]{
                // idCancha, horas, montoEsperado (-1 = invalido)
                {1, 1, 60.0},
                {1, 2, 120.0},
                {2, 3, 135.0},
                {3, 2, 70.0},
                {99, 1, -1.0},
                {1, 0, -1.0}
        };
    }

    @Test(dataProvider = "casosCosto")
    public void debeCalcularCostoConDataProvider(int idCancha, int horas, double montoEsperado) {
        double monto = service.calcularMonto(idCancha, horas);
        Assert.assertEquals(monto, montoEsperado, 0.001);
    }

    @DataProvider(name = "casosReglaNegocio")
    public Object[][] casosReglaNegocio() {
        return new Object[][]{
                {2, true, 0, true},
                {0, true, 0, false},
                {2, false, 0, false},
                {2, true, 2, false},
                {1, true, 1, true}
        };
    }

    @Test(dataProvider = "casosReglaNegocio")
    public void debeAplicarReglaDeNegocio(int cupos, boolean activo, int reservasActivas, boolean esperado) {
        Assert.assertEquals(service.puedeReservar(cupos, activo, reservasActivas), esperado);
    }
}
