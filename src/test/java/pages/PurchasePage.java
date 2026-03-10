package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver)
    {
        this.driver = driver;
    }

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By state = By.id("state");
    By zip = By.id("zipCode");

    By cardType = By.id("cardType");
    By cardNumber = By.id("creditCardNumber");
    By month = By.id("creditCardMonth");
    By year = By.id("creditCardYear");
    By nameOnCard = By.id("nameOnCard");

    By purchaseBtn = By.xpath("//input[@value='Purchase Flight']");

    public void enterPassengerDetails(String n,String add,String c,String s,String z)
    {
        driver.findElement(name).sendKeys(n);
        driver.findElement(address).sendKeys(add);
        driver.findElement(city).sendKeys(c);
        driver.findElement(state).sendKeys(s);
        driver.findElement(zip).sendKeys(z);
    }

    public void enterPaymentDetails(String cardNo,String m,String y,String nameCard)
    {
        driver.findElement(cardNumber).clear();
        driver.findElement(cardNumber).sendKeys(cardNo);

        driver.findElement(month).clear();
        driver.findElement(month).sendKeys(m);

        driver.findElement(year).clear();
        driver.findElement(year).sendKeys(y);

        driver.findElement(nameOnCard).sendKeys(nameCard);
    }

    public void clickPurchase()
    {
        driver.findElement(purchaseBtn).click();
    }
}