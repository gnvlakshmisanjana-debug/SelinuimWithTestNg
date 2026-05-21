package com.qentelli.MavenDemo.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qentelli.MavenDemo.base.BaseTest;
import com.qentelli.MavenDemo.reports.ExtentManager;
import com.qentelli.MavenDemo.utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getReportInstance();

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getName());

        System.out.println("Test Started : " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        System.out.println("Test Passed : " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail("Test Failed");

        System.out.println("Test Failed : " + result.getName());

        BaseTest baseTest = (BaseTest) result.getInstance();

        String path = ScreenshotUtils.captureScreenshot(
                baseTest.driver,
                result.getName() + "_FAIL");

        try {

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        System.out.println("Execution Finished");
    }
}