package Action_Items;

import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class ActionItem_5 {
    public static void main(String[] args) throws InterruptedException {
        //initialize WebDriver
        WebDriver driver = new ChromeDriver();
        //add incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("Incognito", "start-maximized");
        //call scrolling methods
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        //create Array Lists for multiple variables
        ArrayList<Integer> zipCodes = new ArrayList<>();
        zipCodes.add(19107);
        zipCodes.add(75219);
        ArrayList<String> policyStart = new ArrayList<>();
        policyStart.add("12/15/2025");
        policyStart.add("01/07/2026");
        ArrayList<String> firstName = new ArrayList<>();
        firstName.add("Tony");
        firstName.add("Tim");
        ArrayList<String> lastName = new ArrayList<>();
        lastName.add("Parker");
        lastName.add("Duncan");
        ArrayList<String> streetAdd = new ArrayList<>();
        streetAdd.add("1234 Market St");
        streetAdd.add("2500 Victory Ave");
        ArrayList<String> dobs = new ArrayList<>();
        dobs.add("08/11/1985");
        dobs.add("10/30/2000");
        ArrayList<String> coFirstNames = new ArrayList<>();
        coFirstNames.add("Alice");
        coFirstNames.add("Bob");
        ArrayList<String> coLastNames = new ArrayList<>();
        coLastNames.add("Cooper");
        coLastNames.add("Roberts");
        //ArrayList<String> dob2 = new ArrayList<>();
        //dob2.add("09/15/1987");
        //dob2.add("11/22/1995");
        //loop through the ArrayLists to print values

        for (int i = 0; i < zipCodes.size() + policyStart.size() + firstName.size() + lastName.size() + streetAdd.size() + dobs.size() + coFirstNames.size() + coLastNames.size(); i++) {
            //navigate to Geico homepage
            driver.navigate().to("https://www.geico.com/");
            driver.manage().window().maximize();
            Thread.sleep(2500);
            //click Homeowners tab
            try {
                driver.findElement(By.xpath("//*[@data-product='homeowners']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Homeowner tab " + e);
            }//end of catch
            Thread.sleep(2500);
            //call scroll method
            jse = (JavascriptExecutor) driver;
            //scroll towards the bottom of the page with 400 pixels
            jse.executeScript("scroll(0,600)");
            //enter zip code
            try {
                driver.findElement(By.xpath("//*[@id='zip']")).sendKeys(String.valueOf(zipCodes.get(i)));
                //click on Start My Quote button
                driver.findElement(By.xpath("//*[@id='submitBtn']")).click();
            } catch (Exception e) {
                System.out.println("Unable to enter zip code " + e);
            }//end of catch
            Thread.sleep(8000);
            //enter first name
            try {
                driver.findElement(By.xpath("//*[@aria-label='First Name']")).sendKeys(String.valueOf(firstName.get(i)));
            } catch (Exception e) {
                System.out.println("Unable to enter first name " + e);
            }//end of catch
            //enter last name
            try {
                driver.findElement(By.xpath("//*[@aria-label='Last Name']")).sendKeys(String.valueOf(lastName.get(i)));
            } catch (Exception e) {
                System.out.println("Unable to enter last name " + e);
            }//end of catch
            // enter date of birth
            try {
                driver.findElement(By.xpath("//*[@aria-label='Date of Birth']")).sendKeys(String.valueOf(dobs.get(i)));
            } catch (Exception e) {
                System.out.println("Unable to enter date of birth " + e);
            }//end of catch
            Thread.sleep(1000);
            //click on next button
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button " + e);
            }//end of catch
            Thread.sleep(5000);
        //enter street address
            try {
                driver.findElement(By.xpath("//*[@placeholder='Enter a location']")).sendKeys(String.valueOf(streetAdd.get(i)));
            } catch (Exception e) {
                System.out.println("Unable to enter street address " + e);
            }//end of catch
            Thread.sleep(3000);
          //click next button
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button " + e);
            }//end of catch
            Thread.sleep(5000);
            //click on no. process of purchasing a home?
            try {
                driver.findElement(By.xpath("//*[@value='No']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Yes button " + e);
            }//end of catch
            Thread.sleep(3000);
            //click on no. Lived less than 2 year?
            try {
                driver.findElement(By.xpath("//*[@value='no']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on No button " + e);
            }//end of catch
            Thread.sleep(3000);
            //enter date of homeowner policy start
            try {
                driver.findElement(By.xpath("//*[@aria-label='Homeowners Policy Start Date']")).sendKeys(String.valueOf(policyStart.get(i)));
            } catch (Exception e) {
                System.out.println("Unable to enter policy start date " + e);
            }//end of catch
            Thread.sleep(2000);
            //click on next button
            try {
                driver.findElement(By.xpath("//*[@type='submit']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button " + e);
            }//end of catch
            Thread.sleep(5000);
            //click on yes form dropdown options policy insurance fo home?
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='dwelling-insurance-coverage']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("Yes");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            Thread.sleep(3000);
            //click on no. additional drivers to policy?
            try {
                driver.findElement(By.xpath("//*[@value='No']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Yes button " + e);
            }//end of catch
            Thread.sleep(3000);
            //enter year home was built
            try {
                driver.findElement(By.xpath("//*[@aria-label='Year Home Was Built']")).sendKeys("2015");
            } catch (Exception e) {
                System.out.println("Unable to enter year home was built " + e);
            }//end of catch
            Thread.sleep(2000);
            //enter purchase date of home
            try {
                driver.findElement(By.xpath("//*[@aria-label='Home Purchase Date']")).sendKeys("08/15/2020");
            } catch (Exception e) {
                System.out.println("Unable to enter home purchase date " + e);
            }//end of catch
            Thread.sleep(2000);
            //click yes. near fire hydrant?
            try {
                driver.findElement(By.xpath("//*[@value='Yes']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Yes button " + e);
            }//end of catch
            Thread.sleep(3000);
            //click brick exterior
            try {
                driver.findElement(By.xpath("//*[@alt='Brick']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Brick exterior " + e);
            }//end of catch
            Thread.sleep(3000);
            //click solid stone form dropdown menus
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='roof-material']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("Solid Stone");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            //select gable roof style
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='roof-style']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("Gable");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            Thread.sleep(3000);
            //click tile roof material
            try {
                driver.findElement(By.xpath("//*[@alt='Tile']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Tile roof material " + e);
            }//end of catch
            Thread.sleep(3000);
            //click on slate from dropdown menu
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='roof-age']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("Slate");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            Thread.sleep(3000);
            //enter year roof was replaced
            try {
                driver.findElement(By.xpath("//*[@aria-label='Year Roof Was Replaced']")).sendKeys("2020");
            } catch (Exception e) {
                System.out.println("Unable to enter year roof was replaced " + e);
            }//end of catch
            Thread.sleep(2000);
            //select crawlspace from dropdown menu
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='foundation-type']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("Crawlspace");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            Thread.sleep(3000);
            //select 2car garage from dropdown menu
            try {
                WebElement dropdown = driver.findElement(By.xpath("//*[@id='garage-size']"));
                Select select = new Select(dropdown);
                select.selectByVisibleText("2-Car Garage");
            } catch (Exception e) {
                System.out.println("Unable to select from dropdown " + e);
            }//end of catch
            Thread.sleep(3000);
            //capture error message
            try {
                String errorMessage = driver.findElement(By.xpath("//*[@class='error-message']")).getText();
                System.out.println("The error message for zip code " + zipCodes.get(i) + " is: " + errorMessage);
            } catch (Exception e) {
                System.out.println("Unable to capture error message " + e);
            }//end of catch
        driver.quit();
        }//end of loop
        //driver.quit();
        }//end of main
    }//end of class

