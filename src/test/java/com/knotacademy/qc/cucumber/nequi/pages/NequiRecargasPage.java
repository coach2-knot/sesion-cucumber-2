package com.knotacademy.qc.cucumber.nequi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para la página de Recargas PSE de Nequi.
 * URL: https://clientes.nequi.com.co/recargas
 *
 * Tecnología del sitio:
 *   - Angular 17.3.12 + PrimeNG
 *   - Mosparo anti-bot (no reCAPTCHA)
 *   - Incapsula WAF
 *   - PSE (Pagos Seguros en Línea) como medio de pago
 *
 * Campos del formulario:
 *   1. Número de celular (input type="number")
 *   2. Confirma el número de celular (input type="number")
 *   3. ¿Cuánto? (input con máscara de precio)
 *   4. Tipo de persona (dropdown: Natural/Jurídica)
 *   5. Elige el banco (dropdown con lista de bancos)
 *   6. Mosparo checkbox "Confirmo que soy una persona real"
 *   7. Botón "Continuar" (disabled hasta que el form sea válido)
 *
 * ⚠ NOTA: Solo se prueban validaciones con datos inválidos.
 *   NO se completan recargas reales (requiere PSE + banco).
 */
public class NequiRecargasPage extends BasePage {

    private static final String URL = "https://clientes.nequi.com.co/recargas";

    // ─── Selectores (verificados con HTML real) ───────────────────

    // Header / Logo
    private final By logoNequi = By.id("img-header");

    // Título
    private final By titulo = By.cssSelector("h1.title");

    // Campo: Número de celular
    private final By inputCelular = By.cssSelector("input#phoneNumber");

    // Campo: Confirma el número de celular
    private final By inputConfirmarCelular = By.cssSelector("input#confirmPhoneNumber");

    // Campo: ¿Cuánto? (valor de recarga con máscara de precio)
    private final By inputMonto = By.cssSelector("input#transactionValue");

    // Dropdown: Tipo de persona (PrimeNG p-dropdown)
    private final By dropdownTipoPersona = By.cssSelector(
        "nequi-dropdown[formcontrolname='personType'] .p-dropdown"
    );
    private final By dropdownTipoPersonaLabel = By.cssSelector(
        "nequi-dropdown[formcontrolname='personType'] span[role='combobox']"
    );

    // Dropdown: Elige el banco (PrimeNG p-dropdown)
    private final By dropdownBanco = By.cssSelector(
        "nequi-dropdown[formcontrolname='bank'] .p-dropdown"
    );
    private final By dropdownBancoLabel = By.cssSelector(
        "nequi-dropdown[formcontrolname='bank'] span[role='combobox']"
    );

    // Items del dropdown (cuando está abierto)
    private final By dropdownItems = By.cssSelector(".p-dropdown-item");

    // Mosparo anti-bot checkbox
    private final By mosparoCheckbox = By.cssSelector(
        "#mosparo-box input[type='checkbox']"
    );
    private final By mosparoContainer = By.id("mosparo-box");
    private final By mosparoLabel = By.cssSelector(".mosparo__label");

    // Botón Continuar
    private final By btnContinuar = By.cssSelector(
        "nequi-button button.p-button-primary"
    );

    // Texto PSE
    private final By textoPSE = By.cssSelector("p.form__pse");

    // Link de ayuda
    private final By linkAyuda = By.cssSelector("a.form__help");

    // Mensajes de error (Angular validation)
    private final By mensajesError = By.cssSelector(
        ".input-container__error, .p-message-label__error"
    );

    // Campos con estado inválido (Angular p-invalid)
    private final By camposInvalidos = By.cssSelector(
        ".p-invalid, input[aria-invalid='true'], " +
        "nequi-input.ng-invalid.ng-touched, " +
        "nequi-input-price.ng-invalid.ng-touched, " +
        "nequi-dropdown.ng-invalid.ng-touched"
    );

    // Error de Mosparo
    private final By mosparoError = By.cssSelector(".mosparo__error-message");

    public NequiRecargasPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // ─── Navegación ───────────────────────────────────────────────

    public void abrir() {
        navigateTo(URL);
        waitForPageLoad();
        // Esperar a que el formulario Angular se renderice
        visible(inputCelular);
    }

    // ─── Acciones sobre campos ────────────────────────────────────

    public void ingresarNumeroCelular(String numero) {
        WebElement campo = setInputValue(inputCelular, numero);
        // Tab para disparar validación Angular
        campo.sendKeys(Keys.TAB);
    }

    public void ingresarConfirmacionCelular(String numero) {
        WebElement campo = setInputValue(inputConfirmarCelular, numero);
        campo.sendKeys(Keys.TAB);
    }

    public void ingresarMonto(String monto) {
        WebElement campo = setInputValue(inputMonto, monto);
        campo.sendKeys(Keys.TAB);
    }

    public void seleccionarTipoPersona(String tipo) {
        click(dropdownTipoPersona);
        // Esperar que aparezcan los items del dropdown
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(dropdownItems));
        // Buscar y hacer clic en la opción
        List<WebElement> items = findAll(dropdownItems);
        for (WebElement item : items) {
            if (item.getText().trim().equalsIgnoreCase(tipo)) {
                item.click();
                return;
            }
        }
        throw new RuntimeException("Tipo de persona no encontrado: " + tipo);
    }

    public void seleccionarBanco(String banco) {
        click(dropdownBanco);
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(dropdownItems));
        List<WebElement> items = findAll(dropdownItems);
        for (WebElement item : items) {
            if (item.getText().trim().toLowerCase().contains(banco.toLowerCase())) {
                item.click();
                return;
            }
        }
        throw new RuntimeException("Banco no encontrado: " + banco);
    }

    public void clickContinuar() {
        jsScrollTo(btnContinuar);
        click(btnContinuar);
    }

    public void clickAyuda() {
        click(linkAyuda);
    }

    /**
     * Llena el formulario completo con datos de prueba.
     * Útil para escenarios donde se necesita un formulario parcialmente lleno.
     */
    public void llenarFormularioRecarga(String celular, String confirmacion,
                                         String monto, String tipoPersona) {
        ingresarNumeroCelular(celular);
        ingresarConfirmacionCelular(confirmacion);
        ingresarMonto(monto);
        if (tipoPersona != null && !tipoPersona.isEmpty()) {
            seleccionarTipoPersona(tipoPersona);
        }
    }

    /**
     * Hace clic fuera de un campo para disparar validación Angular (blur).
     */
    public void clickFueraDelFormulario() {
        click(titulo);
    }

    // ─── Verificaciones ───────────────────────────────────────────

    // --- Página ---
    public boolean paginaCargada() {
        return isVisible(titulo) && isVisible(inputCelular);
    }

    public String obtenerTitulo() {
        return text(titulo);
    }

    public boolean logoVisible() {
        return isVisible(logoNequi);
    }

    // --- Botón Continuar ---
    public boolean botonContinuarHabilitado() {
        try {
            WebElement btn = driver.findElement(btnContinuar);
            return btn.isEnabled() && btn.getAttribute("disabled") == null;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean botonContinuarDeshabilitado() {
        return !botonContinuarHabilitado();
    }

    // --- Validaciones ---
    public boolean hayMensajesDeError() {
        return count(mensajesError) > 0;
    }

    public int cantidadErrores() {
        return count(mensajesError);
    }

    public String obtenerPrimerMensajeError() {
        List<WebElement> errores = findAll(mensajesError);
        return errores.isEmpty() ? "" : errores.get(0).getText();
    }

    public List<String> obtenerTodosMensajesError() {
        return findAll(mensajesError).stream()
            .map(WebElement::getText)
            .filter(t -> !t.isEmpty())
            .toList();
    }

    public boolean hayCamposInvalidos() {
        return count(camposInvalidos) > 0;
    }

    // --- Campos específicos ---
    public String obtenerValorCelular() {
        return attribute(inputCelular, "value");
    }

    public String obtenerValorConfirmacion() {
        return attribute(inputConfirmarCelular, "value");
    }

    public String obtenerValorMonto() {
        return attribute(inputMonto, "value");
    }

    public String obtenerTipoPersonaSeleccionado() {
        return text(dropdownTipoPersonaLabel);
    }

    public String obtenerBancoSeleccionado() {
        return text(dropdownBancoLabel);
    }

    // --- Mosparo ---
    public boolean mosparoVisible() {
        return waitUntilAnyVisible(
            Duration.ofSeconds(10),
            mosparoContainer,
            mosparoLabel,
            mosparoCheckbox
        );
    }

    public String obtenerTextoMosparo() {
        return text(mosparoLabel);
    }

    // --- Texto PSE ---
    public String obtenerTextoPSE() {
        return text(textoPSE);
    }

    // --- Estado general del formulario ---
    public boolean formularioEsInvalido() {
        // El formulario Angular tiene clase ng-invalid cuando no es válido
        try {
            WebElement form = driver.findElement(By.cssSelector("form.ng-invalid"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
