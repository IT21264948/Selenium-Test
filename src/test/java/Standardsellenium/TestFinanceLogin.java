package Standardsellenium;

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

public class TestFinanceLogin {

     private WebDriver driver;
     private WebDriverWait wait;


     @BeforeMethod
     public void  openwebsite(){
          driver = new FirefoxDriver();
          wait = new WebDriverWait(driver, Duration.ofSeconds(3));
          driver.manage().window().maximize();
          driver.get("http://uat.kiu.lk:7006");

     }

     @Test
     public void LoginFinance() throws InterruptedException {

          System.out.println("Check username ");
          WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
          username.sendKeys("admin@kiu.ac.lk");

          System.out.println("Check password");
          WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
          password.sendKeys("Kiu@1234");

          System.out.println("Checking functionality of the signIn button ");
          WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//Button[text() ='Sign In']")));
          loginButton.click();

          Thread.sleep(5000);

          System.out.println("Scroll down account payable ");
          WebElement AccountPayable = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//nav[@aria-label='Desktop']//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary mui-fyswvn'][normalize-space()='Accounts Payable']")));
          AccountPayable.click();

          System.out.println("Verify expand taxes ");
          WebElement Taxes = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Taxes']")));
          Taxes.click();



          System.out.println("Verify navigation to tax type page ");
          WebElement taxTypesLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Tax Types']")));
          taxTypesLink.click();






     }

//     @AfterMethod
//     public void closeWebsite(){
//          driver.quit();
//     }

}


