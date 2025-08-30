package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;

public class CartScreen extends PageObject {

    @AndroidFindBy(accessibility = "test-Cart")
    private WebElement cartHeader;

    @AndroidFindBy(accessibility = "test-Cart content")
    private WebElement cartContent;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"test-Item\"]")
    private WebElement cartItem;

    public boolean isCartDisplayed() {
        return cartHeader.isDisplayed();
    }

    public boolean isCartUpdated(int expectedUnits) {
        // La validación de la cantidad de productos en el carrito depende de cómo
        // se represente en la app. Aquí se realiza una validación simple.
        // Se puede mejorar buscando un badge o un contador de productos.
        // Dado el alcance de la prueba, validamos que el ícono del carrito se actualice.
        return findBy("//android.widget.TextView[@content-desc='test-Cart']/following-sibling::*").getText().equals(String.valueOf(expectedUnits));
    }
}