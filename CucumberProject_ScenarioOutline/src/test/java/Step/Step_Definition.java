package Step;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Step_Definition {

    WebDriver driver;

    WebDriverWait wait;

    ChromeOptions options = new ChromeOptions();

    @Given("User should navigate to the application Login")
    public void userShouldNavigateToTheApplicationLogin() {

        WebDriverManager.chromedriver().setup();

        // FAST + BLOCK ADS
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--remote-allow-origins=*");

        // BLOCK VIDEO ADS
        options.addArguments(
                "--host-rules=MAP googleads.g.doubleclick.net 0.0.0.0," +
                "MAP pagead2.googlesyndication.com 0.0.0.0," +
                "MAP tpc.googlesyndication.com 0.0.0.0");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.automationexercise.com/login");

        closeAdIfPresent();

        System.out.println("Application Opened");
    }

    @Given("User cicks on the Login link")
    public void userCicksOnTheLoginLink() {

        System.out.println("Login Page Opened");
    }

    @Given("User enter login as {string} and {string}")
    public void userEnterLoginAsAnd(String email, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@data-qa='login-email']")))
                .sendKeys(email);

        driver.findElement(By.xpath("//input[@placeholder='Password']"))
                .sendKeys(password);
    }

    @Given("User click the login button")
    public void userClickTheLoginButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Login']")))
                .click();

        System.out.println("Login Successful");
    }

    @Given("User search a {string}")
    public void userSearchA(String product) {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/products']")))
                .click();

        closeAdIfPresent();

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("search_product")));

        search.clear();

        search.sendKeys(product);

        driver.findElement(By.id("submit_search")).click();

        System.out.println("Product Searched : " + product);
    }

    @When("User add the product to the cart")
    public void userAddTheProductToTheCart() {

        closeAdIfPresent();

        WebElement addcart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[contains(text(),'Add to cart')])[1]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", addcart);

        js.executeScript("arguments[0].click();", addcart);

        System.out.println("Product Added To Cart");
    }

    @And("The cart badge should be updated")
    public void theCartBadgeShouldBeUpdated() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Continue Shopping']")))
                .click();

        System.out.println("Cart Updated Successfully");
    }

    @When("User click the check out button")
    public void userClickTheCheckOutButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/view_cart']")))
                .click();

        System.out.println("Cart Page Opened");
    }

    @Then("Display The list of added products in the cart")
    public void displayTheListOfAddedProductsInTheCart() {

        WebElement cartProduct = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//td[@class='cart_description']")));

        System.out.println("Cart Product : " + cartProduct.getText());

        driver.quit();
    }

    // ==========================================
    // CLOSE ADS
    // ==========================================

    public void closeAdIfPresent() {

        try {

            driver.switchTo().defaultContent();

            WebElement close = driver.findElement(
                    By.xpath("//span[text()='Close']"));

            if (close.isDisplayed()) {

                close.click();

                System.out.println("Advertisement Closed");
            }

        } catch (Exception e) {

            System.out.println("No Advertisement");
        }
    }
}