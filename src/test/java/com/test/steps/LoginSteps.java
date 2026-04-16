package com.test.steps;

import com.microsoft.playwright.Page;
import com.test.pages.LoginPage;

public class LoginSteps {

    private LoginPage loginPage;

    public LoginSteps(Page page){
        this.loginPage = new LoginPage(page);
    }

    public void escribirUsuario(String usuario){
        System.out.println("Escribiendo usuario: " + usuario);
        loginPage.userInput.fill(usuario);
    }

    public void escribirPassword(String password){
        System.out.println("Escribiendo password");
        loginPage.passInput.fill(password);
    }

    public void hacerLogin(){
        System.out.println("Haciendo login");
        loginPage.loginButton.click();
    }

    public boolean esVisibleMensajeError(){
        try {
            loginPage.errorMessage.waitFor();
            return loginPage.errorMessage.isVisible();
        } catch (Exception e) {
            return false;
        }
    }
}