import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingDrop_down {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize(); // makes the Selenium browser window open in full screen → helps avoid
												// layout/responsiveness issues in your tests.
		driver.get("https://www.amazon.in/");
		System.out.println("The page title is: " + driver.getTitle());
//Creates an explicit wait object. 
//This tells Selenium: “I’m willing to wait up to 10 seconds for a certain condition to be true before throwing an exception.”
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	      Handle dropdown

		// The until(...) method keeps checking every 500ms until the condition is met
		// (or until 10 seconds is over).

//Here the condition is presenceOfElementLocated(By.id("searchDropdownBox")).

//Meaning: “Wait until an element with id searchDropdownBox is present in the DOM.”
		WebElement dropdownElement = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.id("searchDropdownBox")));

		Select dropdown = new Select(dropdownElement);

		// Print all options to debug
		//.getOptions() returns a List<WebElement> containing all the <option> tags inside the <select> dropdown.
		for (WebElement option : dropdown.getOptions()) { //This loop iterates through every option in the dropdown and prints its label text.
			System.out.println(option.getText());
		}

		// Try selecting by index first
		dropdown.selectByVisibleText("Appliances");

		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
		searchBox.sendKeys("Hair Dryer for a man");
		driver.findElement(By.xpath("//input[@value='Go']")).click();

		WebElement checkBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='brandsRefinements']//li[@id='p_123/359227']//i[@class='a-icon a-icon-checkbox']")));

		driver.findElement(By.xpath("//div[@id='brandsRefinements']//li[@id='p_123/359227']//i[@class='a-icon a-icon-checkbox']"));
		checkBox.click();
		System.out.println(driver.findElement(By.xpath("//div[@id='brandsRefinements']//li[@id='p_123/359227']//i[@class='a-icon a-icon-checkbox']")).isSelected()); 


		Thread.sleep(3000); // just to see it happen
		driver.quit();

	}

}
