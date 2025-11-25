package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T3_Xpath_Test {
    public static void main(String[] args) throws InterruptedException {
//initial Chrome Options object
        ChromeOptions options = new ChromeOptions();
        //add maximize argument to Chrome options
        options.addArguments("start-maximized");

        //add incognito argument to Chrome options
        options.addArguments("incognito");

        //add headless argument to Chrome options;
        //options.addArguments("headless");

        //define webdriver to use Chrome options
        WebDriver driver = new ChromeDriver(options);

        //navigate to UHC home page
        driver.navigate().to("https://www.uhc.com");
        System.out.println("Navigation to uhc home page");

    Thread.sleep(2000);

    //click shop insurance link
    driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Shop insurance']")).click();

    //click on health insurance plans`
        //Thread.sleep(1000);
        driver.findElements(org.openqa.selenium.By.xpath("//*[id()='forcedTab-1']")).get(0).click();

    Thread.sleep(3000);
        driver.quit();
    }//end of main
}//end of class
