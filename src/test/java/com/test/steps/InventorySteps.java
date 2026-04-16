package com.test.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.test.pages.InventoryPage;

public class InventorySteps {

    private InventoryPage inventoryPage;

    public InventorySteps(Page page){
        this.inventoryPage = new InventoryPage(page);
    }

    public String obtenerTitulo(){
        return inventoryPage.productsTitle.textContent();
    }

    public void agregarProductoAlCarrito(String nombreProducto){

        int total = inventoryPage.itemsCards.count();

        for (int i = 0; i < total; i++) {

            Locator card = inventoryPage.itemsCards.nth(i);
            String nombre = card.locator("div.inventory_item_name").innerText();

            if (nombre.equalsIgnoreCase(nombreProducto)) {
                card.locator("button").click();
                System.out.println("Producto agregado: " + nombreProducto);
                return;
            }
        }

        System.out.println("Producto no encontrado: " + nombreProducto);
    }

    public void abrirCarrito(){
        inventoryPage.carrito.click();
    }
}