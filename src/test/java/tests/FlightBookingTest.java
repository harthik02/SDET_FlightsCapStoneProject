package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import data.FlightDataProvider;
import pages.ConfirmationPage;
import pages.FlightsPage;
import pages.HomePage;
import pages.PurchasePage;


@Listeners(listeners.TestListener.class)
public class FlightBookingTest extends BaseTest {

@Test(dataProvider = "flightData", dataProviderClass = FlightDataProvider.class)

public void completeFlightBooking(

String from,
String to,
String name,
String address,
String city,
String state,
String zip,
String card,
String month,
String year,
String cardName)

{

HomePage home = new HomePage(driver);

home.selectDepartureCity(from);
home.selectDestinationCity(to);
home.clickFindFlights();


FlightsPage flights = new FlightsPage(driver);

flights.verifyFlightsDisplayed();
flights.selectFlight();


PurchasePage purchase = new PurchasePage(driver);

purchase.enterPassengerDetails(name,address,city,state,zip);
purchase.enterPaymentDetails(card,month,year,cardName);
purchase.clickPurchase();


ConfirmationPage confirm = new ConfirmationPage(driver);

confirm.verifyBookingSuccessful();

}

}