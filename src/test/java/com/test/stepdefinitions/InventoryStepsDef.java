package com.test.stepdefinitions;

import com.microsoft.playwright.Page;
import com.test.steps.InventorySteps;
import io.cucumber.java.es.*;

import static com.test.config.DriverManager.*;

public class InventoryStepsDef {

    private Page page;

    @Y("hago click en el boton añadir a carro de {string}")
    public void agregarProducto(String producto) {

        page = getPage();

        InventorySteps inventory = new InventorySteps(page);
        inventory.agregarProductoAlCarrito(producto);

        screenShot();
    }

    @Entonces("hago click en el carrito de compras")
    public void abrirCarrito() {

        InventorySteps inventory = new InventorySteps(page);
        inventory.abrirCarrito();

        screenShot();
    }
}