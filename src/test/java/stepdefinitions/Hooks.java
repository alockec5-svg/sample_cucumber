package stepdefinitions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {
    public static WebDriver driver;


    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // auto-downloads correct driver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
        public void tearDown() throws InterruptedException {
        if (driver != null) {
            driver.quit();
            Thread.sleep(1000);
        }
    }
}