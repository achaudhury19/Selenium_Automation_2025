package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotations_AI7 {
    //initialize all the global variables needed for annotation methods
    public static WebDriver driver;
    public ExtentReports reports;
    public static ExtentTest logger;

    @BeforeSuite
    public void SetUpSuite(){
        //initialize webdriver here
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //initialize the extent reports here
        reports = new ExtentReports("src/main/java/HTML_Report/Automation_Report_AI7.html",true);
    }
    @AfterSuite
    public void postActions(){
        //quit the driver
        driver.quit();
        //end the logger for all tests within a test class
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }

    @BeforeMethod
    public void captureTestName(Method methodName){
        //this method will capture the test name before every test annotation method
        logger = reports.startTest(methodName.getName());
    }

}//end of class
