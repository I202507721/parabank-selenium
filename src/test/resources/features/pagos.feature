# Pregunta 3: Pago de servicios (Bill Pay)
#
# Escribe aquí la Feature de pagos (etiqueta @pagos).
# Reutiliza el paso "Given que Ana es un cliente registrado en ParaBank".
#
# Escenario 1 (@regresion): Scenario Outline con dos pagos desde la cuenta principal.
#   beneficiario "Luz del Sur", monto 120.50
#   beneficiario "Sedapal",     monto 45
#   Resultado esperado:
#     título  -> "Bill Payment Complete"
#     mensaje -> "Bill Payment to <beneficiario> in the amount of $<monto> from account <cuenta principal> was successful."
#     (el monto se muestra con dos decimales, por ejemplo $45.00)
#
# Escenario 2 (@validaciones): la cuenta de verificación no coincide con el número de cuenta.
#   mensaje -> "The account numbers do not match."

@pagos
Feature: Pago de servicios en ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso de servicios desde la cuenta principal
    When realiza un pago de servicio desde su cuenta principal con los siguientes datos:
      | beneficiario    | <beneficiario>       |
      | direccion       | Av. Javier Prado 456 |
      | ciudad          | Lima                 |
      | estado          | Lima                 |
      | codigoPostal    | 15036                |
      | telefono        | 987654321            |
      | cuentaDestino   | 12345                |
      | verificarCuenta | 12345                |
      | monto           | <monto>              |
    Then debería ver el mensaje "Bill Payment Complete"
    And debería ver la confirmación del pago a "<beneficiario>" por "$<montoFormateado>" desde su cuenta principal

    Examples:
      | beneficiario | monto  | montoFormateado |
      | Luz del Sur  | 120.50 | 120.50          |
      | Sedapal      | 45     | 45.00           |

  @validaciones
  Scenario: Validación de cuenta de verificación distinta en pago de servicios
    When intenta realizar un pago de servicio con los siguientes datos:
      | beneficiario    | Luz del Sur          |
      | direccion       | Av. Javier Prado 456 |
      | ciudad          | Lima                 |
      | estado          | Lima                 |
      | codigoPostal    | 15036                |
      | telefono        | 987654321            |
      | cuentaDestino   | 12345                |
      | verificarCuenta | 99999                |
      | monto           | 50                   |
    Then debería ver el error de validación de pago "The account numbers do not match."