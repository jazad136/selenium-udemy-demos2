
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package runner;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JonathanSaddler
 */
public class Runner {
    public static void main(String[] args) {
        TestNGRunner testNG = new TestNGRunner(1);
        testNG.createSuite("Manage Stocks", false);
        testNG.addListener("testListener.MyTestNGListener");
        testNG.addTest("Add Stock Test");
        testNG.addTestParameter("action", "addStock");
        
        // add doLogin Test Method
        List<String> includeMethods = new ArrayList<String>();
        includeMethods.add("doLogin");
        testNG.addTestClass("testCases.rediffPortfolio.ManageSessionTest", includeMethods);
        
        // add selectPortfolio Test Method
        includeMethods = new ArrayList<String>();
        includeMethods.add("selectPortfolio");
        testNG.addTestClass("testCases.rediffPortfolio.ManagePortfolioTest", includeMethods);
        
//        // Add addStock Test Methods
//        includeMethods = new ArrayList<String>();
//        includeMethods.add("addStockTest");
//        includeMethods.add("verifyStockIsPresent");
//        includeMethods.add("verifyStockQuantity");
//        includeMethods.add("verifyTransactionHistory");
//        testNG.addTestClass("testCases.rediffPortfolio.ManageStocksTest", includeMethods);
        
        testNG.run();
    }
}
