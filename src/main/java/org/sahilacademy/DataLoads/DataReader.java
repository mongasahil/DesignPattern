package org.sahilacademy.DataLoads;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataReader
{
    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
        // convert json file into string using apache common io jar
        // it expects file object
       String jsonContent =  FileUtils.readFileToString(new File("reservationDetails.json"), StandardCharsets.UTF_8);

        // Get Jackson APi with that, you have object mapper class,
        // which will scan your content and then convert to hashmap and all hash map it will wrap into list
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data =   mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
        return data;
    }
}
