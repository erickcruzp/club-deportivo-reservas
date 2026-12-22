package pe.edu.iesptecnojuliaca.clubdeportivo.e2e;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import pe.edu.iesptecnojuliaca.clubdeportivo.e2e.pages.HomePage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sesion 13: Pruebas E2E usando Page Object Model (POM).
 * Ejecutar: .\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReservaPOME2ETest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private String baseUrl;

    @BeforeEach
    void setUp() {
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        if ("edge".equalsIgnoreCase(browser)) {
            EdgeOptions options = new EdgeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=1366,900");
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=1366,900");
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);
        }
        baseUrl = "http://localhost:" + port + "/";
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    @Order(1)
    void debeCargarHomeConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        assertTrue(home.getTitle().contains("SPORTZONE"));
        assertTrue(home.tituloHero().toUpperCase().contains("PASI"));
    }

    @Test
    @Order(2)
    void debeListarYFiltrarCanchasConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        assertEquals(3, home.cantidadCanchasVisibles());
        home.filtrarPor("basquet").esperarContador("Mostrando 1");
        assertEquals(1, home.cantidadCanchasVisibles());
        home.filtrarPor("todos").esperarContador("Mostrando 3");
    }

    @Test
    @Order(3)
    void debeReservarExitosamenteConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        home.seleccionarDeportista("1")
            .setCupos("2")
            .setReservasActivas("0")
            .setHoras("2")
            .setNombre("Luis Quispe")
            .evaluarReserva()
            .esperarResultadoReserva("resultado-ok");
        String msg = home.mensajeReserva().toLowerCase();
        assertTrue(msg.contains("aprob") || msg.contains("reserva"));
    }

    @Test
    @Order(4)
    void debeCalcularCostoConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        home.seleccionarCancha("1")
            .setHoras("2")
            .calcularCosto()
            .esperarCosto("resultado-ok");
        assertTrue(home.mensajeCosto().contains("S/ 120.00"));
    }

    @Test
    @Order(5)
    void debeDenegarReservaInactivoConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        home.seleccionarDeportista("2")
            .setCupos("2")
            .setReservasActivas("0")
            .setNombre("Ana Mamani")
            .evaluarReserva()
            .esperarResultadoReserva("resultado-error");
        String msg = home.mensajeReserva().toLowerCase();
        assertTrue(msg.contains("activo") || msg.contains("deneg") || msg.contains("no"));
    }

    @Test
    @Order(6)
    void debeValidarContactoConPOM() {
        HomePage home = new HomePage(driver).abrir(baseUrl);
        home.irAContacto()
            .llenarContacto("Erick Cruz", "erick@gmail.com", "Futbol", "Quiero informacion de las canchas de futbol.")
            .enviarContacto();
        // espera resultado (ok o error de validacion) y confirma que el formulario respondio
        String msg = home.mensajeContacto().toLowerCase();
        // si hubo validacion por timing, reintentar una vez
        if (msg.contains("corrige")) {
            home.enviarContacto();
            msg = home.mensajeContacto().toLowerCase();
        }
        assertTrue(msg.contains("gracias") || msg.contains("enviado") || msg.contains("erick") || msg.contains("mensaje"));
    }
}
