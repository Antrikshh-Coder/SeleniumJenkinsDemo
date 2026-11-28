import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        // Step 1: Configure Chrome options for headless execution
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");

        // Step 2: Initialize ChromeDriver using Selenium Manager
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testSuccessfulLogin() {
        // Step 3: Open SauceDemo website
        driver.get("https://www.saucedemo.com/");

        // Step 4 & 5: Locate username field and enter username
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        usernameField.clear();
        usernameField.sendKeys("standard_user");

        // Step 6 & 7: Locate password field and enter password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");

        // Step 8 & 9: Locate login button and click
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // Step 10: Locate products title on inventory page
        WebElement productsTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        String actualTitle = productsTitle.getText();

        // Step 11: Validate the expected result using JUnit assertion
        assertEquals("Products", actualTitle, "Page title should display 'Products' upon successful login");

        // Step 12: Print success confirmation
        System.out.println("Login Test Passed!");
    }

    @AfterEach
    public void tearDown() {
        // Step 13: Clean up and close the browser session safely
        if (driver != null) {
            driver.quit();
        }
    }
}
