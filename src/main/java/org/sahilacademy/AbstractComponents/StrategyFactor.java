package org.sahilacademy.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sahilacademy.PageComponents.MultiTrip;
import org.sahilacademy.PageComponents.RoundTrip;

public class StrategyFactor
{
    WebDriver driver;
    By sectionElement = By.id("flightSearchContainer");

    public StrategyFactor(WebDriver driver)
    {
        // To get driver into this class
        this.driver = driver;
    }

    public SearchFlightAvail createStrategy(String strategyType)
    {
        if(strategyType.equalsIgnoreCase("multitrip"))
        {
           return new MultiTrip(driver,sectionElement);
        }

        if(strategyType.equalsIgnoreCase("roundtrip"))
        {
            return new RoundTrip(driver,sectionElement);
        }

        // if no condition match then

        return null;
    }
}
