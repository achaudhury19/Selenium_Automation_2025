package Action_Items;

import Reusable_Methods.Static_Methods_Logger;
import Reusable_Methods.Annotations_AI7;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class ActionItem_7_CL_1 extends Annotations_AI7 {

    @Test(priority = 1)
    public void SearchNBA() throws InterruptedException {
        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        Thread.sleep(2000);

        //click on the search field
        Static_Methods_Logger.clickMethod(driver, "//*[@name='q']", "Search Field", logger);

        //search NBA
        Static_Methods_Logger.sendKeysMethod(driver, "//*[@name='q']", "NBA", "Search Field", logger);

        //click on search button
        Static_Methods_Logger.clickMethod(driver, "//*[@id='search_icon']", "Search Button", logger);
        Thread.sleep(3000);

        //capture team name and print it
        Static_Methods_Logger.getTextMethod(driver, "//*[@class='b_antiSideBleed']", "Team Name", logger);
        System.out.println("Banner name is: " + Static_Methods_Logger.getTextMethod(driver, "//*[@class='b_antiSideBleed']", "Team Name", logger));


    }//end of test 1

    @Test(priority = 2)
    public void TC02_SearchWeatherForNYC() throws InterruptedException {
        driver.navigate().to("https://search.brave.com/");
        Thread.sleep(2000);

        //click on the search field
        Static_Methods_Logger.clickMethod(driver, "//*[@id='searchbox']", "Search Field", logger);

        //search NBA
        Static_Methods_Logger.sendKeysMethod(driver, "//*[@id='searchbox']", "MLS", "Search Field", logger);

        //click on search button
        Static_Methods_Logger.clickMethod(driver, "//*[@id='submit-button']", "Search Button", logger);
        Thread.sleep(3000);

        //capture title of the page
        String pageTitle = driver.getTitle();
        System.out.println("Page title is: " + pageTitle);

    }//end of test 2

}//end of class
