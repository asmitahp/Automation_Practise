import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class googleAutomation {
    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.findElement(By.id("APjFqb")).sendKeys("Amazon");
        //driver.close();

    }

}
