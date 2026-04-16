package com.test.steps;

import com.microsoft.playwright.Page;
import com.test.pages.CarritoPage;

public class CarritoSteps {

    private CarritoPage carritoPage;

    public CarritoSteps(Page page){
        this.carritoPage = new CarritoPage(page);
    }
    public void hacerCheckout(){
        carritoPage.checkout.click();
    }
}