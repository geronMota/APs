package hook;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Hook {

    private WebDriver driver;

    @Before
    public void iniciarDriver() {
        driver = DriverFactory.initializeDriver();
    }

    @After
    public void finalizarDriver() {
        //driver.quit();
    }
}
