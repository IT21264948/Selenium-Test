package Standardsellenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class RequiredMessageCheck {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void openWebsite() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.get("http://uat.kiu.lk:7006");
    }

    @Test
    public void testRequiredmessagecheck() {
        System.out.println("Test");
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

        System.out.println("Navigate to Chart of Accounts ");
        WebElement ChartOfAccountsLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary mui-fyswvn'][normalize-space()='Chart of Accounts'])[2]")));
        ChartOfAccountsLink.click();

        System.out.println("Check fuctionality of Add New Account Button ");
        WebElement addNewAccount = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='MuiButtonBase-root MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary mui-ru3sm7'])[1]")));
        addNewAccount.click();

//        System.out.println("Add Account name ");
//        WebElement AccountName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account-name")));
//        AccountName.sendKeys("Non Current Asset");

        //Drop down selection of Account type
        System.out.println("Select Account Type");
        WebElement accountType = driver.findElement(By.id("account-type"));
        accountType.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='option']")));
        List<WebElement> options = driver.findElements(By.cssSelector("[role='option']"));
        options.get(0).click();

        //Selection of Currency from the drop down
        System.out.println("Select Currency");
        WebElement Currency = driver.findElement(By.id("account-currency"));
        Currency.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='option']")));
        Currency.sendKeys("Sri");

        List<WebElement> currencyOptions = driver.findElements(By.cssSelector("[role='option']"));
        currencyOptions.get(0).click();

        //Select Legal Entity from the drop down
        System.out.println("Select Legal Entity");
        WebElement LegalEntity = driver.findElement(By.id("account-legal-entity"));
        LegalEntity.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='option']")));
        LegalEntity.sendKeys("KIU");

        List<WebElement> LegalEntityOptions = driver.findElements(By.cssSelector("[role='option']"));
        LegalEntityOptions.get(0).click();

        //Add Description
        System.out.println("Add Description ");
        WebElement Description = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account-description")));
        Description.sendKeys("Test");


        //Select Budgetable check box
        System.out.println("Select Budgetable check box ");
        WebElement budgetableCheckbox = driver.findElement(By.xpath("(//input[@id='budgetable'])[1]"));
        if (!budgetableCheckbox.isSelected()) {
            budgetableCheckbox.click();
        }


        // Check the Has Child BOX
//        System.out.println("Select Has Child check box ");
//        WebElement hasChildCheckbox = driver.findElement(By.xpath("(//input[@id='has-child'])[1]"));
//        if (!hasChildCheckbox.isSelected()) {
//            hasChildCheckbox.click();
//        }

        //Check Functionality of Add buttton
        System.out.println("Checking functionality of the Add button");
        WebElement AddButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[normalize-space()='Add'])[1]")));
        AddButton.click();

        System.out.println("Checking required message for Account Name field");

        // Click the Add button without entering Account Name
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[normalize-space()='Add'])[1]")));
        addButton.click();

        // Wait until the validation message is visible
        WebElement requiredMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Account Name is required')]")));

        // Verify the message text
        String actualMessage = requiredMessage.getText();
        String expectedMessage = "Account Name is required";

        if (actualMessage.equals(expectedMessage)) {
            System.out.println("✅ Validation message displayed correctly: " + actualMessage);
        } else {
            System.out.println("❌ Validation message mismatch. Expected: " + expectedMessage + " but found: " + actualMessage);
        }


        // Wait for the SweetAlert dialog to appear and click the "Yes" button
//        System.out.println("Check functionality of Yes button in SweetAlert");
//        WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'swal2-confirm') and text()='Yes']")));
//        yesButton.click();

        // Wait for the SweetAlert dialog to appear and click the "No" button
//        System.out.println("Check functionality of No button in SweetAlert");
//        WebElement NoButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'swal2-cancel') and text()='No']")));
//        NoButton.click();


        // Validate required fields before submitting
//        if (AccountName.getAttribute("value").isEmpty()) {
//            throw new IllegalArgumentException("Account Name is required.");
//        }
//        if (Currency.getAttribute("value").isEmpty()) {
//            throw new IllegalArgumentException("Currency is required.");
//        }
//        if (LegalEntity.getAttribute("value").isEmpty()) {
//            throw new IllegalArgumentException("Legal Entity is required.");
//        }
//
//        // Proceed to click Add button if all validations pass
//        AddButton.click();








    }


}

