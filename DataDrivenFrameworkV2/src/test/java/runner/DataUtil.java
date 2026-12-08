/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author JonathanSaddler
 */
public class DataUtil {
    public Map<String, String> loadClassMethods() {
        Map<String, String> classMethodMap = new HashMap<String, String>();
        String classPath = "src/test/resources/ProjectJSONs/classmethods.json";

        try(FileReader reader = new FileReader(classPath, StandardCharsets.UTF_8)) { 
            JsonObject classJSON = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray classDetails = classJSON.get("classdetails").getAsJsonArray();
            for(int i = 0; i < classDetails.size(); i++) {
                JsonObject classDetail = (JsonObject) classDetails.get(i);
                String className = classDetail.get("class").getAsString();
                JsonArray methods = (JsonArray) classDetail.get("methods");
                for(int j = 0; j < methods.size(); j++) { 
                    String methodName = methods.get(j).getAsString();
                    classMethodMap.put(methodName, className);
                }
            }
        } catch(IOException e) {  throw new RuntimeException(e); }
        System.out.println(classMethodMap);
        return classMethodMap;
    }
}
