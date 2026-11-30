/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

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
        ObjectMapper om = new ObjectMapper();
        
    }
}
