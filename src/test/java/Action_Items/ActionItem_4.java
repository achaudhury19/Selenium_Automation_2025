package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class ActionItem_4 {
    public static void main(String[] args) throws InterruptedException {
        //define webdriver to use Chrome options
        ChromeOptions options = new ChromeOptions();
        //add maximize and incognito argument to Chrome options
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);
        //create an array list of zip codes
        ArrayList<String> zipCodes = new ArrayList<>();
        zipCodes.add("10956");
        zipCodes.add("10003");
        zipCodes.add("83002");

        //iterate through the zip code list
        for (int i = 0; i < zipCodes.size(); i++) {
            //navigate to weight watchers home page
            driver.navigate().to("https://www.weightwatchers.com/us/");
            Thread.sleep(2000);
            //click on Find a Workshop link
            driver.findElements(By.xpath("//*[text()='Find a Workshop']")).get(0).click();
            Thread.sleep(4000);
            //clear search field
            driver.findElement(By.xpath("//*[@id='location-search']")).clear();
            //enter zip code on search field
            driver.findElement(By.xpath("//*[@id='location-search']")).sendKeys(zipCodes.get(i));
            //click on search button
            driver.findElement(By.xpath("//*[@id='location-search-cta']")).click();
            Thread.sleep(3000);
            //click on "In-Person" link
            driver.findElement(By.xpath("//*[text()='In-Person']")).click();
            Thread.sleep(2000);
            //enter zip codes
            WebElement searchField = driver.findElement(By.xpath("//*[@id='location-search']"));
            //clear the search field
            searchField.clear();
            //enter zip codes
            searchField.sendKeys(zipCodes.get(i));
            //click on search button
            driver.findElement(By.xpath("//*[@id='location-search-cta']")).click();
            Thread.sleep(3000);
            //call scroll method
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            //scroll towards the bottom of the page with 400 pixels
            jse.executeScript("scroll(0,400)");
            Thread.sleep(3000);
            //click on first search result
            driver.findElement(By.xpath("//*[@class='linkUnderline-XyxpJ']")).click();
            Thread.sleep(3000);
            //capture address of first result
            String address = driver.findElements(By.xpath("//*[@class='address-FnT8k']")).get(0).getText();
            //print the address for each zip codes
            System.out.println("The address for zip code " + zipCodes.get(i) + " is: " + address);
            Thread.sleep(2000);
            //scroll to in person workshop
            WebElement inPerson = driver.findElement(By.xpath("//*[@class='scheduleContainerMobile-ps6Rm']"));
            jse.executeScript("arguments[0].scrollIntoView(true);", inPerson );
            Thread.sleep(3000);
            String scheduleText = inPerson.getText().replace("\n", " | ");
            System.out.println("Schedule for " + zipCodes.get(i) + " is: " + scheduleText);
            //System.out.println("Schedule for " + zipCodes.get(i) + "is " + inPerson.getText());
        }//end of loop
        driver.quit();
    }//end of main
}//end of class
