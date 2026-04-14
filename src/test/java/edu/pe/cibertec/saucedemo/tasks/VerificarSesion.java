package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerificarSesion {
    private final Page page;

    public VerificarSesion(Page page) {
        this.page = page;
    }

    public void isActive() {
        assertThat(page.locator("[data-test='shopping-cart-link']")).isVisible();
        assertThat(page.locator("[data-test='inventory-list']")).isVisible();
    }

    public void hasTitle(String title) {
        assertThat(page.locator("[data-test='title']")).containsText(title);
    }
}
