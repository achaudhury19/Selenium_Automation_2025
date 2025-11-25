package Day5_102025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDriven {

    public static void main(String[] args) throws InterruptedException {

    //initialize the array list of sports
        ArrayList <String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Tennis");
        sports.add("Football");

        //define the webdriver. Note: Don't put it inside the loop
        WebDriver driver= new ChromeDriver();

    //create a loop to iterate through the entire sports array list
        for (int i = 0; i < sports.size(); i++) {
    //navigate to bing.com
            driver.navigate().to("https://www.bing.com");
            driver.manage().window().maximize();//optional

    //enter keyword from the array list into the search field
    driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));

    //submit the search field
driver.findElement(By.xpath("//*[@id='@name='q']")).submit();
//wait 2 seconds
            Thread.sleep(2000);
            //capture and store the search results
   String results = driver.findElement(By.xpath("//*[@id='search_icon']")).getText();

    //print the search results
                System.out.println("The search results for " + sports.get(i) + " is " + results);
       driver.quit();

        }//end of loop

    }//end of main
}//end of class
