package com.nttdata.screens;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductGalleryScreen extends PageObject {
    @AndroidFindBy(accessibility = "test-Cart")
    private WebElement cartIcon;

    @AndroidFindBy(accessibility = "test-PRODUCTS")
    private WebElement productsHeader;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"test-Item title\"]")
    private List<WebElement> productTitles;

    @AndroidFindBy(accessibility = "test-Add To Cart button")
    private List<WebElement> addToCartButtons;

    public boolean isProductGalleryDisplayed() {
        return productsHeader.isDisplayed();
    }

    public void addProductToCart(String productName, int units) {
        for (int i = 0; i < productTitles.size(); i++) {
            if (productTitles.get(i).getText().equals(productName)) {
                for (int j = 0; j < units; j++) {
                    addToCartButtons.get(i).click();
                }
                break;
            }
        }
    }

    public void clickCartIcon() {
        cartIcon.click();
    }
}
