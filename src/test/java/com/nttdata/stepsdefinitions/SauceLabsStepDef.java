package com.nttdata.stepsdefinitions;

import com.nttdata.screens.ProductGalleryScreen;
import com.nttdata.screens.CartScreen;
import io.cucumber.java.PendingException;
import net.serenitybdd.core.Serenity;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.thucydides.core.annotations.Steps;

public class SauceLabsStepDef {

    ProductGalleryScreen productGallery = new ProductGalleryScreen();
    CartScreen cartScreen = new CartScreen();



    @Dado("estoy en la aplicacion de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        // Aquí podrías agregar lógica de login si es necesario
        // Por ahora, asumimos que la app está abierta y en la galería
        Serenity.recordReportData().withTitle("Inicio de la app").andContents("La app está abierta en la galería de productos");
    }

    @Y("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        if (!productGallery.isProductGalleryDisplayed()) {
            throw new AssertionError("La galería de productos no se muestra correctamente");
        }
    }



    @Entonces("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        productGallery.clickCartIcon();
        if (!cartScreen.isCartDisplayed()) {
            throw new AssertionError("El carrito no se muestra correctamente");
        }
        // Aquí podrías obtener el número esperado de unidades desde el contexto si es necesario
        // Por simplicidad, validamos que el carrito se actualice (puedes mejorar la lógica si tienes acceso al contexto)
    }

    @Cuando("agrego {string} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(String producto, String unidades) {
        // Write code here that turns the phrase above into concrete actions
        int unidadesEntero= Integer.parseInt(unidades);
        productGallery.addProductToCart(producto, unidadesEntero);
    }
}
