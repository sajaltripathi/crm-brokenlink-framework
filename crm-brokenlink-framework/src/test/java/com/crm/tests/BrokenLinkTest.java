package com.crm.tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import com.crm.utilities.*;

public class BrokenLinkTest extends BaseClass {

    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setupReport() {
        extent = ExtentManager.getReport();
        test = extent.createTest("Broken Link Test");
    }

    @BeforeMethod
    public void launch() {
        setup();
        driver.get("https://example.com");
    }

    @Test
    public void checkBrokenLinks() {

        List<WebElement> links = driver.findElements(By.tagName("a"));

        test.info("Total links: " + links.size());

        BrokenLinkUtility.checkLinks(links);

        test.pass("Execution completed");
    }

    @AfterMethod
    public void tearDownTest(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            String path = ScreenshotUtil.captureScreenshot(driver, result.getName());

            test.fail("Test Failed: " + result.getName());
            test.addScreenCaptureFromPath(path);

        } else if (result.getStatus() == ITestResult.SUCCESS) {

            test.pass("Test Passed");
        }

        driver.quit();
    }

    @AfterClass
    public void flushReport() {
        extent.flush();
    }
}