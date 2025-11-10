import java.util.Iterator;

import java.util.Set;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class WIndowHandles {

    public static void main(String[] args) {

        // TODO Auto-generated method stub

        // System.setProperty("webdriver.chrome.driver",
        // "/Users/rahulshetty/Downloads/chromedriver");

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/loginpagePractise/#");

        driver.findElement(By.cssSelector(".blinkingText")).click();

        Set<String> windows = driver.getWindowHandles(); // [parentid,childid,subchildId] -->getWindowHandles() returns
                                                         // a Set of unique IDs for each open window/tab.

        Iterator<String> it = windows.iterator(); // Iterator is used to loop through the Set.

        String parentId = it.next();// The first next() gives parentId, the second gives childId.

        String childId = it.next();

        driver.switchTo().window(childId); // Selenium’s focus moves to the new tab.

        System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());

        driver.findElement(By.cssSelector(".im-para.red")).getText();

        String emailId = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim()
                .split(" ")[0];

        driver.switchTo().window(parentId);// Now Selenium’s focus returns to the main login page.

        driver.findElement(By.id("username")).sendKeys(emailId);

    }

}