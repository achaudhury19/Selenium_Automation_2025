package Day7_102725;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_Mlcalc {
    static void main() throws InterruptedException {
        //setup chromeoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);

        //navigate to mlcalc home page
        driver.navigate().to("https://www.mlcalc.com");
        //wait a few seconds to normalize automation speed
        Thread.sleep(3000);

        //clear and enter new Purchase price
        WebElement pPrice = driver.findElement(org.openqa.selenium.By.xpath("//*[@id='ma']"));
        //cler the field
        pPrice.clear();
        //enter new value
        pPrice.sendKeys("450000");
    }//end of main
} //end of class
