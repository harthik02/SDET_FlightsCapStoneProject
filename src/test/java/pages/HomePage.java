package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    By departure = By.name("fromPort");
    By destination = By.name("toPort");
    By findFlights = By.xpath("//input[@value='Find Flights']");

    public void selectDepartureCity(String city)
    {
        Select select = new Select(driver.findElement(departure));
        select.selectByVisibleText(city);
    }

    public void selectDestinationCity(String city)
    {
        Select select = new Select(driver.findElement(destination));
        select.selectByVisibleText(city);
    }

    public void clickFindFlights()
    {
        driver.findElement(findFlights).click();
    }
}