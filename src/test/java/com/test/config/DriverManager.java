package com.test.config;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class DriverManager {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;
    private static Scenario scenario;

    // URL base
    public static String getBaseUrl() {
        return System.getProperty("baseUrl", "https://www.saucedemo.com/");
    }

    // Obtener la página actual
    public static Page getPage() {
        return page;
    }

    // ========================
    // CONFIGURACIÓN INICIAL
    // ========================
    @Before(order = 0)
    public void iniciarNavegador() {

        System.out.println("Iniciando navegador...");

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("chrome")
                        .setHeadless(false)
                        .setSlowMo(1000)
                        .setArgs(java.util.Arrays.asList("--start-maximized"))
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(null)
        );

        page = context.newPage();
    }

    // Guardar escenario actual (para screenshots)
    @Before(order = 1)
    public void guardarEscenario(Scenario escenario) {
        scenario = escenario;
    }

    // ========================
    // CIERRE DEL NAVEGADOR
    // ========================
    @After
    public void cerrarNavegador() {

        System.out.println("Cerrando navegador...");

        if (page != null) {
            page.close();
        }

        if (context != null) {
            context.close();
        }

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }
    }

    // ========================
    // SCREENSHOT
    // ========================
    public static void screenShot() {

        if (scenario != null && page != null) {

            byte[] evidencia = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true)
            );

            scenario.attach(evidencia, "image/png", "screenshot");
        }
    }
}