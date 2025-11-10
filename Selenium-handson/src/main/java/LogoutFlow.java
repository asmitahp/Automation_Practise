import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LogoutFlow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name="Asmita";
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);

		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");

		driver.findElement(By.id("chkboxOne")).click();

		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		String actualText = driver.findElement(By.tagName("p")).getText();
		String expectedText = "You are successfully logged in.";
		try {
		    Assert.assertEquals(actualText, expectedText);
		    System.out.println("✅ Test Case Passed: Text matches expected.");
		} catch (AssertionError error) {
		    System.out.println("❌ Test Case Failed: Expected '" + expectedText + "' but got '" + actualText + "'");
		    throw error; // rethrow so TestNG still marks it as failed
		    
		    //When a test case is passed--> ✅ Test Case Passed: Text matches expected.
		    //when a test case fails--> ❌ Test Case Failed: Expected 'You are successfully logged in' but got 'You are successfully logged in.'
		}
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+name+",");
		driver.findElement(By.xpath("//Button[text()='Log Out']")).click();
		driver.close();
	}

}
