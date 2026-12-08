/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author JonathanSaddler
 */
public class JSONRunner2 {
    /*
     * Example: 
    @JsonAdapter(UserJsonAdapter.class)
    public class User {
      public final String firstName, lastName;
      private User(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
      }
    }
    public class UserJsonAdapter extends TypeAdapter<User> {
      @Override public void write(JsonWriter out, User user) throws IOException {
        // implement write: combine firstName and lastName into name
        out.beginObject();
        out.name("name");
        out.value(user.firstName + " " + user.lastName);
        out.endObject();
        // implement the write method
      }
      @Override public User read(JsonReader in) throws IOException {
        // implement read: split name into firstName and lastName
        in.beginObject();
        in.nextName();
        String[] nameParts = in.nextString().split(" ");
        in.endObject();
        return new User(nameParts[0], nameParts[1]);
      }
    }
    */
    public static void main(String[] args) {
        Map<String, String> classMethods = new DataUtil().loadClassMethods();
        String classPath = "src/test/resources/projectJSONs/testconfig.json";

        try(FileReader reader = new FileReader(classPath, StandardCharsets.UTF_8)) { 
            JsonObject classJSON = JsonParser.parseReader(reader).getAsJsonObject();
            String parallelsuites = classJSON.get("parallelsuites").getAsString();
            JsonArray testsuites = classJSON.get("testsuites").getAsJsonArray();
            TestNGRunner testNG = new TestNGRunner(Integer.parseInt(parallelsuites));
            for(int testID = 0; testID < testsuites.size(); testID++) { 
                JsonObject testsuite = testsuites.get(testID).getAsJsonObject();
                String runmode = testsuite.get("runmode").getAsString();
                String suiteName = testsuite.get("name").getAsString();
                String paralleltests = testsuite.get("paralleltests").getAsString();
                String testdatajsonfile = testsuite.get("testdatajsonfile").getAsString();
                String testdataxlsfile = testsuite.get("testdataxlsfile").getAsString();
                String suitefilename = testsuite.get("suitefilename").getAsString();
//                System.out.println(testName + "----" + runmode);
                boolean pTest = false;
                if(paralleltests.equalsIgnoreCase("Yes")) { 
                    pTest = true;
                }                
                testNG.createSuite(suiteName, pTest);
                String suitePath = "src/test/resources/projectJSONs/" + suitefilename;
                try(FileReader suiteReader = new FileReader(suitePath, StandardCharsets.UTF_8)) { 
                    JsonObject suiteJson = JsonParser.parseReader(suiteReader).getAsJsonObject();
                    JsonArray suiteTestCases = suiteJson.get("testcases").getAsJsonArray();
                    
                    for(int suiteTest = 0; suiteTest < suiteTestCases.size(); suiteTest++) { 
                        JsonObject suiteTestCase = suiteTestCases.get(suiteTest).getAsJsonObject();
                        JsonArray parameterNames = null;
                        JsonElement testRead = suiteTestCase.get("parameterNames");
                        if(testRead != null) { 
                            parameterNames = testRead.getAsJsonArray();
                        }
                        JsonArray executions = suiteTestCase.get("executions").getAsJsonArray();
                        for(int execution = 0; execution < executions.size(); execution++) { 
                            JsonObject testCase = executions.get(execution).getAsJsonObject();
                            String executionname = testCase.get("executionname").getAsString();
                            String dataflag = testCase.get("dataflag").getAsString();
                            JsonArray parameternames = null;
                            JsonArray parametervalues = null;
                            testRead = testCase.get("parameternames");
                            if(testRead != null) parameternames = testRead.getAsJsonArray();
                            testRead = testCase.get("parametervalues");
                            if(testRead != null) parametervalues = testRead.getAsJsonArray();
                            JsonArray methods = testCase.get("methods").getAsJsonArray();
                            testNG.addTest(executionname);
                            if(parameternames != null && parametervalues != null) {
                                for(int params= 0; params < parameternames.size(); params++) { 
                                    testNG.addTestParameter(
                                        parameternames.get(params).getAsString(),
                                        parametervalues.get(params).getAsString());
                                }
                            }
                            List<String> includeMethods = new ArrayList<>();
                            for(int methodId = 0; methodId < methods.size(); methodId++) { 
                                String methodName = methods.get(methodId).getAsString();
                                String className = classMethods.get(methodName);
                                if(methodId == methods.size()-1 || !(classMethods.get(methods.get(methodId+1).getAsString())).equals(className)) {
                                    // next method is from different class
                                    includeMethods.add(methodName);
                                    testNG.addTestClass(className, includeMethods);
                                    System.out.println(className + " --- " + includeMethods.toString());
                                    includeMethods = new ArrayList<>();
                                }
                                else {
                                    includeMethods.add(methodName);
                                }
                            }
                        }
                        System.out.println("****************");
                    }
                } catch(IOException e) {  throw new RuntimeException(e); }
            }
            testNG.run();
        } catch(IOException e) {  throw new RuntimeException(e); }
    }
}
