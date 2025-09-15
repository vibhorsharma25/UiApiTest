package com.company.framework.driver;

import com.company.framework.config.ConfigManager;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Thread-safe WebDriver Manager using ThreadLocal
 * Implements Singleton pattern for driver factory
 */
public class DriverManager {
    private static final Logger logger = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static DriverManager instance;
    private final DriverFactory driverFactory;

    private DriverManager() {
        this.driverFactory = new DriverFactory();
    }

    public static synchronized DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    public void initializeDriver() {
        if (driverThreadLocal.get() == null) {
            String browser = ConfigManager.getInstance().getBrowser();
            WebDriver driver = driverFactory.createDriver(browser);
            driverThreadLocal.set(driver);
            logger.info("Driver initialized for thread: {} with browser: {}", 
                       Thread.currentThread().getId(), browser);
        }
    }

    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            logger.info("Driver quit for thread: {}", Thread.currentThread().getId());
        }
    }
}