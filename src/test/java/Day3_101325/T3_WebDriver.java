package Day3_101325;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T3_WebDriver {

    public static void main(String[] args) throws InterruptedException {

    //Step 1: set up your whole webdriver to use a specific browser
        WebDriver driver = new ChromeDriver();

    //Step 2: Navigate to the url to open your browser

        driver.navigate().to("http://www.zillow.com");

        //step 3: maximize browser/driver
        driver.manage().window().maximize();

        //wait 2 seconds (by milliseconds)
        Thread.sleep(5000);

        //step 4: close the browser/driver
        driver.close();
    }//enf of main
}//end of class
