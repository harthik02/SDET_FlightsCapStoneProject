package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import project_factory.DriverFactory;

public class BaseTest {

    public static   WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.initializeDriver();
        driver.get("https://blazedemo.com/");
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null)
        driver.quit();
    }
}