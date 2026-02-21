package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class TestListener implements ITestListener {

    public void onTestFailure(ITestResult result) {

        Object testClass = result.getInstance();

        WebDriver driver =
            ((BaseTest) testClass).getDriver();

        String testName = result.getName();

        ScreenshotUtil.Capture(driver, testName);

        System.out.println("Screenshot captured for failed test: "
                + testName);
    }
}
