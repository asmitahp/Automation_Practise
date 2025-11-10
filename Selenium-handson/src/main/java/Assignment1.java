import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment1 {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        By option = By.id("checkBoxOption2");
        driver.findElement(option).click();
        String optionValue = driver.findElement(option).getAttribute("value");
        Select dropdown = new Select(driver.findElement(By.id("dropdown-class-example")));
        dropdown.selectByVisibleText(optionValue);
        System.out.println("Dropdown option selected: " + optionValue);

    }

}
