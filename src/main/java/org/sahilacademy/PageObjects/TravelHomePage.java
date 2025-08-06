package org.sahilacademy.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sahilacademy.AbstractComponents.SearchFlightAvail;
import org.sahilacademy.AbstractComponents.StrategyFactor;
import org.sahilacademy.PageComponents.FooterNav;
import org.sahilacademy.PageComponents.MultiTrip;
import org.sahilacademy.PageComponents.NavigationBar;

import java.util.HashMap;

public class TravelHomePage {

    By footerNavSectionElement = By.id("traveller-home"); // footer div name
    By headerNavSectionElement = By.id("buttons"); // header div name
    WebDriver driver;

    SearchFlightAvail searchFlightAvail;



    public TravelHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goTo() {
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
    }

    public NavigationBar getNavigationBar() {
        return new NavigationBar(driver, headerNavSectionElement);
    }

    public FooterNav getFooterNav() {
        return new FooterNav(driver, footerNavSectionElement);
    }

    public void setBookingStrategy(String strategyType)
    {
        // Creation of Object of Strategy factor to access the things in the class
        StrategyFactor strategyFactor = new StrategyFactor(driver);
        // since return type is a interface, therefore, we put it in interface variable
        searchFlightAvail= strategyFactor.createStrategy(strategyType);

    }

    public void checkAvail(HashMap<String, String> reservationDetails)
    {
         // Check avail method is a real trick here based upon the object, it will call the object's class method
        // Whether be round trip or multi trip
        searchFlightAvail.checkAvail(reservationDetails);
    }


}
