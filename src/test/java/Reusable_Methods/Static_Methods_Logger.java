package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Static_Methods_Logger {
    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            logger.log(LogStatus.PASS,"Succesfully clicked on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to click on element " + elementName + " " + e);
        }
    }//end of click method

//method to submit on any element
    public static void submitMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            logger.log(LogStatus.PASS,"Succesfully submit on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to submit on element " + elementName + " " + e);
        }
    }//end of submit method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest logger) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
            logger.log(LogStatus.PASS,"Succesfully clicked on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to click on element " + elementName + " " + e);
        }
    }  //end of click by index method

    // method to send keys to any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest logger) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);
            logger.log(LogStatus.PASS,"Succesfully sent keys to " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to send keys to element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to send keys to element " + elementName + " " + e);
        }
    } //end of send keys method

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try {
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            logger.log(LogStatus.PASS,"Succesfully captured text on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL,"Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method

}//end of class


