package org.sahilacademy.PageComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sahilacademy.AbstractComponents.AbstractComponent;

public class FooterNav extends AbstractComponent
{
    WebDriver driver;

    // When selenium executes any methods, in the class - scope of the selenium
    // should be in the footer only

    By flights = By.cssSelector("[title='Flights']");
    By links = By.cssSelector("a");

    public FooterNav(WebDriver driver, By sectionElement)
    {
        super(driver, sectionElement);
        // when you inherit , parent class, you should invoke parent class constructor
        // in your own child constructor
    }

    public FooterNav() {
        super();
    }


    public String getFilghtAttribute()
    { // here find element contains the element of footer, in footer it search for title = flights
        return findElement(flights).getAttribute("class");
    }

    public int getLinkCount()
    {
        return findElements(links).size();
    }


}
