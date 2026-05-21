package com.qentelli.MavenDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.MavenDemo.base.BaseTest;
import com.qentelli.MavenDemo.pages.CartPage;
import com.qentelli.MavenDemo.pages.ProductsPage;


public class CartTest extends BaseTest {

    @Test
    public void verifyProductInCart() throws Exception {

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.clickAddToCart();

        Thread.sleep(2000);

        CartPage cartPage = new CartPage(driver);

        cartPage.clickCartIcon();

        Thread.sleep(2000);

        

        String actualProduct = cartPage.getProductName();

        Assert.assertEquals(actualProduct, "Sauce Labs Backpack");
    }
}