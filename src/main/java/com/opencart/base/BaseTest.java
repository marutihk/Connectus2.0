package com.opencart.base;

import com.opencart.factory.DriverFactory;
import com.opencart.utils.ConfigReader;
import com.opencart.utils.Log;

import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class BaseTest {

	protected Logger log = Log.getLogger(this.getClass());

    @BeforeClass
    public void setUp() {
        log.info("Loading configuration");
        ConfigReader.loadConfig();

        String browser = ConfigReader.get("browser");
        log.info("Initializing browser: {}", browser);

        DriverFactory.initDriver(browser);
        log.info("Browser launched successfully");
    }

    @AfterClass
    public void tearDown() {
        log.info("Closing browser");
        DriverFactory.quitDriver();
    }
	
	
	
}
