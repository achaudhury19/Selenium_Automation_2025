package Day8_102825;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T3_SwitchtoTabs {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.fideliscare.org");
        Thread.sleep(1000);

        //click on sop for a plan
        driver.findElements(By.xpath("//*[text()='Shop For a Plan']")).get(0).click();
        //click on second shop for a plan
        Thread.sleep(1000);
        driver.findElements(By.xpath("//*[text()='Shop for a Plan']")).get(0).click();
        //you must scroll to the element in order to click on the search which will open new tab
        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        //scroll by text before search link
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'Search for a medical professional')]"));
        jse.executeScript("arguments[0].scrollIntoView(true);", element);

        //click on the search link
        driver.findElements(By.xpath("//*[contains(text(),'Search')]")).get(5).click();


        //store your tabs into an Array list
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        //switch to the new tab 2
        driver.switchTo().window(tabs.get(1));

        //enter a zipcode on the search field for tab 2
driver.findElement(By.xpath("//*[@id='searchLocation']")).sendKeys("10956");
        Thread.sleep(6000);
        driver.quit();
    }//end of main
}//end of class




