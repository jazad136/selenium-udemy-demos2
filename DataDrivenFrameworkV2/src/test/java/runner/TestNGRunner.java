/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlSuite.ParallelMode;
import org.testng.xml.XmlTest;

/**
 *
 * @author JonathanSaddler
 */
public class TestNGRunner {
    /**
     * TestNG -- Object of complete TestNG
     * XmlSuite - Single Test Suite
     * List<XmlSuite> - List of all Test Suites
     * XmlTest - Test within Suite
     * List<XmlTest> - All Tests under Single Suite
     * Map<String, String> - Test Parameters
     * XmlClass - Single Test Class
     * List<XmlClass> - All Test Classes within Single Test Case
     * XmlInclude addTestMethods
     */
    TestNG testNg;
    XmlSuite suite;
    List<XmlSuite> allSuites;
    XmlTest test;
    Map<String, String> testParameters;
    XmlClass testClass;
    List<XmlClass> testClasses;
    public TestNGRunner(int suiteThreadPoolSize) { 
        testNg = new TestNG();
        allSuites = new ArrayList<XmlSuite>();
        testNg.setSuiteThreadPoolSize(suiteThreadPoolSize);
        testNg.setXmlSuites(allSuites);
    }
    public void run() { 
        testNg.run();
    }
    public void addListener(String listenerFile) { 
        suite.addListener(listenerFile);
    }
    /**
     * Create a testNG XML Test Class object
     * Preconditions: This method should be called after addTest,createSuite are called
     * @param className the name of the 
     * @param includedMethodNames 
     */
    public void addTestClass(String className, List<String> includedMethodNames) { 
        testClass = new XmlClass(className);
        List<XmlInclude> classMethods = new ArrayList<>();
        int priority = 1;
        for(String methodName : includedMethodNames) { 
            XmlInclude method = new XmlInclude(methodName, priority);
            classMethods.add(method);
            priority++;
        }
        testClass.setIncludedMethods(classMethods);
        testClasses.add(testClass);
    }
    /**
     * Create a TestNG XML Test Parameter object
     * Preconditions: This method should be called after addTest,createSuite are called
     * 
     * @param name the name of the test parameter
     * @param value the value of the test parameter
     */
    public void addTestParameter(String name, String value) { 
        testParameters.put(name, value);
    }
    /**
     * Create a TestNG XML Test object
     * Preconditions: this method should be called after createSuite is called
     * @param testName the name of the XML test to be added to the suite
     */
    public void addTest(String testName) { 
        test = new XmlTest(suite);
        test.setName(testName);

        // initially this will be blank
        testParameters = new HashMap<String, String>();
        testClasses = new ArrayList<XmlClass>();

        test.setParameters(testParameters);
        test.setClasses(testClasses);
    }
    
    /**
     * Create a TestNG XML Suite object
     * Preconditions: this method should be called first among all other methods
     * @param suiteName - the name of the XML suite to be added
     * @param parallelTests - whether the suite should run tests defined within, in parallel
     */
    public void createSuite(String suiteName, boolean parallelTests) { 
        suite = new XmlSuite();
        suite.setName(suiteName);
        if(parallelTests) { 
            suite.setParallel(ParallelMode.TESTS);
        }
        allSuites.add(suite);
    }
}
