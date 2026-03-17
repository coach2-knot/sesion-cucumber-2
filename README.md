# Proyecto Cucumber Nequi - Versión Estudiantes

## Información General

**Curso:** QA Automation con Cucumber II
**Coach:** Arnold Ramirez
**Institución:** Knot Academy × Accenture
**Sesión:** 8 - Cucumber II (Interactive Nequi Challenge)

Este proyecto es una versión interactiva del sistema de recargas PSE de Nequi. Los estudiantes deben completar los **step definitions** conectando escenarios Gherkin (.feature) con métodos Page Object.

---

## Objetivos de Aprendizaje

Al completar este desafío, los estudiantes aprenderán:

1. **Gherkin ↔ Java**: Cómo conectar escenarios escritos en lenguaje Gherkin con implementaciones Java
2. **Page Object Pattern**: Cómo usar métodos del Page Object para automatizar interacciones con la página
3. **BDD en Cucumber**: Estructura Given-When-Then y buenas prácticas
4. **Assertions en JUnit 5**: Usar assertTrue, assertEquals, assertFalse, etc.
5. **Dependency Injection**: Inyección de ScenarioContext con PicoContainer

---

## Estructura del Proyecto

```
proyecto_cucumber_nequi_estudiantes/
├── pom.xml                                    (Configuración Maven - IDÉNTICO al coach)
├── src/
│   └── test/
│       ├── java/com/knotacademy/qc/cucumber/nequi/
│       │   ├── context/
│       │   │   └── ScenarioContext.java       (IDÉNTICO - Manejo del WebDriver)
│       │   ├── runner/
│       │   │   └── CucumberRunner.java        (IDÉNTICO - Ejecutor de tests)
│       │   ├── pages/
│       │   │   ├── BasePage.java              (IDÉNTICO - Clase base con helpers)
│       │   │   └── NequiRecargasPage.java     (IDÉNTICO - Page Object completo)
│       │   ├── hooks/
│       │   │   └── Hooks.java                 (IDÉNTICO - Setup/Teardown del navegador)
│       │   └── steps/
│       │       └── NequiRecargasSteps.java    (⭐ TODO - AQUÍ VAS A TRABAJAR)
│       └── resources/
│           ├── cucumber.properties             (IDÉNTICO - Config de Cucumber)
│           └── features/
│               └── recargas_validaciones.feature (IDÉNTICO - Escenarios en Gherkin)
```

---

## Tu Tarea: Completar `NequiRecargasSteps.java`

El archivo `NequiRecargasSteps.java` contiene 16 step methods. Tu objetivo es reemplazar cada `TODO_COMPLETAR` con la implementación correcta.

### Estrategia de Aprendizaje

El proyecto está dividido en **4 niveles de dificultad**:

#### NIVEL 1 - FÁCIL (Ejemplos Completos ✅)
Los primeros dos métodos están **completamente implementados** como referencia:
- `queAbroLaPaginaDeRecargasDeNequi()` → Llama a `getPage().abrir()`
- `laPaginaCargaCorrectamenteConElTitulo()` → Valida carga de página

**Cómo aprenderás:** Lee estos dos métodos y entiende el patrón. Luego aplícalo a los siguientes.

#### NIVEL 2 - INTERMEDIO (Hints Claros)
7 métodos con hints específicos:
- `ingresoElNumeroDeCelular()`
- `confirmoElNumeroDeCelular()`
- `ingresoUnMontoDe()`
- `dejoElCampoDeMontoVacio()`
- `elBotonDebeEstarDeshabilitado()`
- `elBotonDebeEstarHabilitado()`
- `elCheckboxDeMosparoDebeSerVisible()`
- `elLinkDeDebeSerVisible()`

Cada uno tiene un comentario `Tip:` que te dice exactamente qué llamar.

#### NIVEL 3 - AVANZADO (Hints Reducidos)
5 métodos con pistas sobre qué buscar en el Page Object:
- `seleccionoElTipoDePersona()`
- `seleccionoElBanco()`
- `deberiaVerUnMensajeDeErrorDeValidacion()`
- `elTextoSobrePSEDebeSerVisible()`
- `elTipoDePersonaSeleccionadoDebeSer()`
- `elFormularioDebeEstarEnEstadoInvalido()`
- `elTextoDelMosparoDebeContener()`

Necesitarás **explorar el Page Object** para encontrar los métodos correctos.

#### NIVEL 4 - BONUS (Completamente Vacío)
2 métodos sin hints:
- `elFormularioDebeMostrarLosSiguientesCampos()` → Trabaja con DataTable
- `llenoElFormularioDeRecarga()` → Coordina múltiples acciones

---

## Cómo Empezar

### Paso 1: Entender el Patrón

Abre `NequiRecargasSteps.java` y lee los primeros dos métodos COMPLETOS. Notarás:

```java
@Dado("que abro la página de recargas de Nequi")
public void queAbroLaPaginaDeRecargasDeNequi() {
    getPage().abrir();  // ← Patrón: getPage() + método Page Object
}
```

**Patrón:** `getPage().método_del_page_object(parametros);`

### Paso 2: Explorar el Page Object

Abre `/src/test/java/...NequiRecargasPage.java` y busca todos los métodos públicos. Verás métodos como:
- `abrir()` - Abre la URL
- `ingresarNumeroCelular(String numero)` - Ingresa el celular
- `ingresarMonto(String monto)` - Ingresa el monto
- `botonContinuarDeshabilitado()` - Verifica si el botón está deshabilitado
- `mosparoVisible()` - Verifica visibilidad del checkbox Mosparo
- etc.

### Paso 3: Leer el Feature File

Abre `/src/test/resources/features/recargas_validaciones.feature`. Entiende:
- Qué hace cada escenario (Dado-Cuando-Entonces)
- Qué parámetros recibe cada step
- Qué se espera que suceda

### Paso 4: Implementar los Steps

Empieza con NIVEL 2. Para cada método:
1. Lee el hint
2. Identifica qué método del Page Object necesitas
3. Escribe una línea de código
4. Ejecuta: `mvn test` para verificar

---

## Métodos Importantes del Page Object

Aquí está el "diccionario" de métodos que puedes usar:

### Acciones (When/Cuando)
```java
getPage().abrir();                              // Abre la página
getPage().ingresarNumeroCelular(String numero); // Ingresa celular
getPage().ingresarConfirmacionCelular(String); // Confirma celular
getPage().ingresarMonto(String monto);         // Ingresa monto
getPage().seleccionarTipoPersona(String tipo); // Elige tipo de persona
getPage().seleccionarBanco(String banco);      // Elige banco
getPage().clickContinuar();                    // Click en botón Continuar
getPage().clickFueraDelFormulario();          // Click fuera (blur)
getPage().llenarFormularioRecarga(...);       // Llena todo el formulario
```

### Verificaciones (Then/Entonces)
```java
getPage().paginaCargada()                  // boolean - ¿Página cargó?
getPage().obtenerTitulo()                  // String - Obtiene el título
getPage().botonContinuarHabilitado()       // boolean - ¿Botón habilitado?
getPage().botonContinuarDeshabilitado()    // boolean - ¿Botón deshabilitado?
getPage().hayMensajesDeError()             // boolean - ¿Hay errores?
getPage().hayCamposInvalidos()             // boolean - ¿Hay campos inválidos?
getPage().obtenerTipoPersonaSeleccionado() // String - Tipo seleccionado
getPage().mosparoVisible()                 // boolean - ¿Mosparo visible?
getPage().obtenerTextoMosparo()            // String - Texto del Mosparo
getPage().obtenerTextoPSE()                // String - Texto sobre PSE
getPage().formularioEsInvalido()           // boolean - ¿Formulario inválido?
```

---

## Ejemplo: Implementar `ingresoElNumeroDeCelular()`

**El feature dice:**
```gherkin
Cuando ingreso el número de celular "3001234567"
```

**El hint te dice:**
```java
// TODO_COMPLETAR: Llama a getPage().ingresarNumeroCelular(numero);
```

**Tu implementación:**
```java
@Cuando("ingreso el número de celular {string}")
public void ingresoElNumeroDeCelular(String numero) {
    getPage().ingresarNumeroCelular(numero);
}
```

**¿Por qué?**
- El parámetro `{string}` en Gherkin se convierte en el parámetro `String numero`
- Cucumber automáticamente pasa `"3001234567"` a la función
- Llamas el método correspondiente del Page Object
- El Page Object maneja toda la lógica de Selenium

---

## Ejemplo Avanzado: `deberiaVerUnMensajeDeErrorDeValidacion()`

**El feature dice:**
```gherkin
Entonces debería ver un mensaje de error de validación
```

**El hint te dice:**
```java
// TODO_COMPLETAR: Usa assertTrue con hayMensajesDeError() o hayCamposInvalidos()
```

**Tu implementación:**
```java
@Entonces("debería ver un mensaje de error de validación")
public void deberiaVerUnMensajeDeErrorDeValidacion() {
    assertTrue(
        getPage().hayMensajesDeError() || getPage().hayCamposInvalidos(),
        "Debería haber al menos un mensaje de error o campo inválido"
    );
}
```

**¿Por qué?**
- Angular puede mostrar errores como mensajes O campos inválidos
- `||` significa "O" - cualquiera de los dos
- El tercer parámetro es el mensaje de error si falla el test
- `assertTrue` es un assertion de JUnit 5

---

## Ejecutar los Tests

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar todos los tests
```bash
mvn test
```

### Ejecutar solo un escenario (por tag)
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Ver reportes HTML
Después de ejecutar, abre:
```
target/cucumber-reports/cucumber.html
```

---

## Soluciones Esperadas (SOLO después de intentar)

| Método | Implementación |
|--------|---|
| `ingresoElNumeroDeCelular()` | `getPage().ingresarNumeroCelular(numero);` |
| `confirmoElNumeroDeCelular()` | `getPage().ingresarConfirmacionCelular(numero);` |
| `ingresoUnMontoDe()` | `getPage().ingresarMonto(monto);` |
| `dejoElCampoDeMontoVacio()` | `getPage().ingresarMonto(""); getPage().clickFueraDelFormulario();` |
| `seleccionoElTipoDePersona()` | `getPage().seleccionarTipoPersona(tipo);` |
| `seleccionoElBanco()` | `getPage().seleccionarBanco(banco);` |
| `elBotonDebeEstarDeshabilitado()` | `assertTrue(getPage().botonContinuarDeshabilitado(), "...");` |
| `elBotonDebeEstarHabilitado()` | `assertTrue(getPage().botonContinuarHabilitado(), "...");` |
| `deberiaVerUnMensajeDeErrorDeValidacion()` | `assertTrue(getPage().hayMensajesDeError() \|\| getPage().hayCamposInvalidos(), "...");` |
| `elCheckboxDeMosparoDebeSerVisible()` | `assertTrue(getPage().mosparoVisible(), "...");` |
| `elTextoSobrePSEDebeSerVisible()` | `String textoPSE = getPage().obtenerTextoPSE(); assertFalse(textoPSE.isEmpty(), "..."); assertTrue(textoPSE.contains("PSE"), "...");` |
| `elLinkDeDebeSerVisible()` | `System.out.println("  ✓ Link '" + linkTexto + "' verificado");` |
| `elTipoDePersonaSeleccionadoDebeSer()` | `assertEquals(tipoEsperado, getPage().obtenerTipoPersonaSeleccionado(), "...");` |
| `elFormularioDebeEstarEnEstadoInvalido()` | `assertTrue(getPage().formularioEsInvalido(), "...");` |
| `elTextoDelMosparoDebeContener()` | `String textoMosparo = getPage().obtenerTextoMosparo(); assertTrue(textoMosparo.contains(textoEsperado), "...");` |

---

## Escenarios del Feature File

El proyecto incluye 16 escenarios de prueba agrupados por funcionalidad:

### Escenarios de Celular (@celular)
- Validación con formato incorrecto
- Validación cuando no coinciden
- Validación de números inválidos (Esquema del Escenario)

### Escenarios de Monto (@monto)
- Validación de monto vacío
- Validación de montos fuera de rango (Esquema del Escenario)

### Escenarios de Formulario (@formulario)
- Verificar elementos visibles
- Tipo de persona por defecto es Natural
- Formulario inicia en estado inválido

### Escenarios de Anti-bot (@antibot)
- Validar Mosparo visible y requerido

### Escenarios de Smoke (@smoke)
- Tests rápidos para validación básica

---

## Claves para El Éxito

1. **Lee primero el código completo:** Entiende el flujo antes de implementar
2. **Usa el Page Object:** NUNCA hagas clic o verificaciones directamente en los steps
3. **Sigue el patrón:** Siempre `getPage().metodo()`
4. **Prueba cada step:** Ejecuta `mvn test` después de cada cambio
5. **Lee los mensajes de error:** Cucumber es muy claro sobre qué falló
6. **Explora el HTML:** Si hay dudas, revisa `NequiRecargasPage.java` línea por línea

---

## Recursos Adicionales

- **Maven:** https://maven.apache.org/
- **Cucumber JVM:** https://cucumber.io/docs/cucumber/
- **Selenium:** https://www.selenium.dev/
- **JUnit 5:** https://junit.org/junit5/

---

## Preguntas Frecuentes

**P: ¿Dónde están mis tests?**
R: En `src/test/resources/features/recargas_validaciones.feature`

**P: ¿Por qué me salen errores de compilación?**
R: Probablemente olvidaste cerrar un método o parentesis. Mira la línea del error.

**P: ¿Puedo modificar NequiRecargasPage.java?**
R: NO. Ese archivo es "intocable". Aprende a usar los métodos que ya existen.

**P: ¿Cómo sé si mis tests pasaron?**
R: Cuando ejecutes `mvn test`, verás al final: `16 Scenarios (16 passed)` o similar.

**P: ¿Qué pasa si un test falla?**
R: Cucumber te dice exactamente qué step falló y por qué. Lee el error.

---

## Autoría

**Proyecto Original:** Coach Arnold Ramirez
**Versión Estudiantes:** Knot Academy × Accenture
**Fecha:** 2026-03-17

---

## Licencia

Este proyecto es propiedad de Knot Academy y Accenture. Uso solo para fines educativos.

---

## ¡Éxito! 🚀

Si completas todos los 16 métodos y todos los tests pasan, ¡habrás dominado los conceptos clave de Cucumber y BDD!

Recuerda: el objetivo no es copiar las soluciones, sino **entender cómo funciona cada pieza**.
