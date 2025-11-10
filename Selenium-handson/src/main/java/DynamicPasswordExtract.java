import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicPasswordExtract {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String password=PasswordExtract(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Asmita");

		driver.findElement(By.name("inputPassword")).sendKeys(password);

		driver.findElement(By.className("signInBtn")).click();
		driver.findElement(By.linkText("Forgot your password?")).click();

		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Asmita");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("pandeyasmita18@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9628843960");

		WebElement resetBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".reset-pwd-btn")));

		driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
		resetBtn.click();

	}
	public static String PasswordExtract(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
		String getPassword=driver.findElement(By.tagName("p")).getText();
		//Please use temporary password 'rahulshettyacademy' to Login.
		String[] passwordArray=getPassword.split("'");//storing the string in an array
		//0th index=Please use temporary password
		//1'th index=rahulshettyacademy' to Login.
		String[] passwordArray2=passwordArray[1].split("'");// to access 1 index
		//0 index=rahulshettyacademy
		//1 index=to Login.
		String password=passwordArray[2];
		return password;
		

		
		
	}

}
