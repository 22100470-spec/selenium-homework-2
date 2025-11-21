package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends tests.BaseTest {

    @Test
    public void testPracticeForm() {
        driver.get("https://demoqa.com/automation-practice-form");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.querySelectorAll('ins.adsbygoogle').forEach(e => e.remove());");
        js.executeScript("document.querySelector('footer').remove();");

        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("Giorgi");

        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("Tcheishvili");

        WebElement email = driver.findElement(By.id("userEmail"));
        email.sendKeys("giorgi.tcheishvili@example.com");

        WebElement genderMale = driver.findElement(By.xpath("//label[@for='gender-radio-1']"));
        js.executeScript("arguments[0].click();", genderMale);

        WebElement mobile = driver.findElement(By.id("userNumber"));
        mobile.sendKeys("0123456789");

        WebElement dateOfBirth = driver.findElement(By.id("dateOfBirthInput"));
        dateOfBirth.click();

        WebElement monthDropdown = driver.findElement(By.className("react-datepicker__month-select"));
        monthDropdown.click();
        WebElement monthOption = driver.findElement(By.xpath("//option[@value='5']")); // June
        monthOption.click();

        WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));
        yearDropdown.click();
        WebElement yearOption = driver.findElement(By.xpath("//option[text()='1990']"));
        yearOption.click();

        WebElement day = driver.findElement(By.xpath("//div[contains(@class, 'react-datepicker__day--015')]"));
        day.click();

        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Maths");
        subjects.sendKeys(Keys.ENTER);
        subjects.sendKeys("Physics");
        subjects.sendKeys(Keys.ENTER);

        WebElement hobbySports = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-1']"));
        js.executeScript("arguments[0].click();", hobbySports);

        WebElement hobbyReading = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-2']"));
        js.executeScript("arguments[0].click();", hobbyReading);

        WebElement currentAddress = driver.findElement(By.id("currentAddress"));
        currentAddress.sendKeys("123 Main Street, Tbilisi, Georgia");

        WebElement stateDropdown = driver.findElement(By.id("state"));
        js.executeScript("arguments[0].scrollIntoView(true);", stateDropdown);
        stateDropdown.click();
        WebElement stateOption = driver.findElement(By.xpath("//div[text()='NCR']"));
        stateOption.click();

        WebElement cityDropdown = driver.findElement(By.id("city"));
        cityDropdown.click();
        WebElement cityOption = driver.findElement(By.xpath("//div[text()='Delhi']"));
        cityOption.click();

        WebElement submitButton = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submitButton);

        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("modal-content")
        ));

        Assert.assertTrue(modal.isDisplayed(), "Modal should be displayed");

        String modalText = modal.getText();

        Assert.assertTrue(modalText.contains("Giorgi Tcheishvili"), "Name should be displayed");
        Assert.assertTrue(modalText.contains("giorgi.tcheishvili@example.com"), "Email should be displayed");
        Assert.assertTrue(modalText.contains("Male"), "Gender should be displayed");
        Assert.assertTrue(modalText.contains("1234567890"), "Mobile should be displayed");
        Assert.assertTrue(modalText.contains("27 July 2004"), "Date of birth should be displayed");
        Assert.assertTrue(modalText.contains("Testing, C++"), "Subjects should be displayed");
        Assert.assertTrue(modalText.contains("Sports, Reading"), "Hobbies should be displayed");
        Assert.assertTrue(modalText.contains("Didi Dighomi, Tbilisi, Georgia"),
                "Address should be displayed");
        Assert.assertTrue(modalText.contains("Europe"), "State and City should be displayed");

        WebElement closeButton = driver.findElement(By.id("closeLargeModal"));
        closeButton.click();
    }
}