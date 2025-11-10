import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize(); // to open the chrome browser in maximized mode
		driver.get("https://www.google.com/"); /*
												 * Opens the given URL in the browser & Waits until the page is
												 * completely loaded before moving to the next command.
												 */

		driver.navigate()
				.to("https://rahulshettyacademy.com/AutomationPractice/"); /*
																			 * is used for navigation between URLs (like
																			 * forward/back/refresh), and it doesn’t
																			 * always wait for the full page load.
																			 */
		driver.navigate().back();
		driver.navigate().forward();

	}

}
