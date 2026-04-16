package com.test.steps;

import com.microsoft.playwright.Page;
import com.test.pages.CheckoutPage;

public class CheckoutSteps {

    private CheckoutPage checkoutPage;

    public CheckoutSteps(Page page){
        this.checkoutPage = new CheckoutPage(page);
    }

    public void completarFormulario(String nombre, String apellido, String zip){
        checkoutPage.nombre.fill(nombre);
        checkoutPage.apellido.fill(apellido);
        checkoutPage.zipcode.fill(zip);
    }

    public void continuar(){
        checkoutPage.continuar.click();
    }
}