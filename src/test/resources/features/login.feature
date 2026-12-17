@login
Feature: Inicio de sesión

  Background:
    Given que Ana abre CiberEnvíos

  Scenario: Ingreso exitoso
    When inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones de inicio de sesión
    When inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>" en el login
    And debería permanecer en la pantalla de login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | ClaveMala   | Credenciales inválidas       |
