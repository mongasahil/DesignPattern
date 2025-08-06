package org.sahilacademy;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class BaseTest
{
    public WebDriver initializeDriver()
    {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\monga\\Downloads\\ChromeDriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        return driver;

    }

    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
        // convert json file into string using apache common io jar
        // it expects file object
        String jsonContent =  FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

        // Get Jackson APi with that, you have object mapper class,
        // which will scan your content and then convert to hashmap and all hash map it will wrap into list
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data =   mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
        return data;
    }
}
