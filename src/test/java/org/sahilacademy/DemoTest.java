package org.sahilacademy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sahilacademy.PageComponents.MultiTrip;
import org.sahilacademy.PageComponents.RoundTrip;
import org.sahilacademy.PageObjects.TravelHomePage;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DemoTest extends BaseTest
{
    WebDriver driver;
    TravelHomePage travelHomePage;

    @BeforeTest
    public void setup()
    {
        driver = initializeDriver();
        travelHomePage = new TravelHomePage(driver);
    }

    @Test(dataProvider = "getData")
    public void flightTest(HashMap<String, String> reservationDetails) throws InterruptedException
    {
        travelHomePage.goTo();
        System.out.println(travelHomePage.getFooterNav().getFilghtAttribute());
        // Validate Header details
        System.out.println(travelHomePage.getNavigationBar().getFilghtAttribute());
        System.out.println(travelHomePage.getNavigationBar().getLinkCount());
        System.out.println(travelHomePage.getFooterNav().getLinkCount());
        travelHomePage.setBookingStrategy("multitrip");

        travelHomePage.checkAvail(reservationDetails);

        Thread.sleep(9000);
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> l = getJsonData(System.getProperty("user.dir")+"//src//test//java//org//sahilacademy//DataLoads//reservationDetails.json");

        return new Object[][]
                {
                        {l.get(0)}, {l.get(1)}

                };
    }

    @AfterTest
    public void tearDown()
    {
        driver.quit();
    }


}
