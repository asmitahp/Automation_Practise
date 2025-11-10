import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandleAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/windows");
        String parent = driver.getWindowHandle();
        driver.findElement(By.cssSelector("a[href='/windows/new']")).click();
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());
            }

        }
        driver.switchTo().window(parent);
        System.out.println(driver.findElement(By.cssSelector("div.example h3")).getText());

    }
}