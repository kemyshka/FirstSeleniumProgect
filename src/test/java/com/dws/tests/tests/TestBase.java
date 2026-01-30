package com.dws.tests.tests;
import com.dws.core.ApplicationManager;
import org.openqa.selenium.remote.Browser;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import java.util.logging.Logger;

public class TestBase {
    protected static final Logger logger =
            Logger.getLogger(TestBase.class.getName());



    protected static ApplicationManager app = new ApplicationManager
            (System.getProperty("browser", Browser.CHROME.browserName()));

    @BeforeSuite
    public void setUp() {

        logger.info("INIT ApplicationManager");
        app.init();
    }

    @AfterSuite(enabled = true)
    public void tearDown() {
        logger.info("STOP ApplicationManager");
        app.stop();
    }
    @BeforeMethod
    public void precondition() {
        logger.info("=== Precondition before test ===");
        app.getDriver().get("https://demowebshop.tricentis.com/");
    }

    @AfterMethod
    public void postCondition() {
        logger.info("=== Postcondition after test ===");
    }

}
