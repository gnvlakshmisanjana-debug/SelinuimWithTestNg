package com.qentelli.MavenDemo.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.MavenDemo.utils.WaitUtils;

public class CartPage {

    private WebDriver driver;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "inventory_item_name")
    private WebElement productName;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void clickCartIcon() throws Exception {

        WaitUtils.waitForVisible(driver, cartIcon, 10);

        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", cartIcon);

        Thread.sleep(2000);
    }

    public String getProductName() {

        WaitUtils.waitForVisible(driver, productName, 10);

        return productName.getText();
    }
}