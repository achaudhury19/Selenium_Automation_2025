package Day4_101425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ReletiveXpath {

    public static void main(String[] args) throws InterruptedException {

    //initiate and define the web driver
        WebDriver driver = new ChromeDriver();

    //navigate to bing.com
        driver.navigate().to("https://www.bing.com");
        driver.manage().window().maximize(); //optional
        Thread.sleep(3000);
    //enter key word 'sports' on the search filed
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sports");
        //click on search icon
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();


        Thread.sleep(4000);
        driver.quit();

    }//end of main
}// end of class
