package org.example;

import AbstractClassForReusableCode.AbstractClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage extends AbstractClass {
    // Locators
    public final By LoginIcon = By.xpath("//a[normalize-space()='Log in']");
    public final By RegisterButton = By.xpath("//button[normalize-space()='Register']");
    public final By GenderField = By.xpath("//input[@id='gender-male']");
    public final By FirstNameField = By.xpath("//input[@id='FirstName']");
    public final By LastNameField = By.xpath("//input[@id='LastName']");
    public final By EmailField = By.xpath("//input[@id='Email']");
    public final By CompanyNameField = By.xpath("//input[@id='Company']");
    public final By PasswordField = By.xpath("//input[@id='Password']");
    public final By ConfirmPasswordField = By.xpath("//input[@id='ConfirmPassword']");
    public final By RegisterButtonSubmit = By.xpath("//button[@id='register-button']");
    public final By RegistrationSuccessMessage = By.xpath("//div[@class='result'] and contains(text(), 'Your registration completed')");
    public final By FitstNameErrorMessage = By.xpath("//span[@data-valmsg-for='FirstName']");
    public final By LastNameErrorMessage = By.xpath("//span[@id='LastName-error']");
    public final By EmailErrorMessage = By.xpath("//span[@id='Email-error']");
    public final By ConfirmPassErrorMessage = By.xpath("//span[@id='ConfirmPassword-error']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

   // Method to navigate to the Register page
    public void goTo(String url) {
    driver.get(url);
    waitingForElementToBeVisible(LoginIcon); // Wait for page load
    }
    // Method to click on the Login icon
    public void clickLoginIcon() {
        WebElement loginIcon = driver.findElement(LoginIcon);
        loginIcon.click();
    }
    // Method to click on the Register button
    public void clickRegisterButton() {
        WebElement registerButton = driver.findElement(RegisterButton);
        registerButton.click();
    }
    // Method to fill in the registration form
    public void fillRegistrationForm(String firstName, String lastName, String email, String companyName, String password) {
        WebElement genderField = driver.findElement(GenderField);
        genderField.click(); //
        WebElement firstNameField = driver.findElement(FirstNameField);
        firstNameField.sendKeys(firstName);
        WebElement lastNameField = driver.findElement(LastNameField);
        lastNameField.sendKeys(lastName);
        WebElement emailField = driver.findElement(EmailField);
        emailField.sendKeys(email);
        WebElement companyNameField = driver.findElement(CompanyNameField);
        companyNameField.sendKeys(companyName);
        WebElement passwordField = driver.findElement(PasswordField);
        passwordField.sendKeys(password);
        WebElement confirmPasswordField = driver.findElement(ConfirmPasswordField);
        confirmPasswordField.sendKeys(password);
    }
    // Method to submit the registration form
    public void submitRegistrationForm() {
        WebElement registerButtonSubmit = driver.findElement(RegisterButtonSubmit);
        registerButtonSubmit.click();
    }
    // Method to get the registration success message
    public String getRegistrationSuccessMessage() {
        WebElement successMessage = driver.findElement(RegistrationSuccessMessage);
        return successMessage.getText();
    }
    // Method to get the error message for First Name
    public String getFirstNameErrorMessage() {
        WebElement firstNameErrorMessage = driver.findElement(FitstNameErrorMessage);
        return firstNameErrorMessage.getText();
    }
    // Method to get the error message for Last Name
    public String getLastNameErrorMessage() {
        WebElement lastNameErrorMessage = driver.findElement(LastNameErrorMessage);
        return lastNameErrorMessage.getText();
    }
    // Method to get the error message for Email
    public String getEmailErrorMessage() {
        WebElement emailErrorMessage = driver.findElement(EmailErrorMessage);
        return emailErrorMessage.getText();
    }
    // Method to get the error message for Confirm Password
    public String getConfirmPasswordErrorMessage() {
        WebElement confirmPassErrorMessage = driver.findElement(ConfirmPassErrorMessage);
        return confirmPassErrorMessage.getText();
    }
    // Method to check if the Register button is displayed
    public boolean isRegisterButtonDisplayed() {
        try {
            WebElement registerButton = driver.findElement(RegisterButtonSubmit);
            return registerButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }}


