@signup @happy-path @ui
Feature: Registro de usuario - camino feliz
  Como persona que visita la tienda por primera vez
  quiero registrar una cuenta
  para poder iniciar sesión después

  Background:
    Given ingresa en esta URL "https://petstore.octoperf.com/catalog"
    And da clic en "Sign In"
    And da clic en "Register Now!"
    Then ingresa a la página de registro

  @TC-01 @REQ-5 @REQ-D-07 @smoke @regression @e2e @creates-account
  Scenario: El registro con datos válidos crea una cuenta que permite iniciar sesión
    When completa el formulario de registro con los siguientes datos:
      | campo               | valor                  |
      | User ID             | [aleatorio]            |
      | New password        | [aleatoria]            |
      | Repeat password     | [igual a New password] |
      | First name          | Ana                    |
      | Last name           | Perez                  |
      | Email               | [aleatorio]            |
      | Phone               | 987654321              |
      | Address 1           | Calle123               |
      | Address 2           | Depto4                 |
      | City                | Lima                   |
      | State               | Lima                   |
      | Zip                 | 15001                  |
      | Country             | PE                     |
      | Language Preference | english                |
      | Favourite Category  | FISH                   |
      | Enable MyList       | desmarcado             |
      | Enable MyBanner     | desmarcado             |
    And da clic en "Save Account Information"
    Then ingresa a la página de inicio "https://petstore.octoperf.com/catalog"
    When da clic en "Sign In"
    And completa el inicio de sesión con los siguientes datos:
      | campo    | valor                       |
      | Username | [User ID del registro]      |
      | Password | [New password del registro] |
    And da clic en "Login"
    Then se muestra el texto "Sign Out"
    And se muestra el texto "My Account"
