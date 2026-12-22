package pe.edu.iesptecnojuliaca.clubdeportivo.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/**
 * Sesion 13: Page Object de la pagina principal SPORTZONE.
 * Encapsula localizadores y acciones (catalogo, filtros, reserva, costo).
 */
public class HomePage extends BasePage {

    // Hero / generales
    private final By heroTitle = By.id("hero-title");
    private final By navBasquet = By.id("nav-basquet");
    private final By navContacto = By.id("nav-contacto");

    // Catalogo / filtros
    private final By contadorCanchas = By.id("contador-canchas");
    private final By canchaCards = By.cssSelector(".cancha-card");
    private final By filtroTodos = By.id("filtro-todos");
    private final By filtroFutbol = By.id("filtro-futbol");
    private final By filtroBasquet = By.id("filtro-basquet");
    private final By filtroVoley = By.id("filtro-voley");

    // Formulario reserva
    private final By formReserva = By.id("form-reserva");
    private final By selectDeportista = By.id("deportista");
    private final By selectCancha = By.id("cancha");
    private final By inputCupos = By.id("cupos");
    private final By inputReservasActivas = By.id("reservasActivas");
    private final By inputHoras = By.id("horas");
    private final By inputNombre = By.id("nombreSolicitante");
    private final By btnReservar = By.id("btn-reservar");
    private final By btnCosto = By.id("btn-costo");
    private final By resultado = By.id("resultado");
    private final By resultadoCosto = By.id("resultado-costo");

    // Contacto
    private final By contactoNombre = By.id("contacto-nombre");
    private final By contactoEmail = By.id("contacto-email");
    private final By contactoDeporte = By.id("contacto-deporte");
    private final By contactoMensaje = By.id("contacto-mensaje");
    private final By btnEnviarContacto = By.id("btn-enviar-contacto");
    private final By contactoResultado = By.id("contacto-resultado");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage abrir(String baseUrl) {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(heroTitle));
        return this;
    }

    public String tituloHero() {
        return textOf(heroTitle);
    }

    public int cantidadCanchasVisibles() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(canchaCards, 0));
        return driver.findElements(canchaCards).size();
    }

    public String textoContador() {
        return textOf(contadorCanchas);
    }

    public HomePage filtrarPor(String deporte) {
        switch (deporte.toLowerCase()) {
            case "futbol" -> click(filtroFutbol);
            case "basquet" -> click(filtroBasquet);
            case "voley" -> click(filtroVoley);
            default -> click(filtroTodos);
        }
        return this;
    }

    public HomePage esperarContador(String texto) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(contadorCanchas, texto));
        return this;
    }

    public HomePage seleccionarDeportista(String value) {
        $(formReserva);
        new Select($(selectDeportista)).selectByValue(value);
        return this;
    }

    public HomePage seleccionarCancha(String value) {
        new Select($(selectCancha)).selectByValue(value);
        return this;
    }

    public HomePage setCupos(String v) { type(inputCupos, v); return this; }
    public HomePage setReservasActivas(String v) { type(inputReservasActivas, v); return this; }
    public HomePage setHoras(String v) { type(inputHoras, v); return this; }
    public HomePage setNombre(String v) { type(inputNombre, v); return this; }

    public HomePage evaluarReserva() { click(btnReservar); return this; }
    public HomePage calcularCosto() { click(btnCosto); return this; }

    public String mensajeReserva() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultado));
        String txt = $(resultado).getText();
        if (txt == null || txt.isBlank()) {
            Object v = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", present(resultado));
            txt = v == null ? "" : String.valueOf(v);
        }
        return txt;
    }

    public HomePage esperarResultadoReserva(String claseCss) {
        wait.until(ExpectedConditions.attributeContains(resultado, "class", claseCss));
        return this;
    }

    public String mensajeCosto() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultadoCosto));
        return $(resultadoCosto).getText();
    }

    public HomePage esperarCosto(String claseCss) {
        wait.until(ExpectedConditions.attributeContains(resultadoCosto, "class", claseCss));
        return this;
    }

    public HomePage irAContacto() { click(navContacto); return this; }

    public HomePage llenarContacto(String nombre, String email, String deporte, String mensaje) {
        type(contactoNombre, nombre);
        type(contactoEmail, email);
        Select sel = new Select($(contactoDeporte));
        try {
            sel.selectByValue(deporte);
        } catch (Exception e) {
            sel.selectByVisibleText(deporte);
        }
        type(contactoMensaje, mensaje);
        return this;
    }

    public HomePage enviarContacto() { click(btnEnviarContacto); return this; }

    public String mensajeContacto() { return textOf(contactoResultado); }
    public HomePage esperarContacto(String claseCss) {
        wait.until(ExpectedConditions.attributeContains(contactoResultado, "class", claseCss));
        return this;
    }
}
