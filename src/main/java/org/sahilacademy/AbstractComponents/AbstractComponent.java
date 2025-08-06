package org.sahilacademy.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class AbstractComponent
{
    WebElement sectionElement;
    WebDriver driver;
    public AbstractComponent(WebDriver driver, By sectionElement)
    {
        this.sectionElement = driver.findElement(sectionElement);
        this.driver = driver;
    }

    public AbstractComponent()
    {

    }

    public WebElement findElement(By findElementBy)
    {
        return sectionElement.findElement(findElementBy);
    }

    public List<WebElement> findElements(By findElementBy)
    {
        return sectionElement.findElements(findElementBy);
    }

    public void waitForElementToDisappear(By elementName)
    {
        WebDriverWait wait = new WebDriverWait(driver,5);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(elementName));
    }


}
