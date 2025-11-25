package Action_Items;

import Reusable_Methods.Static_Methods_Logger;
import Reusable_Methods.Annotations_AI7;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class ActionItem_7_CL_2 extends Annotations_AI7 {

    @Test (priority = 1)
    public void webMdWebsite() throws InterruptedException {
        //navigate to webmd site
        driver.navigate().to("https://www.webmd.com");
        //click on search icon
        Static_Methods_Logger.clickMethod(driver,"//*[@aria-label='Search']","Search Icon",logger);
        Thread.sleep(2000);
        //ask a question on search field
        Static_Methods_Logger.sendKeysMethod(driver,"//*[@placeholder='Ask WebMD']","Am I sick?","Search Field",logger);
        //click on search button
        Static_Methods_Logger.clickMethod(driver,"//*[@type='submit']","Search Button",logger);
        //scroll to the bottom of the page
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("scroll(6000)");
        //click on diagnosis and tests
        Static_Methods_Logger.clickMethod(driver,"//span[text()='Diagnosis & Tests']","First Article",logger);
        //scroll to the bottom of the page
        jse.executeScript("scroll(6000)");
        //capture message
        String message = Static_Methods_Logger.getTextMethod(driver,"//h1[text()='Breast Cancer Screening and Diagnosis']","Article Title",logger);
        System.out.println("Article title: " + message);

    }//end of test 1

@Test (priority =2)

    public void RandonNumberGenerator() throws InterruptedException {
        //navigate to random number generator site
        driver.navigate().to("https://www.calculator.net");
        //scroll to random number generator link
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("scroll(4000)");
        //click on random number generator link
        Static_Methods_Logger.clickMethod(driver,"//a[text()='Random Number Generator']","Random Number Generator Link",logger);
        Thread.sleep(2000);
        //enter min number
        Static_Methods_Logger.sendKeysMethod(driver,"//input[@name='slower']","155","Min Number Field",logger);
        //enter max number
        Static_Methods_Logger.sendKeysMethod(driver,"//input[@name='supper']","278","Max Number Field",logger);
        //click on generate button
        Static_Methods_Logger.clickMethod(driver,"//*[@value='Generate']","Generate Button",logger);
        Thread.sleep(2000);
        //capture generated number
        String randNum = Static_Methods_Logger.getTextMethod(driver,"//*[@class='verybigtext']","Generated Number",logger);
        System.out.println("Generated number: " + randNum);
//end of session
    }//end of test 2
}//end of class
