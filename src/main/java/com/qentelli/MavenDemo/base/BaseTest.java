package com.qentelli.MavenDemo.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.MavenDemo.pages.LoginPage;
import com.qentelli.MavenDemo.utils.CSVReader;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        String[] data = CSVReader.getCSVData("src/main/resources/testdata/testdata.csv");

        if (data != null) {

            loginPage.login(data[0], data[1]);
        }
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}