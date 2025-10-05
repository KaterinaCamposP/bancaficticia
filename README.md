**QA Automatizado para Banca Ficticia**

• **Objetivo:**  Automatizar la validación de las funcionalidades principales del sitio web, simulando la experiencia de un usuario real.

**Página a testear:**
URL: https://bco-selenium.netlify.app/
Usuario válido: `sofia`, Contraseña: `academy`
Funciones de la web: El sitio permite iniciar sesión, consultar saldo, realizar transferencias y cerrar sesión.


**Comandos para instalar dependencias y ejecutar**

- mvn clean install
- mvn test

**Casos de prueba automatizados:**
 - Login exitoso con usuario válido.
 - Login fallido con credenciales incorrectas.
 - Consulta de saldo tras iniciar sesión.
 - Transferencia bancaria exitosa.
 - Transferencia con saldo insuficiente.
 - Logout y retorno al formulario de login.

 **Tecnologias Aplicadas:**
- Java 17
- Selenium WebDriver
- JUnit 5
- WebDriverManager
- Maven