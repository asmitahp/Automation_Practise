import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandlingAutosuggestiveDropdown {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);
        List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));// to get the list
                                                                                                     // of all the
                                                                                                     // options

        for (WebElement option : options) // to iterate over each options and store in option variable of type
                                          // webelement

        {

            if (option.getText().equalsIgnoreCase("India"))

            {

                option.click();
                break; // once the match is found , to exit the loop

            }
        }
    }
}
