package com.test.steps;

import com.microsoft.playwright.Page;
import com.test.pages.DetailPage;

public class DetailSteps {

    private DetailPage detailPage;

    public DetailSteps(Page page){
        this.detailPage = new DetailPage(page);
    }

    public void finalizarCompra(){
        detailPage.finish.click();
    }
}