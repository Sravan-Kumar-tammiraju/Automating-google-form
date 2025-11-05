package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {
    ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Wrapper for clicking
    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Wrapper for typing text
    public void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    // Wrapper for sleep (manual pause for captcha or visual validation)
    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Wrapper for getting text safely
    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    // Wrapper for getting dynamic date (current date - 7 days)
    public String getDateMinus7Days() {
        LocalDate date = LocalDate.now().minusDays(7);
        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // Wrapper for epoch time
    public String getCurrentEpoch() {
        return String.valueOf(Instant.now().getEpochSecond());
    }
}
