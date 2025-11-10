import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        List<WebElement> frames = driver.findElements(By.tagName("frame"));
        System.out.println("Top level of frames are :" + " " + frames.size());
        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-top']")));
        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-middle']")));
        String textInsideFrame = driver.findElement(By.id("content")).getText();
        System.out.println("Text inside the frame is :" + " " + textInsideFrame);
        driver.switchTo().defaultContent();

    }

}
