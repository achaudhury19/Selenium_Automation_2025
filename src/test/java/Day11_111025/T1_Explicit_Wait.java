package Day11_111025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class T1_Explicit_Wait {
    public static void main(String[] args) {

        //set up webdriver
        WebDriver driver = new ChromeDriver();
        driver. manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");

        //search up your explicit wait here to set you time limit
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //search for key worrd on bing search field
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='q']"))).sendKeys("bmw");
        //click on search icon
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='search_icon']"))).click();

        //capture search numbers and print it
        String searchResults = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class,'sb_count']"))).getText();
        System.out.println("Search results are: " + searchResults);

    }//end of main
}//end of class
