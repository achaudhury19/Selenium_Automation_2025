package Day13_111725;

import Reusable_Methods.Static_Methods_Logger;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class T2_Logger {
    WebDriver driver;
    ExtentReports reports;  //this will create the report file
    ExtentTest logger   ;    //this will define a test step and generate the logs under the test steps

    @BeforeSuite
    public void setUpSuite() {
      driver = new ChromeDriver();
      driver.manage().window().maximize();
      //define the report path here
        reports = new ExtentReports("src/html_reports/Automation_Report.html", true);
    }//end of setUpSuite
    @AfterSuite
    public void quitSuite() {
   driver.quit();
   //we need to end the logger/status for all the test cases
    reports.endTest(logger);
    //write everything to the report
    reports.flush();
      }//end of quitSuite

      @Test
    public void BingSearchTest(){
        logger = reports.startTest("Bing Search Test"); //this is giving  a name to your test for your report
        //navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //enter cars on search field
          Static_Methods_Logger.sendKeysMethod(driver, "//*[@name='q']", "Cars", "Search Field", logger);
        //click on search icon
          Static_Methods_Logger.clickMethod(driver, "//*[@id='search_icon']", "Search Icon", logger);

    }//end of test 1

    @Test(dependsOnMethods = "BingSearchTest")
    public void searchResultsPageTest() throws InterruptedException {
        logger = reports.startTest("Bing Search Results Page Test"); //this is giving  a name to your test for your report
        //click on search tab
        Thread.sleep(20000);
        Static_Methods_Logger.clickMethod(driver, "//*[@id='codex']", "Search Tab",logger);
        //capture generated ai text
        String results = Static_Methods_Logger.getTextMethod(driver, "//*[@class='text-xl']", "AI Generated Text",logger);
        System.out.println("Search results text: " + results);

    }//end of test 2

}//end of class
