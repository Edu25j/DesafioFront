package com.test.stepdefinitions;

import com.microsoft.playwright.Page;
import com.test.steps.InventorySteps;
import com.test.steps.LoginSteps;
import io.cucumber.java.es.*;
import org.junit.jupiter.api.Assertions;

import static com.test.config.DriverManager.*;

public class LoginStepsDef {

    private Page page;

    @Dado("que me encuentro en la página de login de Saucedemo")
    public void abrirPaginaLogin() {
        page = getPage();
        page.navigate(getBaseUrl());
        screenShot();
    }

    @Cuando("inicio sesión con las credenciales usuario: {string} y contraseña: {string}")
    public void iniciarSesion(String usuario, String password) {

        LoginSteps login = new LoginSteps(page);

        login.escribirUsuario(usuario);
        login.escribirPassword(password);
        login.hacerLogin();

        screenShot();
    }

    @Entonces("valido que debería aparecer el título de {string}")
    public void validarTitulo(String esperado) {

        InventorySteps inventory = new InventorySteps(page);
        String titulo = inventory.obtenerTitulo();

        Assertions.assertEquals(esperado, titulo);
    }

    @Entonces("valido que aparece el mensaje de error")
    public void validarErrorLogin() {

        LoginSteps login = new LoginSteps(page);
        boolean visible = login.esVisibleMensajeError();

        Assertions.assertTrue(visible);
        screenShot();
    }
}