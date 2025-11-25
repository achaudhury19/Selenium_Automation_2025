package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTitle {
    public static void main(String[] args) {
        //initial the web driver
        WebDriver driver = new ChromeDriver();
        //navigate to google home page
        driver.navigate().to("https://www.google.com");
        //maximize the driver
        driver.manage().window().maximize();

        //capture the  actual title of the page
        String actualTitle = driver.getTitle();
        System.out.println("The actual title is: " + actualTitle);

        //verify the actual title matches expected Google
        if (actualTitle.equals("G00gle")) {
            System.out.println("Title matches. Test Passed");
        } else {
            System.out.println("Title doesn't match. Actual title is: " + actualTitle);
            //close the driver
            driver.quit();

        }//end of loop
    }//end of main
}//end of class
