package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionItem_1_A2 {
    public static void main(String[] args) throws InterruptedException {

        //initiate and define the web driver
        WebDriver driver = new ChromeDriver();
        //navigate to website ("http://website.com")
        driver.navigate().to("https://search.brave.com");
        driver.manage().window().maximize(); //optional
        Thread.sleep(3000);
        //enter key word 'soccer' on the search filed
        driver.findElement(By.xpath("//*[@id='searchbox']")).sendKeys("soccer");
        //click on search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='submit-button']")).click();

//capture the search results and print it
      String results = driver.findElement(By.xpath("//*[@id='info-banners']")).getText();

Thread.sleep(2000);
driver.quit();
    } //end of main
} //end of class

