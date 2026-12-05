# Pregunta 1: Registro de clientes
#
# Escribe aquí la Feature de registro (etiqueta @registro).
#
# Escenario 1 (@smoke): registro exitoso con un usuario generado dinámicamente.
#   Resultado esperado:
#     título  -> "Welcome <usuario>"
#     mensaje -> "Your account was created successfully. You are now logged in."
#
# Escenario 2 (@validaciones): Scenario Outline con al menos tres ejemplos.
#   nombre vacío                      -> "First name is required."
#   número de seguro social vacío     -> "Social Security Number is required."
#   confirmación de contraseña distinta -> "Passwords did not match."
#
# Usa una tabla de datos vertical para el formulario y conviértela al modelo Cliente.

@registro
Feature: Registro de nuevos clientes en ParaBank

  @smoke @regresion
  Scenario: Registro exitoso de un nuevo cliente
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse
    When completa el formulario de registro con los siguientes datos:
      | nombre       | Armando          |
      | apellido     | Ramirez          |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | ssn          | 123-45-6789      |
      | usuario      | ALEATORIO        |
      | clave        | Cibertec2026     |
      | confirmacion | Cibertec2026     |
    Then debería ver el título de bienvenida para el usuario registrado
    And debería ver el mensaje de confirmación "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse
    When completa el formulario de registro con los siguientes datos:
      | nombre       | <nombre>       |
      | apellido     | Ramirez        |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | usuario      | ALEATORIO      |
      | clave        | Cibertec2026   |
      | confirmacion | <confirmacion> |
    Then debería ver el mensaje de error "<mensajeError>"

    Examples:
      | nombre  | ssn         | confirmacion | mensajeError                        |
      |         | 123-45-6789 | Cibertec2026 | First name is required.             |
      | Armando |             | Cibertec2026 | Social Security Number is required. |
      | Armando | 123-45-6789 | OtraClave999 | Passwords did not match.            |