import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class CountLinks_1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");

        // locate the column once to get the initial count
        int linkCount = driver
                .findElement(By.xpath("//div[@class='navFooterVerticalRow navAccessibility']//div[1]//ul[1]"))
                .findElements(By.tagName("a")).size();

        // simple for-loop: re-find anchors each iteration to avoid stale references
        for (int i = 0; i < linkCount; i++) {
            WebElement column = driver
                    .findElement(By.xpath("//div[@class='navFooterVerticalRow navAccessibility']//div[1]//ul[1]"));

            List<WebElement> anchors = column.findElements(By.tagName("a"));
            if (i >= anchors.size())
                break;

            String openInNewTab = Keys.chord(Keys.COMMAND, Keys.RETURN); // use COMMAND on macOS
            anchors.get(i).sendKeys(openInNewTab);

            Thread.sleep(500); // small pause; replace with explicit waits when possible
        }

        // to print the title of all the opened tabs
        Set<String> alltabs = driver.getWindowHandles();
        Iterator<String> it = alltabs.iterator();
        while (it.hasNext()) {
            driver.switchTo().window(it.next());
            System.out.println(driver.getTitle());
        }

    }
}
