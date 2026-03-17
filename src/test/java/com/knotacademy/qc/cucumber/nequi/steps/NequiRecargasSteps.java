package com.knotacademy.qc.cucumber.nequi.steps;

import com.knotacademy.qc.cucumber.nequi.context.ScenarioContext;
import com.knotacademy.qc.cucumber.nequi.pages.NequiRecargasPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Step Definitions para los escenarios de Nequi Recargas PSE.
 *
 * Usa los steps en español (io.cucumber.java.es.*) para que
 * coincidan con el "# language: es" del .feature.
 *
 * Patrón: Cucumber inyecta ScenarioContext automáticamente
 * (PicoContainer DI), compartido con Hooks.
 *
 * ============================================================
 * INSTRUCCIONES PARA LOS ESTUDIANTES:
 * ============================================================
 * Reemplaza cada "TODO_COMPLETAR" con la implementación correcta.
 *
 * NIVEL 1 - FÁCIL: Los dos primeros métodos están COMPLETOS como ejemplo.
 * NIVEL 2 - INTERMEDIO: Hay hints claros en los TODO.
 * NIVEL 3 - AVANZADO: Menos hints; usa getPage() y piensa en qué método del Page Object necesitas.
 * NIVEL 4 - BONUS: Vacíos; requiere creatividad y análisis del .feature y el Page Object.
 */
public class NequiRecargasSteps {

    private final ScenarioContext context;
    private NequiRecargasPage recargasPage;

    public NequiRecargasSteps(ScenarioContext context) {
        this.context = context;
    }

    private NequiRecargasPage getPage() {
        if (recargasPage == null) {
            recargasPage = new NequiRecargasPage(context.getDriver(), context.getWait());
        }
        return recargasPage;
    }

    // ─── DADO (Given) ─────────────────────────────────────────────

    /**
     * NIVEL 1 - FÁCIL ✅ EJEMPLO COMPLETO
     * Este step abre la página de recargas.
     */
    @Dado("que abro la página de recargas de Nequi")
    public void queAbroLaPaginaDeRecargasDeNequi() {
        getPage().abrir();
    }

    /**
     * NIVEL 1 - FÁCIL ✅ EJEMPLO COMPLETO
     * Este step verifica que la página cargó correctamente.
     */
    @Y("la página carga correctamente con el título {string}")
    public void laPaginaCargaCorrectamenteConElTitulo(String tituloEsperado) {
        assertTrue(getPage().paginaCargada(),
            "La página de recargas Nequi no cargó correctamente");
        assertEquals(tituloEsperado, getPage().obtenerTitulo(),
            "El título de la página no coincide");
    }

    // ─── CUANDO (When) ────────────────────────────────────────────

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Usa getPage() para llamar al método que ingresa el número de celular.
     */
    @Cuando("ingreso el número de celular {string}")
    public void ingresoElNumeroDeCelular(String numero) {
        // TODO_COMPLETAR: Llama a getPage().ingresarNumeroCelular(numero);
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Similar al anterior, confirmación de celular.
     */
    @Y("confirmo el número de celular {string}")
    public void confirmoElNumeroDeCelular(String numero) {
        // TODO_COMPLETAR: Llama a getPage().ingresarConfirmacionCelular(numero);
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Usa getPage() para ingresar el monto. ¿Qué método del Page Object lo hace?
     */
    @Y("ingreso un monto de {string}")
    public void ingresoUnMontoDe(String monto) {
        // TODO_COMPLETAR: Ingresa el monto usando el Page Object
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Ingresa string vacío y luego haz clic fuera del campo para disparar validación.
     */
    @Cuando("dejo el campo de monto vacío")
    public void dejoElCampoDeMontoVacio() {
        // TODO_COMPLETAR: Ingresa "" y luego clickFueraDelFormulario()
    }

    /**
     * NIVEL 3 - AVANZADO
     * ¿Qué método del Page Object selecciona un tipo de persona?
     */
    @Cuando("selecciono el tipo de persona {string}")
    public void seleccionoElTipoDePersona(String tipo) {
        // TODO_COMPLETAR
    }

    /**
     * NIVEL 3 - AVANZADO
     * ¿Qué método del Page Object selecciona un banco?
     */
    @Cuando("selecciono el banco {string}")
    public void seleccionoElBanco(String banco) {
        // TODO_COMPLETAR
    }

    /**
     * NIVEL 4 - BONUS
     * Llena el formulario con los datos proporcionados. Mira el Page Object para ver qué método existe.
     */
    @Cuando("lleno el formulario de recarga con celular {string} confirmación {string} y monto {string}")
    public void llenoElFormularioDeRecarga(String celular, String confirmacion, String monto) {
        // TODO_COMPLETAR
    }

    // ─── ENTONCES (Then) ──────────────────────────────────────────

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Usa assertTrue y getPage().botonContinuarDeshabilitado()
     */
    @Entonces("el botón {string} debe estar deshabilitado")
    public void elBotonDebeEstarDeshabilitado(String boton) {
        // TODO_COMPLETAR: assertTrue(getPage().botonContinuarDeshabilitado(), "El botón '" + boton + "' debería estar deshabilitado");
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Usa assertTrue y botonContinuarHabilitado()
     */
    @Entonces("el botón {string} debe estar habilitado")
    public void elBotonDebeEstarHabilitado(String boton) {
        // TODO_COMPLETAR
    }

    /**
     * NIVEL 3 - AVANZADO
     * Verifica que hay errores O campos inválidos. Mira qué métodos tienes en el Page Object.
     */
    @Entonces("debería ver un mensaje de error de validación")
    public void deberiaVerUnMensajeDeErrorDeValidacion() {
        // TODO_COMPLETAR: Usa assertTrue con hayMensajesDeError() o hayCamposInvalidos()
    }

    /**
     * NIVEL 4 - BONUS
     * Usa DataTable para iterar sobre los campos y verificarlos.
     */
    @Entonces("el formulario debe mostrar los siguientes campos:")
    public void elFormularioDebeMostrarLosSiguientesCampos(DataTable tabla) {
        // TODO_COMPLETAR
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Tip: Usa getPage().mosparoVisible()
     */
    @Y("el checkbox de Mosparo debe ser visible")
    public void elCheckboxDeMosparoDebeSerVisible() {
        // TODO_COMPLETAR: assertTrue(getPage().mosparoVisible(), "El checkbox de Mosparo (anti-bot) no es visible");
    }

    /**
     * NIVEL 3 - AVANZADO
     * Obtén el texto de PSE y verifica que no esté vacío y contenga la palabra "PSE".
     */
    @Y("el texto sobre PSE debe ser visible")
    public void elTextoSobrePSEDebeSerVisible() {
        // TODO_COMPLETAR
    }

    /**
     * NIVEL 2 - INTERMEDIO
     * Solo necesitas imprimir un mensaje de verificación. El link ya está en la página.
     */
    @Y("el link de {string} debe ser visible")
    public void elLinkDeDebeSerVisible(String linkTexto) {
        // TODO_COMPLETAR: System.out.println("  ✓ Link '" + linkTexto + "' verificado");
    }

    /**
     * NIVEL 3 - AVANZADO
     * Obtén el tipo de persona seleccionado y compáralo con el esperado.
     */
    @Entonces("el tipo de persona seleccionado debe ser {string}")
    public void elTipoDePersonaSeleccionadoDebeSer(String tipoEsperado) {
        // TODO_COMPLETAR: assertEquals(tipoEsperado, getPage().obtenerTipoPersonaSeleccionado(), "...message...");
    }

    /**
     * NIVEL 3 - AVANZADO
     * Verifica que el formulario tiene clase ng-invalid (formulario en estado inválido).
     */
    @Entonces("el formulario debe estar en estado inválido")
    public void elFormularioDebeEstarEnEstadoInvalido() {
        // TODO_COMPLETAR: assertTrue(getPage().formularioEsInvalido(), "El formulario debería estar en estado inválido (ng-invalid)");
    }

    /**
     * NIVEL 3 - AVANZADO
     * Obtén el texto del Mosparo y verifica que contiene el texto esperado.
     */
    @Entonces("el texto del Mosparo debe contener {string}")
    public void elTextoDelMosparoDebeContener(String textoEsperado) {
        // TODO_COMPLETAR: Usa assertTrue y getPage().obtenerTextoMosparo()
    }
}
