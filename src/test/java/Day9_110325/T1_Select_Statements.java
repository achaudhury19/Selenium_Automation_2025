package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_Select_Statements {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator home page
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2000);

        //select December from the start month drop down
        WebElement strtMonth = driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));
        Select dropdown = new Select(strtMonth);
        //select visible text
        //dropdown.selectByVisibleText("Dec");
        //select by index
        //dropdown.selectByIndex(11);
        //select by value
        dropdown.selectByValue("12");

        Thread.sleep(2000);
driver.quit();
    }//end of main

}//