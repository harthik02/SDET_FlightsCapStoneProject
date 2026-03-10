package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = BaseTest.driver;

        ScreenshotUtils.captureScreenshot(driver, result.getName());

        System.out.println("Screenshot captured for failed test: " + result.getName());
    }

}