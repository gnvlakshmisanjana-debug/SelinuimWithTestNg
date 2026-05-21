package com.qentelli.MavenDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.qentelli.MavenDemo.base.BaseTest;
import com.qentelli.MavenDemo.pages.ProductsPage;

public class ProductTest extends BaseTest {

    private static final Logger log =
            LogManager.getLogger(ProductTest.class);

    @Test
    public void addProductToCartTest() throws Exception {

        log.info("Product Test Started");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.clickAddToCart();

        log.info("Product Added Successfully");

        Thread.sleep(2000);

        String cartCount = productsPage.getCartCount();

        log.info("Cart Count : " + cartCount);

        Assert.assertEquals(cartCount, "1");

        log.info("Product Test Passed");
    }
}