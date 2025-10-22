package products;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class shopping {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/v1/index.html");
        System.out.println("✅ Page title is: " + driver.getTitle());
    }

    @Test
    public void loginToSwagLabs() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("inventory"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"), "Login failed!");
        System.out.println("✅ Login successful! Current URL: " + currentUrl);
    }

    @Test(dependsOnMethods = "loginToSwagLabs")
    public void addToCart() {
        WebElement addToCartButton = driver.findElement(By.xpath("//*[@id='inventory_container']/div/div[1]/div[3]/button"));
        addToCartButton.click();

        WebElement cartView = driver.findElement(By.xpath("//*[@id='shopping_cart_container']/a"));
        cartView.click();

        System.out.println("✅ Item added to cart and viewed successfully");
    }
    
    @Test(dependsOnMethods = "addToCart")
    public void Checkout() {
        WebElement checkoutbtn = driver.findElement(By.xpath("//*[@id=\"cart_contents_container\"]/div/div[2]/a[2]"));
        checkoutbtn.click();

        driver.findElement(By.id("first-name")).sendKeys("Muhammad");
        driver.findElement(By.id("last-name")).sendKeys("Tayyab");
        driver.findElement(By.id("postal-code")).sendKeys("51310");
        driver.findElement(By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[2]/input")).click();
        System.out.println("✅ Checkout details entered successfully");
        
        // Checkout Overview
        driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[8]/a[2]")).click();

        System.out.println("✅ Thank You For Your Order");
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
        System.out.println("Browser closed");
    }
}















