import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsPractise {
    public static void main(String[] args) throws InterruptedException {

        // TODO Auto-generated method stub

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        Actions hover = new Actions(driver);
        WebElement move = driver.findElement(By.cssSelector("div[id='nav-link-accountList']"));
        hover.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT)
                .sendKeys("hello").build().perform();

        hover.moveToElement(move).build().perform();

    }
}
