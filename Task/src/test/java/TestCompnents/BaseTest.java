package TestCompnents;

import net.datafaker.Faker;
import org.example.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testcontainers.shaded.org.apache.commons.io.FileUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.time.Duration;

public class BaseTest {
    public WebDriver driver;
    public RegisterPage registerPage;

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


    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\Genesis QA\\IdeaProjects\\TestNG\\src\\main\\java\\Resources\\globalData.properties");
        prop.load(fis);
        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            throw new RuntimeException("Unsupported browser: " + browser);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }

    public String TakesScreenShot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File source = screenshot.getScreenshotAs(OutputType.FILE);

        // Ensure the screenshots folder exists
        String folderPath = System.getProperty("user.dir") + "/reports/screenshots/";
        File screenshotsDir = new File(folderPath);
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdirs();
        }

        // Save screenshot with timestamp
        String fileName = testCaseName + "_" + System.currentTimeMillis() + ".png";
        String absolutePath = folderPath + fileName;
        File finalDestination = new File(absolutePath);
        FileUtils.copyFile(source, finalDestination);

        // Return relative path for Extent Report
        return "screenshots/" + fileName;
    }

    @BeforeMethod
    public RegisterPage openBrowser() throws IOException {
        driver = initializeDriver();
        registerPage = new RegisterPage(driver);
        registerPage.goTo("“https://demo.nopcommerce.com/”");
        return registerPage;
    }

    @AfterMethod
    public void quitBrowser() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}
