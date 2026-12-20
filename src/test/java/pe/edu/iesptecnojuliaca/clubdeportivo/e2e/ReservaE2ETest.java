package pe.edu.iesptecnojuliaca.clubdeportivo.e2e;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Bloque 2 (Sesiones 7-12): Pruebas funcionales E2E con Selenium WebDriver.
 * Tema: reservas de canchas deportivas (Futbol, Basquet, Voley).
 *
 * Ejecutar: .\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReservaE2ETest {

    @LocalServerPort
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;
    private String baseUrl;

    @BeforeEach
    void setUp() {
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        if ("edge".equalsIgnoreCase(browser)) {
            EdgeOptions options = new EdgeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=1366,900");
            options.addArguments("--disable-gpu");
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=1366,900");
            options.addArguments("--disable-gpu");
            driver = new ChromeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port + "/";
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Sesion 7/8: smoke - carga la pagina y verifica titulo/encabezado
    @Test
    @Order(1)
    void debeCargarPaginaPrincipal() {
        driver.get(baseUrl);
        assertEquals("Club Deportivo - Reservas", driver.getTitle());
        WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("titulo-principal")));
        assertTrue(h1.getText().contains("Reserva tu cancha deportiva"));
    }

    // Sesion 9: localizadores (id, css, xpath) - catalogo muestra 3 canchas
    @Test
    @Order(2)
    void debeListarTresCanchas() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector(".cancha-card"), 0));
        int total = driver.findElements(By.cssSelector(".cancha-card")).size();
        assertEquals(3, total);
        WebElement contador = driver.findElement(By.id("contador-canchas"));
        assertTrue(contador.getText().contains("3"));
        WebElement primera = driver.findElement(By.xpath("(//article[contains(@class,'cancha-card')])[1]//span[contains(@class,'sport')]"));
        assertEquals("Futbol", primera.getText());
    }

    // Sesion 10/11: interacciones + filtros por deporte
    @Test
    @Order(3)
    void debeFiltrarCanchasPorDeporte() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector(".cancha-card"), 0));

        driver.findElement(By.id("filtro-basquet")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("contador-canchas"), "1"));
        assertEquals(1, driver.findElements(By.cssSelector(".cancha-card")).size());
        assertEquals("Basquet", driver.findElement(By.cssSelector(".cancha-card .sport")).getText());

        driver.findElement(By.id("filtro-voley")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("contador-canchas"), "1"));
        assertEquals("Voley", driver.findElement(By.cssSelector(".cancha-card .sport")).getText());

        driver.findElement(By.id("filtro-todos")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("contador-canchas"), "3"));
        assertEquals(3, driver.findElements(By.cssSelector(".cancha-card")).size());
    }

    // Sesion 10: interaccion formulario - reserva AUTORIZADA (deportista activo)
    @Test
    @Order(4)
    void debeAutorizarReservaDeportistaActivo() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-reserva")));

        new Select(driver.findElement(By.id("deportista"))).selectByValue("1");
        new Select(driver.findElement(By.id("cancha"))).selectByValue("1");
        WebElement cupos = driver.findElement(By.id("cupos"));
        cupos.clear(); cupos.sendKeys("2");
        WebElement reservas = driver.findElement(By.id("reservasActivas"));
        reservas.clear(); reservas.sendKeys("0");
        WebElement horas = driver.findElement(By.id("horas"));
        horas.clear(); horas.sendKeys("2");
        WebElement nombre = driver.findElement(By.id("nombreSolicitante"));
        nombre.clear(); nombre.sendKeys("Luis Quispe");

        driver.findElement(By.id("btn-reservar")).click();

        WebElement resultado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultado")));
        wait.until(ExpectedConditions.attributeContains(By.id("resultado"), "class", "resultado-ok"));
        assertTrue(resultado.getText().contains("AUTORIZADA"));
        assertTrue(resultado.getText().contains("Luis Quispe"));
    }

    // Sesion 12: espera explicita - reserva DENEGADA (deportista inactivo)
    @Test
    @Order(5)
    void debeDenegarReservaDeportistaInactivo() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-reserva")));

        new Select(driver.findElement(By.id("deportista"))).selectByValue("2");
        new Select(driver.findElement(By.id("cancha"))).selectByValue("2");
        driver.findElement(By.id("cupos")).clear();
        driver.findElement(By.id("cupos")).sendKeys("2");
        driver.findElement(By.id("reservasActivas")).clear();
        driver.findElement(By.id("reservasActivas")).sendKeys("0");
        driver.findElement(By.id("nombreSolicitante")).sendKeys("Ana Mamani");

        driver.findElement(By.id("btn-reservar")).click();

        WebElement resultado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultado")));
        wait.until(ExpectedConditions.attributeContains(By.id("resultado"), "class", "resultado-error"));
        assertTrue(resultado.getText().contains("DENEGADA"));
    }

    // Validacion: no permite enviar sin nombre
    @Test
    @Order(6)
    void debeValidarNombreObligatorio() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-reserva")));

        WebElement nombre = driver.findElement(By.id("nombreSolicitante"));
        nombre.clear();
        driver.findElement(By.id("btn-reservar")).click();

        WebElement resultado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultado")));
        wait.until(ExpectedConditions.attributeContains(By.id("resultado"), "class", "resultado-error"));
        assertTrue(resultado.getText().toLowerCase().contains("nombre"));
    }

    // Flujo Voley: reserva autorizada
    @Test
    @Order(7)
    void debeAutorizarReservaVoley() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-reserva")));

        new Select(driver.findElement(By.id("deportista"))).selectByValue("3");
        new Select(driver.findElement(By.id("cancha"))).selectByValue("3");
        driver.findElement(By.id("cupos")).clear();
        driver.findElement(By.id("cupos")).sendKeys("1");
        driver.findElement(By.id("reservasActivas")).clear();
        driver.findElement(By.id("reservasActivas")).sendKeys("1");
        driver.findElement(By.id("nombreSolicitante")).sendKeys("Carlos Huanca");

        driver.findElement(By.id("btn-reservar")).click();

        WebElement resultado = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultado")));
        wait.until(ExpectedConditions.attributeContains(By.id("resultado"), "class", "resultado-ok"));
        assertTrue(resultado.getText().contains("AUTORIZADA"));
    }

    // Nueva mejora: calcular costo
    @Test
    @Order(8)
    void debeCalcularCostoDeReserva() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-reserva")));

        new Select(driver.findElement(By.id("cancha"))).selectByValue("1"); // Futbol S/60
        WebElement horas = driver.findElement(By.id("horas"));
        horas.clear(); horas.sendKeys("2");
        driver.findElement(By.id("btn-costo")).click();

        WebElement costo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("resultado-costo")));
        wait.until(ExpectedConditions.attributeContains(By.id("resultado-costo"), "class", "resultado-ok"));
        assertTrue(costo.getText().contains("120.00"));
    }
}
