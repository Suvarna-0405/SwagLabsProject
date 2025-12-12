package Swag_Labs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest{

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		
		//// Extract User Name & password text
		
		WebElement UserBlock = driver.findElement(By.id("login_credentials"));
		String Username = UserBlock.getText().split("\n")[1].trim();
//		String[] lines =UserBlock.getText().split("\n");
//		String Username = lines[1].trim();
		
		
		// Get the password block
		WebElement passwordBlock = driver.findElement(By.className("login_password"));
		String password = passwordBlock.getText().split("\n")[1].trim();

		System.out.println("Extracted Password: " + password);

		// Enter Username & password in the field
		
		driver.findElement(By.id("user-name")).sendKeys(Username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("login-button")).click();
		
		driver.close();

	}

}
