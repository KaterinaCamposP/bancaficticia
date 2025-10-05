package cl.kibernumacademy.bancaficticia.tests;

//import org.junit.Test;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import cl.kibernumacademy.bancaficticia.pages.BancaFicticiaPage;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BancaFicticiaTest {

    private WebDriver driver;
    private BancaFicticiaPage bancaFicticiaPage;

    @BeforeAll
    void setupClass() {
        WebDriverManager.chromedriver().setup();
        System.setProperty("file.encoding", "UTF-8");
    }

    @BeforeEach
    void setupTest() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667));
        driver.get("https://bco-selenium.netlify.app/");
        bancaFicticiaPage = new BancaFicticiaPage(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Método para reutilizar el login exitoso y no el testLoginExitoso
    private void loginComoSofia() {
        String username = "sofia";
        String password = "academy";
        bancaFicticiaPage.enterUsername(username);
        bancaFicticiaPage.enterPassword(password);
        bancaFicticiaPage.submitForm();
    }

    @Test
    void testLoginExitoso() {
        // String username = "sofia";
        // String password = "academy";
        // bancaFicticiaPage.enterUsername(username);
        // bancaFicticiaPage.enterPassword(password);
        // bancaFicticiaPage.submitForm();
        loginComoSofia();

        assertEquals("Bienvenido(a), sofia", bancaFicticiaPage.getWelcomeMessage());
    }

    @Test
    void testLoginFallido() {
        String username = "pepe";
        String password = "123";
        bancaFicticiaPage.enterUsername(username);
        bancaFicticiaPage.enterPassword(password);
        bancaFicticiaPage.submitForm();

        assertEquals("Credenciales incorrectas", bancaFicticiaPage.getLoginErrorMessage());

    }

    @Test
    void consultaDeSaldo() {
        loginComoSofia();
        bancaFicticiaPage.clickConsultaSaldo();
        String saldo = bancaFicticiaPage.getSaldoMessage();

        assertTrue(saldo.contains("Saldo actual"));
    }

    @Test
    void transferenciaBancariaExitosa() {
        loginComoSofia();
        bancaFicticiaPage.clickTransferenciaBancaria();
        // Datos de la transferencia
        String cuentaDestino = "123456789";
        String monto = "1000";
        String motivo = "Pago de servicios";
        // Realizar la transferencia
        bancaFicticiaPage.enterCuentaDestino(cuentaDestino);
        bancaFicticiaPage.enterMonto(monto);
        bancaFicticiaPage.enterMotivo(motivo);
        bancaFicticiaPage.clickTransferir();

        assertEquals("Transferencia exitosa a " + cuentaDestino + " por $" + monto + ". Motivo: " + motivo,
                bancaFicticiaPage.getTransferMessage());
    }

    @Test
    void trasnferenciaConSaldoInsuficiente() {
        loginComoSofia();
        bancaFicticiaPage.clickTransferenciaBancaria();
        // Datos de la transferencia
        String cuentaDestino = "123456789";
        String monto = "7000";
        String motivo = "Pago de servicios";
        bancaFicticiaPage.enterCuentaDestino(cuentaDestino);
        bancaFicticiaPage.enterMonto(monto);
        bancaFicticiaPage.enterMotivo(motivo);
        bancaFicticiaPage.clickTransferir();

        assertEquals("Saldo insuficiente",
                bancaFicticiaPage.getTransferMessage());
    }

    @Test
    void cerrarSesion() {
        loginComoSofia();
        bancaFicticiaPage.clickCerrarSesion();
        String mensajeLogin = "Iniciar Sesión";
        assertEquals(mensajeLogin, bancaFicticiaPage.getLoginSectionMessage());
    }
}