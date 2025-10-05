package cl.kibernumacademy.bancaficticia.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BancaFicticiaPage {

    private WebDriver driver;

    // Localizadores
    // Login
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By submitButton = By.cssSelector("#login-form button");
    private By mensajeFallido = By.id("login-message");
    private By mensajeInicio = By.cssSelector("#login-section h2");

    // Inicio
    private By mensajeBienvenida = By.cssSelector("#menu-section h2");
    private By botonTransferenciaBancaria = By.id("btn-transfer");
    private By botonConsultaSaldo = By.id("btn-balance");
    private By botonCerrarSesion = By.id("btn-logout");

    // Transferencia Bancaria
    private By inputCuentaDestino = By.id("destino");
    private By inputMonto = By.id("monto");
    private By inputMotivo = By.id("motivo");
    private By botonTransferir = By.cssSelector("#transfer-form button");
    private By botonCancelar = By.id("cancel-transfer");
    private By mensajeTransferencia = By.id("transfer-message");

    // Consulta de Saldo
    private By mensajeSaldo = By.id("balance-info");
    private By botonVolver = By.id("back-menu");

    public BancaFicticiaPage(WebDriver driver) {
        this.driver = driver;
    }

    // Metodos de Login:
    // Login exitoso con usuario válido
    // mensajeBienvenida exitoso contiene "Bienvenido, [username]"
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
    }

    public String getWelcomeMessage() {
        return driver.findElement(mensajeBienvenida).getText();
    }

    // Login fallido con credenciales incorrectas
    // mensajeFallido contiene "Credenciales incorrectas"

    public String getLoginErrorMessage() {
        return driver.findElement(mensajeFallido).getText();
    }

    // Metodos de Inicio:
    // Consulta de Saldo

    public void clickConsultaSaldo() {
        driver.findElement(botonConsultaSaldo).click();
    }

    public String getSaldoMessage() {
        return driver.findElement(mensajeSaldo).getText();
    }

    public void clickVolverDesdeConsultaSaldo() {
        driver.findElement(botonVolver).click();
    }

    // Metodos de Transferencia Bancaria:
    public void clickTransferenciaBancaria() {
        driver.findElement(botonTransferenciaBancaria).click();
    }

    public void enterCuentaDestino(String cuentaDestino) {
        driver.findElement(inputCuentaDestino).sendKeys(cuentaDestino);
    }

    public void enterMonto(String monto) {
        driver.findElement(inputMonto).sendKeys(monto);
    }

    public void enterMotivo(String motivo) {
        driver.findElement(inputMotivo).sendKeys(motivo);
    }

    public void clickTransferir() {
        driver.findElement(botonTransferir).click();
    }

    // Transferencia bancaria exitosa
    // mensajeTransferencia contiene "Transferencia exitosa"
    // Transferencia con saldo insuficiente
    // mensajeTransferencia contiene "Saldo insuficiente"
    public String getTransferMessage() {
        return driver.findElement(mensajeTransferencia).getText();
    }

    // Cancelar transferencia
    public void clickCancelarTransferencia() {
        driver.findElement(botonCancelar).click();
    }

    // Metodo de logout y retorno al login
    public void clickCerrarSesion() {
        driver.findElement(botonCerrarSesion).click();
    }

    public String getLoginSectionMessage() {
        return driver.findElement(mensajeInicio).getText();
    }

}
