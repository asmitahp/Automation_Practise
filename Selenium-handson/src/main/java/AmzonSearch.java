import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmzonSearch {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize(); // makes the Selenium browser window open in full screen → helps avoid
                                             // layout/responsiveness issues in your tests.
        driver.get("https://www.amazon.in/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Type into search box
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("Fashion");
        driver.findElement(By.xpath("//input[@value='Go']")).click();

        // Handle dropdown
        // WebElement dropdownElement =
        // wait.until(ExpectedConditions.presenceOfElementLocated(By.id("searchDropdownBox")));
        // Select dropdown = new Select(dropdownElement);
        //
        // // Print all options to debug
        // for (WebElement option : dropdown.getOptions()) {
        // System.out.println(option.getText());
        // }
        //
        // // Try selecting by index first
        // dropdown.selectByIndex(5);

        Thread.sleep(3000); // just to see it happen
        driver.findElement(
                By.xpath("//h2[@aria-label='Men Cargo || Men Cargo Pants Cotton || Casual Cargos Pant (Cargo-46-49)']"))
                .click();
        Thread.sleep(3000);

        // Switch to the new tab
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        // Debug: check if the element exists
        List<WebElement> elements = driver.findElements(By.xpath("//input[@name='3']"));
        System.out.println("Found elements: " + elements.size());

        if (elements.size() >= 3) {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(elements.get(2))); // 3rd element,
                                                                                                      // index 2
            button.click();
        } else {
            System.out.println("Button not found!");
        }

        // After clicking the product link
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        List<WebElement> elements2 = driver.findElements(By.xpath("//input[@name='3']"));
        System.out.println("Found elements: " + elements2.size());

    }
}
