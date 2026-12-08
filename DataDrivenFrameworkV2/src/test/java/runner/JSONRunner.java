/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

/**
 *
 * @author JonathanSaddler
 */
public class JSONRunner {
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
        
        
//        ClassType classType = readJson.getClassType();
//        TestSuiteType[] testsuites = classType.getTestsuites();
//        for(int testID = 0; testID < testsuites.length; testID++) { 
//            TestSuiteType testsuite = testsuites[testID];
//            String name = testsuite.getTestName();
//            String runmode = testsuite.getRunmode();
//            String paralleltests = testsuite.getParalleltests();
//            String testdatajsonfile = testsuite.getTestdatajsonfile();
//            String testdataxlsfile = testsuite.getTestdataxlsfile();
//            String suitefilename = testsuite.getSuitefilename();
//        }
        
    }
    
//    @JsonAdapter
    public static class ClassJsonAdapter { 
    }
    public static class TestSuiteType { 
        private String testName;
        private String runmode;
        private String paralleltests;
        private String testdatajsonfile;
        private String testdataxlsfile;
        private String suitefilename;

        public String getTestName() {
            return testName;
        }

        public void setTestName(String testName) {
            this.testName = testName;
        }

        public String getRunmode() {
            return runmode;
        }

        public void setRunmode(String runmode) {
            this.runmode = runmode;
        }

        public String getParalleltests() {
            return paralleltests;
        }

        public void setParalleltests(String paralleltests) {
            this.paralleltests = paralleltests;
        }

        public String getTestdatajsonfile() {
            return testdatajsonfile;
        }

        public void setTestdatajsonfile(String testdatajsonfile) {
            this.testdatajsonfile = testdatajsonfile;
        }

        public String getTestdataxlsfile() {
            return testdataxlsfile;
        }

        public void setTestdataxlsfile(String testdataxlsfile) {
            this.testdataxlsfile = testdataxlsfile;
        }

        public String getSuitefilename() {
            return suitefilename;
        }

        public void setSuitefilename(String suitefilename) {
            this.suitefilename = suitefilename;
        }

        @Override
        public String toString() {
            return "TestSuiteType{" + "testName=" + testName + ", runmode=" + runmode + ", paralleltests=" + paralleltests + ", testdatajsonfile=" + testdatajsonfile + ", testdataxlsfile=" + testdataxlsfile + ", suitefilename=" + suitefilename + '}';
        }
    }
    public static class ClassType { 
        String parallelSuites;
        TestSuiteType[] testsuites; 
        public TestSuiteType[] getTestsuites() { 
            return testsuites;
        }
        public void setTestsuites(TestSuiteType[] value) {
            this.testsuites = value;
        }

        public String getParallelSuites() {
            return parallelSuites;
        }
        public void setParallelSuites(String parallelSuites) {
            this.parallelSuites = parallelSuites;
        }
        
    }
}
