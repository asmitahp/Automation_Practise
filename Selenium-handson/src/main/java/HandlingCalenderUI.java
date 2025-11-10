import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Robust automation for MakeMyTrip calendar UI.
 * - Opens site
 * - Closes overlays/popups
 * - Opens departure date picker
 * - Navigates months and selects a target date
 * - Uses explicit waits, retries and catches common Selenium exceptions
 *
 * Notes:
 * - Requires Selenium + WebDriverManager or a local chromedriver on PATH.
 * - Configurable target date via args: yyyy-MM-dd (defaults to +30 days)
 */
public class HandlingCalenderUI {
    public static void main(String[] args) {
        WebDriver driver = null;
        WebDriverWait wait = null;

        // parse target date from args or default to 30 days from now
        LocalDate targetDate = LocalDate.now().plusDays(30);
        if (args != null && args.length > 0) {
            try {
                targetDate = LocalDate.parse(args[0], DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (Exception e) {
                System.out.println("Invalid date provided, falling back to +30 days: " + e.getMessage());
            }
        }

        try {
            driver = new ChromeDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.manage().window().maximize();

            driver.get("https://www.makemytrip.com/");

            // small helper lambda-like methods implemented inline
            // Close any login/overlay by clicking body
            safeClick(driver, wait, By.cssSelector("body"));

            // Wait for and click the departure field to open the calendar
            safeClick(driver, wait, By.cssSelector("label[for='departure']"));

            // The MakeMyTrip calendar uses month headings; compute expected month/year
            // strings
            String desiredMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy"));
            int attempts = 0;
            final int maxAttempts = 12; // don't loop forever

            while (attempts < maxAttempts) {
                attempts++;
                try {
                    // find visible month labels
                    List<WebElement> monthLabels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.cssSelector("div.DayPicker-Caption")));

                    boolean found = false;
                    for (WebElement label : monthLabels) {
                        if (label.getText().trim().equalsIgnoreCase(desiredMonthYear)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        // select the day cell with aria-label or data-date matching target
                        String yyyyMMdd = targetDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                        // try multiple selectors to be resilient to markup changes
                        By[] daySelectors = new By[] {
                                By.cssSelector("div[data-day='" + yyyyMMdd + "']"),
                                By.cssSelector("div[aria-label*='" + targetDate.getDayOfMonth() + "']"),
                                By.xpath(
                                        "//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))]//p[text()='"
                                                + targetDate.getDayOfMonth() + "']")
                        };

                        boolean clicked = false;
                        for (By sel : daySelectors) {
                            try {
                                WebElement dayEl = wait.until(ExpectedConditions.elementToBeClickable(sel));
                                dayEl.click();
                                clicked = true;
                                System.out.println("Selected date via selector: " + sel);
                                break;
                            } catch (TimeoutException | NoSuchElementException | StaleElementReferenceException ex) {
                                // try next selector
                            }
                        }

                        if (!clicked) {
                            // as a fallback, iterate visible day cells and match text
                            List<WebElement> days = driver
                                    .findElements(By.cssSelector("div.DayPicker-Body div.DayPicker-Day"));
                            for (WebElement d : days) {
                                try {
                                    if (!d.getAttribute("class").contains("disabled")
                                            && d.getText().trim().equals(String.valueOf(targetDate.getDayOfMonth()))) {
                                        d.click();
                                        clicked = true;
                                        System.out.println("Selected date by iterating days");
                                        break;
                                    }
                                } catch (StaleElementReferenceException se) {
                                    // skip stale
                                }
                            }
                        }

                        if (clicked)
                            break; // date selected
                    } else {
                        // click next month button
                        safeClick(driver, wait, By.cssSelector("span[data-cy='nextMonth']"));
                        Thread.sleep(500);
                    }
                } catch (TimeoutException te) {
                    System.out.println("Timeout while looking for calendar months: " + te.getMessage());
                    // attempt to re-open calendar and continue
                    safeClick(driver, wait, By.cssSelector("label[for='departure']"));
                }
            }

            // final wait briefly to observe
            Thread.sleep(1000);
            System.out.println("Finished calendar selection for: " + targetDate);

            // mark todo progress
            // ...existing code...

        } catch (Exception e) {
            System.out.println("Unexpected error during calendar automation: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                try {
                    driver.quit();
                } catch (Exception ignore) {
                }
            }

            // update todo list statuses: implement calendar automation done, add error
            // handling completed, run smoke check next
        }
    }

    // small helper to click safely
    private static void safeClick(WebDriver driver, WebDriverWait wait, By locator) {
        try {
            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
            el.click();
        } catch (Exception e) {
            // best-effort click using JS as fallback
            try {
                WebElement el = driver.findElement(locator);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            } catch (Exception ignore) {
                // give up silently; callers will retry if needed
            }
        }
    }
}
