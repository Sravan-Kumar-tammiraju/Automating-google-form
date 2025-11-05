package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;

import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers action;

    // 🕒 Utility for nice log timestamps
    private void log(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("[INFO] " + time + " → " + message);
    }

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        action = new Wrappers(driver);
        log("Browser started and maximized.");
    }

    @Test
    public void testCase01() {
        try {
            log("Navigating to Google Form...");
            driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
            action.sleep(2000);

            // Step 1️⃣
            System.out.println("[STEP 1] Filling name: Crio Learner");
            action.type(By.xpath("(//*[@class='whsOnd zHQkBf'])[1]"), "Crio Learner");

            // Step 2️⃣
            String message = "I want to be the best QA Engineer! " + action.getCurrentEpoch();
            System.out.println("[STEP 2] Entering message: " + message);
            action.type(By.xpath("(//*[@class='KHxj8b tL9Q4c'])[1]"), message);

            // Step 3️⃣
            System.out.println("[STEP 3] Selecting Automation Testing experience (radio button)");
            action.click(By.xpath("(//div[@class='AB7Lab Id5V1'])[1]"));

            // Step 4️⃣
            System.out.println("[STEP 4] Selecting Java, Selenium, TestNG checkboxes");
            action.click(By.xpath("//*[text()='Java']"));
            action.click(By.xpath("//*[text()='Selenium']"));
            action.click(By.xpath("//*[text()='TestNG']"));

            // Step 5️⃣
            System.out.println("[STEP 5] Selecting dropdown: Mr.");
            action.click(By.xpath("//span[text()='Choose']"));
            action.click(By.xpath("(//span[text()='Mr'])[2]"));

            // Step 6️⃣
            String dateMinus7 = action.getDateMinus7Days();
            System.out.println("[STEP 6] Filling current date minus 7 days: " + dateMinus7);
            action.type(By.xpath("//input[@type='date']"), dateMinus7);

            // Step 7️⃣
            System.out.println("[STEP 7] Filling time 07:30 AM");
            action.type(By.xpath("//input[@aria-label='Hour']"), "07");
            action.type(By.xpath("//input[@aria-label='Minute']"), "30");
            List<WebElement> ampmDropdowns = driver.findElements(By.xpath("//select[@aria-label='AM/PM']"));
            if (!ampmDropdowns.isEmpty()) {
                new Select(ampmDropdowns.get(0)).selectByVisibleText("AM");
            }

            // Step 8️⃣
            System.out.println("[STEP 8] Submitting the form...");
            action.sleep(2000);
            action.click(By.xpath("//span[text()='Submit']"));

            // Step 9️⃣
            System.out.println("[STEP 9] Waiting for success message...");
            action.sleep(3000);
            String successMessage = action.getText(By.xpath("//div[@class='vHW8K']"));
            log("✅ Form submitted successfully: " + successMessage);

        } catch (Exception e) {
            System.out.println("❌ Test failed due to: " + e.getMessage());
        }
    }

    @AfterTest
    public void endTest() {
        log("Closing browser...");
        driver.quit();
        log("Test execution finished.");
    }
}
//happy coding