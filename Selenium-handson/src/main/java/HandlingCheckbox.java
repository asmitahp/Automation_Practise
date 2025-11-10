import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckbox {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        System.out.println(driver.findElement(By.cssSelector("input[id*='ctl00_mainContent_chk_f']")).isSelected());
        driver.findElement(By.cssSelector("input[id*='ctl00_mainContent_chk_f']")).click();
        System.out.println(driver.findElement(By.cssSelector("input[id*='ctl00_mainContent_chk_f']")).isSelected());
        // now we have to get a count of total no of checkboxes present in that page

        System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
        

    }
}
