package com.qentelli.MavenDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.MavenDemo.base.BaseTest;
import com.qentelli.MavenDemo.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        String actualTitle = loginPage.getProductsTitle();

        Assert.assertEquals(actualTitle, "Products");

        System.out.println("Valid Login Successful");
    }

    @Test
    public void invalidLoginTest() {

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid_user", "wrong_password");

        String errorMessage = loginPage.getErrorMessage();

        System.out.println(errorMessage);

        Assert.assertTrue(errorMessage.contains("Epic sadface"));

        System.out.println("Invalid Login Verified");
    }
}