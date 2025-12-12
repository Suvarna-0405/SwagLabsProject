package Swag_Labs;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.IntStream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class AddToCart {

	public static void main(String[] args) throws IOException {
		
		

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
		  // Wait for product page title
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        
        // Filter dropdown
       wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select.product_sort_container"))
        );
       
       
		
		//Test Scenario 2: Verify that the filter option works correctly and filters the products.
		
		WebElement dropdown = driver.findElement(By.cssSelector("select[class='product_sort_container']"));
		Select filter = new Select(dropdown);
		filter.selectByVisibleText("Price (high to low)");
		
		List<WebElement>Items = driver.findElements(By.cssSelector("div[class*='inventory_item_name']"));
		List<WebElement> Price = driver.findElements(By.cssSelector("div[class*='inventory_item_price']"));
		IntStream.range(0,Items.size()).forEach(i->System.out.println(Items.get(i).getText()+ " - "+Price.get(i).getText()));
		
						
		driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		
		//Test Case: Capture a screenshot of the added products.
		
		driver.findElement(By.id("shopping_cart_container")).click();
		
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./screenshots/Cartpage.png"));
		
		driver.findElement(By.id("checkout")).click();
		
		//Test Scenario 5: Complete the checkout process and ensure payment is successful.
		driver.findElement(By.id("first-name")).sendKeys("Jhon");
		driver.findElement(By.id("last-name")).sendKeys("Devid");
		driver.findElement(By.id("postal-code")).sendKeys("103265");
		driver.findElement(By.id("continue")).click();
		
		//Test Case: Capture a screenshot of the Description page and compare it with the reference image 

		File checkout = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(checkout, new File("./screenshots/CheckoutPage.png"));
		
		driver.findElement(By.id("finish")).click();
		
		//Test Case: Click on “Finish” and capture a screenshot of the successfully placed order.
		File order = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(order, new File("./screenshots/OrderPlaced.png"));
		
		System.out.println("Order placed Successfully");
		

		driver.close();
		

	}

}	
