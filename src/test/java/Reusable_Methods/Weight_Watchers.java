package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Weight_Watchers {
    //set up chrome options with webdriver
    public static WebDriver setUpChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        //options.addArguments("headless");
        return new ChromeDriver(options);
    }//end of setUpChromeDriver method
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
    //select by visible text
    public static void selectByVisibleText(WebDriver driver, String dropdownXpath, String visibleText, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement dropdown = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(dropdownXpath)));
            new Select(dropdown).selectByVisibleText(visibleText);
            System.out.println("Selected '" + visibleText + "' from " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to select '" + visibleText + "' from " + elementName + " " + e);
        }
    }//end of selectByVisibleText method

    //switch tabs by index
    public static void switchToTabByIndex(WebDriver driver, int tabIndex) {
        try {
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(tabIndex));
            System.out.println("Switched to tab: " + tabIndex);
        } catch (Exception e) {
            System.out.println("Unable to switch to tab index " + tabIndex + " (" + tabIndex + ") " + e);
        }
    }
}//end of class
