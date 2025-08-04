package Standardsellenium;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestInstagram {
    private static final Log log = LogFactory.getLog(TestInstagram.class);
    private WebDriver driver;
            private WebDriverWait wait;


            @BeforeMethod
            public void openWebsite(){
                driver = new FirefoxDriver();
                wait = new WebDriverWait(driver, Duration.ofSeconds(3));
                driver.manage().window().maximize();
                driver.get("https://www.instagram.com/?flo=true");
            }

            @Test
            public void instalogin(){
                System.out.println("Checking username");
                WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
                email.sendKeys("palihawadanamaneesha@gmail.com");

                System.out.println("Checking Password field");
                WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
                password.sendKeys("Malani1966#");

                System.out.println("Check functionality of the Log in button");
//                WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()= 'Log in']")));
//                loginButton.click();

                //Try it - new method
                WebElement loginbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[.//div[text()='Log in']]")));
                loginbutton.click();

            }

            @AfterMethod
            public void closeWebsite(){
                driver.quit();
            }

}
