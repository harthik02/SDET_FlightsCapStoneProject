package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
public class FlightsPage {

    WebDriver driver;

    public FlightsPage(WebDriver driver)
    {
        this.driver = driver;
    }

    By flightsTable = By.xpath("//table");
    By chooseFlight = By.xpath("(//input[@value='Choose This Flight'])[1]");

    public void verifyFlightsDisplayed()
    {
        Assert.assertTrue(driver.findElement(flightsTable).isDisplayed(),
        "Flights list not displayed");
    }

    public void selectFlight()
    {
        driver.findElement(chooseFlight).click();
    }
}