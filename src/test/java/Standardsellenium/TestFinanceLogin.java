package Standardsellenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestFinanceLogin {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void openWebsite() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("http://uat.kiu.lk:7006");
    }

    @Test
    public void LoginFinance() throws InterruptedException {
        System.out.println("Check username");
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        username.sendKeys("admin@kiu.ac.lk");

        System.out.println("Check password");
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("Kiu@1234");

        System.out.println("Checking functionality of the signIn button");
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Sign In']")));
        loginButton.click();

        Thread.sleep(30000);

        System.out.println("Scroll down to Chart of Accounts");
        WebElement chartOfAccountsLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary mui-fyswvn'][normalize-space()='Chart of Accounts'])[2]//ancestor::a")));
        chartOfAccountsLink.click();
    }

//    @AfterMethod
//    public void closeWebsite() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}