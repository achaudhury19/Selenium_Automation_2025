package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class T2_Dropdown_Xpath_Click {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //loop through the list of months using Arraylist by passing the list valuse  in your xpath test
        ArrayList<String>   monthsList = new ArrayList<>();
        monthsList.add("Jan");
        monthsList.add("Feb");
        monthsList.add("Mar");
        monthsList.add("Apr");
        monthsList.add("May");

        for (int i = 0; i < monthsList.size(); i++) {
            //navigate to mortgage calculator home page
            driver.navigate().to("https://www.mortgagecalculator.org");
            Thread.sleep(2000);

            //select month from the start month drop down
            driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
            driver.findElement(By.xpath("//*[text()='" + monthsList.get(i) + "']")).click();


            //navigate to mortgage calculator home page
            //driver.navigate().to("https://www.mortgagecalculator.org");
            //Thread.sleep(2000);

            //select December from the start month drop down
            //driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
            // driver.findElement(By.xpath("//*[text()='Dec']")).click();

        }//end of for loop
        Thread.sleep(2000);
        driver.quit();
    }//end of main
}//
