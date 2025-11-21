package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends tests.BaseTest {

    @Test
    public void testAlertWithTextbox() {
        //Opens the page
        driver.get("https://demo.automationtesting.in/Alerts.html");

        //Clicks on the alert button
        WebElement alertWithTextboxTab = driver.findElement(
                By.xpath("//a[@href='#Textbox']")
        );
        alertWithTextboxTab.click();

        //Waits for button until it clickable
        WebElement promptButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@onclick='promptbox()']"))
        );

        //Clicks the button that is for alert
        promptButton.click();

        //Switches to alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        //Sends my information
        String nameToSend = "Giorgi Tcheishvili";
        alert.sendKeys(nameToSend);

        //It accepts alert
        alert.accept();

        //Waits for result text to appear and verifies
        WebElement resultText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("demo1"))
        );

        String actualText = resultText.getText();

        Assert.assertTrue(actualText.contains(nameToSend),
                "Result should contain the name: " + nameToSend);

        System.out.println("Alert result: " + actualText);
    }
}