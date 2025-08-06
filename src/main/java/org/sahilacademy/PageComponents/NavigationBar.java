package org.sahilacademy.PageComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sahilacademy.AbstractComponents.AbstractComponent;

public class NavigationBar extends AbstractComponent
{
    By flights = By.cssSelector("[title='Flights']");
    By links = By.cssSelector("a");

    public NavigationBar(WebDriver driver, By sectionElement)
    {
        super(driver, sectionElement);
    }

    public String getFilghtAttribute()
    { // here find element contains the element of header, in header it search for title = flights
        return findElement(flights).getAttribute("class");
    }

    public int getLinkCount()
    {
      return  findElements(links).size();
    }

}
