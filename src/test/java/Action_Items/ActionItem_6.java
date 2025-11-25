package Action_Items;

import Reusable_Methods.Static_Methods;
import Reusable_Methods.Weight_Watchers;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;
public class ActionItem_6 {
    //declare the global variables outside the methods so that it can be reusable with other annotation methods
    WebDriver driver;
    @BeforeSuite
    public void setUpDriver() {
        driver = Weight_Watchers.setUpChromeDriver();
    }//end of setUpDriver
    //method for visible text selection
    @Test(priority = 1)
    public void TC1_WeightWatchers() throws InterruptedException {
        Weight_Watchers.selectByVisibleText(driver,
                "//*[@id='location-search-distance']", "Distance Dropdown", "50 Miles");
    }//end of test 1
    //switching tabs using reusable method
    @Test(priority = 2)
    public void TC2_SwitchTabs() throws InterruptedException {
        //navigate to weight watchers home
        driver.navigate().to("https://www.yahoo.com");
        //click on mail icon
        Weight_Watchers .clickMethod(driver,"//*[@aria-label='Check your mail']","Mail Icon ");
        //switch to new tab
        Weight_Watchers.switchToTabByIndex(driver,0);
        //capture and print the title of new tab
        //String title = driver.getTitle();
        //System.out.println("Title of new tab is: " + title);
        //print success message
        System.out.println("Successfully switched to new tab");
    }
    }//end of test 2



