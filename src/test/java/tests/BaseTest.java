package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;
import java.util.UUID;

public abstract class BaseTest {
    protected WebDriver driver;
    protected String baseUrl = System.getProperty("base.url", "http://localhost:8100");
    protected static final String PASSWORD = "secret123";

    @BeforeEach
    void setUp() {
        String profileDir = System.getProperty("java.io.tmpdir") + File.separator + "chrome-" + UUID.randomUUID();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",
                "--disable-gpu", "--window-size=1366,900", "--disable-extensions",
                "--disable-crash-reporter", "--remote-allow-origins=*",
                "--user-data-dir=" + profileDir);
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    protected String uniqueName() {
        return "t" + Long.toString(System.currentTimeMillis(), 36) + (int) (Math.random() * 900 + 100);
    }

    protected void signUp(String username, String password) {
        driver.get(baseUrl + "/signup");
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("email")).sendKeys(username + "@example.com");
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("form[action='/signup'] button")).click();
    }

    protected void logIn(String username, String password) {
        driver.get(baseUrl + "/login");
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("form[action='/login'] button")).click();
    }
}