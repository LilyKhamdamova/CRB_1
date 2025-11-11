import com.google.gson.JsonObject;
import org.example.Helper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

public class CurrencyRateTest {

    private WebDriver driver;
    private Helper helper;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        helper = new Helper(driver);
    }

    @Test
    public void testCompareRatesWithEtalon() throws IOException {
        helper.openCBR();
        JsonObject current = helper.getRates();
        String etalonFile = "testResult/etalon.json";
        helper.compareWithEtalon(current, etalonFile);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}