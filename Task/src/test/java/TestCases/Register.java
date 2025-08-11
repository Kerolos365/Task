package TestCases;

import TestCompnents.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
public class Register extends BaseTest {

    @Test(priority = 1, description = "Successful Register with valid credentials")
    public void successfulRegister() throws IOException, InterruptedException {
        // 1. Navigate to Register page
        registerPage.goTo("https://demo.nopcommerce.com/register?returnUrl=%2F");
        // 2. Fill in registration form with random data
        String randomEmail = "test" + System.currentTimeMillis() + "@example.com";
        registerPage.fillRegistrationForm("Test", "User", randomEmail, "TestPassword123", "TestPassword123");
        // 3. Submit the form
        registerPage.submitRegistrationForm();
        // 4. Wait for the success message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result")));
        // 5. Verify the success message
        WebElement successMessage = driver.findElement(By.className("result"));
        Assert.assertTrue(successMessage.isDisplayed(), "Registration success message is not displayed");
        Assert.assertEquals(successMessage.getText(), "Your registration completed");

    }
    @Test(priority = 2, description = "register login with invalid credentials")
    public void invalidRegister() throws IOException {
        // 1. Navigate to Register page
        registerPage.goTo("https://demo.nopcommerce.com/register?returnUrl=%2F");
        // 2. Fill in registration form with invalid data
        registerPage.fillRegistrationForm("", "", "invalid-email", "short", "short");
        // 3. Submit the form
        registerPage.submitRegistrationForm();
        // 4. Verify error messages
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("message-error")));
        WebElement errorMessage = driver.findElement(By.className("message-error"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Error message is not displayed");
        Assert.assertTrue(errorMessage.getText().contains("The specified email already exists"), "Unexpected error message");
    }
    @Test(priority = 3, description = "press Register with empty credentials")
    public void emptyRegister() throws IOException {
        // 1. Navigate to Register page
        registerPage.goTo("https://demo.nopcommerce.com/register?returnUrl=%2F");
        // 2. Fill in registration form with empty fields
        registerPage.fillRegistrationForm("", "", "", "", "");
        // 3. Submit the form
        registerPage.submitRegistrationForm();
        // 4. Verify error messages
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("message-error")));
        WebElement errorMessage = driver.findElement(By.className("message-error"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Error message is not displayed");
        Assert.assertTrue(errorMessage.getText().contains("Please enter a valid email address"), "Unexpected error message");
    }

}
