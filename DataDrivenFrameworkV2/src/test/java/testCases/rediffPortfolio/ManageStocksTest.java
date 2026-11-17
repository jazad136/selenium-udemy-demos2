/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testCases.rediffPortfolio;

import org.testng.ITestContext;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 *
 * @author JonathanSaddler
 */
public class ManageStocksTest extends BaseTest{
    
    @Parameters({"action"})
    @Test
    public void modifyStock(String action, ITestContext context) throws Exception { 
        String companyName = "YES Bank Ltd.";
        String modifiedQuantity = "100";
        String stockPrice = "150";
        String selectionDate = "17-03-2023";
        
        app.i("Modifying Quantity :: " + modifiedQuantity + " of Stock :: " + companyName);
        
        int quantityBeforeSelling = (int) context.getAttribute("quantityBeforeSelling");
        context.setAttribute("quantityBeforeSelling", quantityBeforeSelling);
        
        app.goToBuySell(companyName);
        if(action.contains("addStock")) {  
            app.selectByVisibleText("equityaction_id", "Buy");
        }
        else {
            app.selectByVisibleText("equityaction_id", "Sell");
        }
        app.click("buySellCalendar_id");
        app.selectDateFromCalendar(selectionDate);
        app.type("buysellqty_id",modifiedQuantity);
        app.type("buysellprice_id",stockPrice);
        app.click("buySellStockButton_id");
        app.waitForWebPageToLoad();
        app.i("Stock :: " + companyName + " modified Successfully...");
    }
    
    @Parameters({"action"})
    @Test
    public void verifyStockQuantity(String action, ITestContext context) { 
        String companyName = "YES Bank Ltd.";
        int modifiedQuantity = 100;
        int expectedModifiedQuantity = 0;
        
        app.i("Verify Stock Quantity After Action :: " + action);
        int quantity = app.findCurrentStockQuantity(companyName);
        int quantityBeforeSelling = (int) context.getAttribute("quantityBeforeSelling");
        
        if(action.equals("sellStock")) {  
            expectedModifiedQuantity = quantityBeforeSelling - quantity;
        }
        else if(action.equals("addStock")) {
            expectedModifiedQuantity = quantity - quantityBeforeSelling;
        }
        
        app.i("Earlier Stock Quantity : " + quantityBeforeSelling);
        app.i("New Stock Quantity : " + quantity);
        if(expectedModifiedQuantity != modifiedQuantity)  
            app.reportFailure("Expected Modified Quantity is not matching", true);
        
        app.i(companyName + " :: New Stock Quantity is -- " + quantity);
    }
    @Parameters({"action"})
    @Test
    public void verifyTransactionHistory(String action, ITestContext context) { 
        String companyName = "YES Bank Ltd.";
        String modifiedQuantity = "100";
        
        app.i("Verify Stock Transaction History After Add Stock.");
        app.openTransactionHistory(companyName);
        String quantityDisplayed = app.getText("transactionTable_xpath");
        
        if(!modifiedQuantity.equals(quantityDisplayed)) { 
            app.reportFailure("Got changed quantity in transaction history", true);
        }
        
        if(action.equals("sellStock")) { // only act in case of sellStock not buyStock
            quantityDisplayed = "-" + quantityDisplayed;
        }
        app.i("Latest Change in Stock : " + companyName + " is :: " + quantityDisplayed);
    }
    
    @Test
    public void addStockTest() throws InterruptedException{ 
        app.i("Adding Stocks in Portfolio...");
        String companyName = "YES Bank";
        String selectionDate = "10-07-2022";
        String stockQuantity = "200";
        String stockPrice = "100";
        
        app.i("Selecting Stocks in Portfolio");
        app.click("addStock_id");
        app.type("addstockname_id", companyName);
        app.wait(2);
        app.clickEnterKey("addstockname_id");
        app.click("stockPurchaseDate_id");
        app.selectDateFromCalendar(selectionDate);
        app.type("addstockqty_id", stockPrice);
        app.click("addStockButton_id");
        app.waitForWebPageToLoad();
        app.i("Stock Added Successfully...");
    }
    @Test
    public void verifyStockIsPresent() { 
        String companyName = "YES Bank Ltd.";
        app.i("Verifying Added Stock in Portfolio...");
        int rowNum = app.getRowNumWithCellData("stockTable_id", companyName);
        if(rowNum == -1) { 
            app.reportFailure(companyName + " is not present in Stock List!!! ", true);
        }
        
    }
    public void modifyStockTest() { 
        app.i("Modifying Stocks in Portfolio...");
    }
}
