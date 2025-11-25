package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_ScrollintoView {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(3000);
        //call scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by view loan breakdown to see the entire calculator section
        WebElement viewLoan = driver.findElement(By.xpath("//*[@id='toggle_pie']"));
        jse.executeScript("arguments[0].scrollIntoView(true);", viewLoan);

        Thread.sleep(2000);

        //scroll by Mortgage Calculator text to go back to the top of the page
        WebElement mlCalcText = driver.findElements(By.xpath("//*[text()='Mortgage Calculator']")).get(1);
        jse.executeScript("arguments[0].scrollIntoView(true);", mlCalcText );

Thread.sleep(2000);
        driver.quit();

    }//end of main
}//end of class
