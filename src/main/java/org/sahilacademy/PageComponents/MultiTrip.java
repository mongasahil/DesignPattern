package org.sahilacademy.PageComponents;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.sahilacademy.AbstractComponents.AbstractComponent;
import org.sahilacademy.AbstractComponents.SearchFlightAvail;

import java.util.HashMap;
import java.util.function.Consumer;

public class MultiTrip extends AbstractComponent implements SearchFlightAvail
{

    private By modalPopup = By.id("MultiCityModelAlert");

    private By multiCity_rdo = By.id("ctl00_mainContent_rbtnl_Trip_2");

    private By from = By.id("ctl00_mainContent_ddl_originStation1_CTXT");

    private By fromSecond = By.id("ctl00_mainContent_ddl_originStation2_CTXT");

    private By to = By.id("ctl00_mainContent_ddl_destinationStation1_CTXT");

    private By toSecond = By.id("ctl00_mainContent_ddl_destinationStation2_CTXT");

    private By submit = By.id("ctl00_mainContent_btn_FindFlights");

    public MultiTrip(WebDriver driver, By sectionElement)
    {
        super(driver,sectionElement);
    }

    @Override
    public void checkAvail(HashMap<String, String> reservationDetails)
    {
        makeStateReady(s->selectOriginCity(reservationDetails.get("origin")));
        // make state ready for what? select origincity method.
        // we are giving  that as the lamda expression for this consumer
        selectDestinationCity(reservationDetails.get("destination"));
        selectOriginCity2(reservationDetails.get("fromSecond"));
        selectDestinationCity2(reservationDetails.get("toSecond"));
        findElement(submit).click();
    }

    public void selectOriginCity(String origin)
    {
        findElement(from).click();

        findElement(By.xpath("//a[@value='"+origin+"']")).click();
    }

    public void selectOriginCity2(String origin)
    {
        findElement(fromSecond).click();

        findElement(By.xpath("(//a[@value='"+origin+"'])[3]")).click();
    }

    public void selectDestinationCity(String destination)
    {
        findElement(to).click();
        findElement(By.xpath("(//a[@value='"+destination+"'])[2]")).click();
    }

    public void selectDestinationCity2(String destination)
    {
        findElement(toSecond).click();
        findElement(By.xpath("(//a[@value='"+destination+"'])[3]")).click();
    }



    public void makeStateReady(Consumer<MultiTrip> consumer)
    {
        // pre-requisites code
        System.out.println("I am inside Multi trip");
        findElement(multiCity_rdo).click();
        findElement(modalPopup).click();
        waitForElementToDisappear(modalPopup);
        consumer.accept(this);
        System.out.println("I am done");
        // it means, function belongs to this class, using accept(this), we make it generic
        // consumer.validateCalender() , if we do like this, then it will do only for validate calender

    }



}
