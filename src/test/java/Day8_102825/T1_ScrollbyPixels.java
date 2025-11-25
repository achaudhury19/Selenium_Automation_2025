package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollbyPixels {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(3000);
        //call scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("scroll(0,400)");
        Thread.sleep(3000);
        //scroll back up to the top of the page with -400 pixels
        jse.executeScript("scroll(0,-400)");
        Thread.sleep(3000);
        driver.quit();

    }//end of main
}//end of class
