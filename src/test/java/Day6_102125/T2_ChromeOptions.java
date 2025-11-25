package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
    //Chrome Options is a command in Selenium that utilizes some preconditions for your Chrome browser/driver.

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

        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        System.out.println("Navigation to bing home page");
        //quit the driver to terminate the session immediately
        driver.quit();
    }//end of main
}//end of class
