package com.qentelli.MavenDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.MavenDemo.utils.WaitUtils;

public class ProductsPage {

    WebDriver driver;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement addToCartButton;

    @FindBy(className = "shopping_cart_badge")
    WebElement cartBadge;

    public ProductsPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void clickAddToCart() {

        WaitUtils.waitForVisible(driver, addToCartButton, 10);

        addToCartButton.click();
    }

    public String getCartCount() {

        WaitUtils.waitForVisible(driver, cartBadge, 10);

        return cartBadge.getText();
    }
}