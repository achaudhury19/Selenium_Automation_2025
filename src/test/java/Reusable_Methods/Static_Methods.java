package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Static_Methods {
//method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();

        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
        }//end of click method

    //method to click on any element by index
        public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
        }
    }  //end of click by index method

    // method to send keys to any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName) {
        //define your explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch (Exception e) {
            System.out.println("Unable to send keys to element " + elementName + " " + e);
        }
    } //end of send keys method

// method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method

    //reusable method to set up chrome options
    public static WebDriver setUpChromeDriver() {
        //Create ChromeOptions instance
        ChromeOptions options = new ChromeOptions();
        //Add common Chrome arguments
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        //options.addArguments("headless");

        //Create WebDriver with options
        WebDriver driver = new ChromeDriver(options);
        // Return driver so it can be used in your test
        return driver;
    }

} //end of setup chrome driver method



//end of class
