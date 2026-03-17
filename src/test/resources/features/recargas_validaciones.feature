# language: es

@nequi @recargas
Característica: Validaciones del formulario de Recarga PSE Nequi
  Como usuario de Nequi
  Quiero que el formulario de recarga valide mis datos correctamente
  Para evitar errores al realizar una recarga por PSE

  Antecedentes:
    Dado que abro la página de recargas de Nequi
    Y la página carga correctamente con el título "Recarga tu Nequi"

  # ──────────────────────────────────────────────────────
  # Escenarios de validación del número de celular
  # ──────────────────────────────────────────────────────

  @smoke @celular
  Escenario: El botón Continuar está deshabilitado con formulario vacío
    Entonces el botón "Continuar" debe estar deshabilitado

  @celular
  Escenario: Validación de número de celular con formato incorrecto
    Cuando ingreso el número de celular "12345"
    Y confirmo el número de celular "12345"
    Entonces debería ver un mensaje de error de validación
    Y el botón "Continuar" debe estar deshabilitado

  @celular
  Escenario: Validación cuando los números de celular no coinciden
    Cuando ingreso el número de celular "3001234567"
    Y confirmo el número de celular "3009876543"
    Y ingreso un monto de "50000"
    Entonces debería ver un mensaje de error de validación
    Y el botón "Continuar" debe estar deshabilitado

  @celular
  Esquema del escenario: Validación de números de celular inválidos
    Cuando ingreso el número de celular "<celular>"
    Y confirmo el número de celular "<celular>"
    Entonces debería ver un mensaje de error de validación
    Y el botón "Continuar" debe estar deshabilitado

    Ejemplos:
      | celular       | descripcion                    |
      | 123           | Muy corto (3 dígitos)          |
      |               | Campo vacío                    |

  # ──────────────────────────────────────────────────────
  # Escenarios de validación del monto
  # ──────────────────────────────────────────────────────

  @monto
  Escenario: Validación de monto vacío
    Cuando ingreso el número de celular "3001234567"
    Y confirmo el número de celular "3001234567"
    Y dejo el campo de monto vacío
    Entonces el botón "Continuar" debe estar deshabilitado

  @monto
  Esquema del escenario: Validación de montos fuera de rango
    Cuando ingreso el número de celular "3001234567"
    Y confirmo el número de celular "3001234567"
    Y ingreso un monto de "<monto>"
    Entonces debería ver un mensaje de error de validación
    Y el botón "Continuar" debe estar deshabilitado

    Ejemplos:
      | monto    | descripcion              |
      | 0        | Monto cero               |

  # ──────────────────────────────────────────────────────
  # Escenarios de estado del formulario
  # ──────────────────────────────────────────────────────

  @formulario @smoke
  Escenario: Verificar elementos visibles del formulario
    Entonces el formulario debe mostrar los siguientes campos:
      | campo                          |
      | Número de celular              |
      | Confirma el número de celular  |
      | ¿Cuánto?                       |
      | Tipo de persona                |
      | Elige el banco                 |
    Y el checkbox de Mosparo debe ser visible
    Y el texto sobre PSE debe ser visible
    Y el link de "Ayuda" debe ser visible

  @formulario
  Escenario: El tipo de persona por defecto es Natural
    Entonces el tipo de persona seleccionado debe ser "Natural"

  @formulario
  Escenario: El formulario inicia en estado inválido
    Entonces el formulario debe estar en estado inválido
    Y el botón "Continuar" debe estar deshabilitado

  # ──────────────────────────────────────────────────────
  # Escenario de Mosparo (anti-bot)
  # ──────────────────────────────────────────────────────

  @antibot
  Escenario: El checkbox de Mosparo está presente y es requerido
    Entonces el checkbox de Mosparo debe ser visible
    Y el texto del Mosparo debe contener "Confirmo que soy una persona real"
