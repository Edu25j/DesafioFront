package com.test.stepdefinitions;

import com.microsoft.playwright.Page;
import com.test.steps.*;
import io.cucumber.java.es.*;

import static com.test.config.DriverManager.*;

public class CarritoStepsDef {

    private Page page;

    @Y("hago click en el boton checkout")
    public void irACheckout() {

        page = getPage();

        CarritoSteps carrito = new CarritoSteps(page);
        carrito.hacerCheckout();

        screenShot();
    }

    @Y("lleno los campos de informacion nombre: {string}, apellido: {string} y zipcode: {string}")
    public void llenarFormulario(String nombre, String apellido, String zip) {

        CheckoutSteps checkout = new CheckoutSteps(page);
        checkout.completarFormulario(nombre, apellido, zip);

        screenShot();
    }

    @Y("hago click en el boton continuar")
    public void continuarCompra() {

        CheckoutSteps checkout = new CheckoutSteps(page);
        checkout.continuar();

        screenShot();
    }

    @Y("hago click en Finish")
    public void finalizarCompra() {

        DetailSteps detail = new DetailSteps(page);
        detail.finalizarCompra();

        screenShot();
    }
}