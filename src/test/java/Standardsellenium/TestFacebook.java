package Standardsellenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestFacebook {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void openWebSite(){
        driver = new FirefoxDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void facebookLogin(){
        System.out.println("Checking the email");
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        email.sendKeys("palihawadanamaneesha@gmail.com");

        System.out.println("Checking Password");
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pass")));
        password.sendKeys("Malani1966#");

        System.out.println("Checking functionality of logging button");
        WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text() = 'Log in']")));
        loginButton.click();



    }

    @AfterMethod
    public void closeWebSite(){
        driver.quit();
    }

}
