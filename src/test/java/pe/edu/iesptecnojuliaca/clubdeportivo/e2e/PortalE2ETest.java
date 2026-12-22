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
 * Pruebas E2E adicionales del portal SPORTZONE (UI): navegacion, noticias, contacto, responsive.
 * Ejecutar: .\mvnw.cmd verify -Pe2e -Dheadless=true -Dbrowser=chrome
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PortalE2ETest {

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
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=1366,900");
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port + "/";
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    private void clickSeguro(By by) {
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(by));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
        wait.until(ExpectedConditions.elementToBeClickable(by));
        try { el.click(); } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    private void escribir(By by, String valor) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        el.clear();
        el.sendKeys(valor);
    }

    @Test
    @Order(1)
    void debeMostrarSeccionesPrincipales() {
        driver.get(baseUrl);
        assertTrue(driver.findElement(By.id("inicio")).isDisplayed());
        assertTrue(driver.findElement(By.id("basquet")).isDisplayed());
        assertTrue(driver.findElement(By.id("voley")).isDisplayed());
        assertTrue(driver.findElement(By.id("futbol")).isDisplayed());
        assertTrue(driver.findElement(By.id("noticias")).isDisplayed());
        assertTrue(driver.findElement(By.id("contacto")).isDisplayed());
        assertTrue(driver.findElement(By.id("hero-title")).getText().toUpperCase().contains("PASI"));
    }

    @Test
    @Order(2)
    void debeNavegarPorMenuASecciones() {
        driver.get(baseUrl);
        clickSeguro(By.id("nav-basquet"));
        wait.until(ExpectedConditions.urlContains("#basquet"));
        assertTrue(driver.getCurrentUrl().contains("#basquet"));

        clickSeguro(By.id("nav-contacto"));
        wait.until(ExpectedConditions.urlContains("#contacto"));
        assertTrue(driver.getCurrentUrl().contains("#contacto"));
    }

    @Test
    @Order(3)
    void debeFiltrarNoticiasPorDeporteYBusqueda() {
        driver.get(baseUrl);
        // filtrar por basquet
        WebElement select = wait.until(ExpectedConditions.elementToBeClickable(By.id("filtro-noticia-deporte")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", select);
        new Select(select).selectByValue("basquet");
        // esperar que se oculten las que no son basquet
        wait.until(d -> {
            WebElement n1 = d.findElement(By.id("news-card-1")); // futbol
            return !n1.isDisplayed();
        });
        assertTrue(driver.findElement(By.id("news-card-2")).isDisplayed()); // basquet
        assertFalse(driver.findElement(By.id("news-card-1")).isDisplayed());

        // buscar texto
        new Select(select).selectByValue("todos");
        escribir(By.id("buscador-noticias"), "bloqueo");
        wait.until(d -> d.findElement(By.id("news-card-3")).isDisplayed());
        assertTrue(driver.findElement(By.id("news-card-3")).isDisplayed()); // voleibol bloqueo
        assertFalse(driver.findElement(By.id("news-card-2")).isDisplayed());
    }

    @Test
    @Order(4)
    void debeMostrarLeerMasEnNoticia() {
        driver.get(baseUrl);
        By btn = By.id("btn-leer-1");
        WebElement more = driver.findElement(By.id("news-more-1"));
        assertFalse(more.isDisplayed());
        clickSeguro(btn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("news-more-1")));
        assertTrue(driver.findElement(By.id("news-more-1")).isDisplayed());
        assertTrue(driver.findElement(btn).getText().toLowerCase().contains("leer menos"));
    }

    @Test
    @Order(5)
    void debeValidarContactoCamposObligatorios() {
        driver.get(baseUrl);
        clickSeguro(By.id("btn-enviar-contacto"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("error-nombre"), "obligatorio"));
        assertTrue(driver.findElement(By.id("error-nombre")).getText().toLowerCase().contains("obligatorio"));
        assertTrue(driver.findElement(By.id("error-email")).getText().toLowerCase().contains("obligatorio"));
        assertTrue(driver.findElement(By.id("error-mensaje")).getText().toLowerCase().contains("obligatorio"));
        WebElement res = driver.findElement(By.id("contacto-resultado"));
        assertTrue(res.getAttribute("class").contains("resultado-error"));
    }

    @Test
    @Order(6)
    void debeValidarEmailInvalido() {
        driver.get(baseUrl);
        escribir(By.id("contacto-nombre"), "Erick Cruz");
        escribir(By.id("contacto-email"), "correo-malo");
        new Select(driver.findElement(By.id("contacto-deporte"))).selectByValue("Futbol");
        escribir(By.id("contacto-mensaje"), "Mensaje de prueba valido");
        clickSeguro(By.id("btn-enviar-contacto"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("error-email"), "v"));
        assertTrue(driver.findElement(By.id("error-email")).getText().toLowerCase().contains("correo"));
    }

    @Test
    @Order(7)
    void debeMostrarBotonVolverArriba() {
        driver.get(baseUrl);
        // scroll down
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        wait.until(ExpectedConditions.attributeContains(By.id("btn-volver-arriba"), "class", "show"));
        clickSeguro(By.id("btn-volver-arriba"));
        wait.until(d -> ((Number)((JavascriptExecutor) d).executeScript("return window.scrollY;")).intValue() < 50);
        long y = ((Number)((JavascriptExecutor) driver).executeScript("return window.scrollY;")).longValue();
        assertTrue(y < 100);
    }
}
