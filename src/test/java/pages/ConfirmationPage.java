package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ConfirmationPage {

    WebDriver driver;

    public ConfirmationPage(WebDriver driver)
    {
        this.driver = driver;
    }

    By confirmationMessage = By.xpath("//h1");

    public void verifyBookingSuccessful()
    {
        String msg = driver.findElement(confirmationMessage).getText();

        if(msg.equals("Thank you for your purchase today!"))
        {
            System.out.println("Flight Booking Completed Successfully");
        }
        else if(msg.equals("Booking Failed"))
        {
            Assert.fail("Flight booking failed");
        }
        else
        {
            Assert.fail("Unexpected confirmation message: " + msg);
        }
    }
}