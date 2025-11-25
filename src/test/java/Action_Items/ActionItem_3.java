package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class ActionItem_3 {
    public static void main(String[] args) throws InterruptedException {
        //define webdriver to use Chrome options
        ChromeOptions options = new ChromeOptions();
        //add maximize argument to Chrome options
        options.addArguments("start-maximized");
        //add incognito argument to Chrome options
        options.addArguments("incognito");
        //add headless argument to Chromeoptions
        //options.addArguments("headless");
        Thread.sleep(2000);
        //initial Chrome Options object
        WebDriver driver = new ChromeDriver(options);
        //create an array list of doctors
        ArrayList<String> doctorsArrayList = new ArrayList<>();
        doctorsArrayList.add("Pediatrician");
        doctorsArrayList.add("Cardiologist");
        doctorsArrayList.add("Dermatologist");
        // navigate to webmd home page
        driver.navigate().to("https://www.webmd.com");
        //get the actual title
        String actualTitle = driver.getTitle();
        //print the actual title
        System.out.println("The actual title is: " + actualTitle);
        //using if condition print only when actually title is a match
        if (actualTitle.equals("WebMD - Butter information. Better health.")) {
        System.out.println("Title matches. Test Passed");
        } else {
            System.out.println("Title doesn't match. Actual title is: " + actualTitle);
        }
        //iterate through the entire list of doctors
        for (int i = 0; i < doctorsArrayList.size(); i++) {
            // navigate to webmd home page
            driver.navigate().to("https://www.webmd.com");
            //click on find a doctor
            driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();
            //enter doctor specialty on search field
            driver.findElement(By.xpath("//*[@name='searchterm']")).sendKeys(doctorsArrayList.get(i) + " near me");
           //click on search button
            driver.findElement(By.xpath("//*[@class='webmd-input-group__append']")).click();
            //wait 8 seconds
            Thread.sleep(8000);
            //capture the search results
            String results = driver.findElement(By.xpath("//*[@class='count-txt']")).getText();
            //split the results to capture only the number
            String[] arrayMessage = results.split(" ");
            //print the search number for each doctor specialty
            System.out.println("My search number for " + doctorsArrayList.get(i) + " is " + arrayMessage[0]);
    }//end of loop
        driver.quit();
    }//end of main
}//end of class
