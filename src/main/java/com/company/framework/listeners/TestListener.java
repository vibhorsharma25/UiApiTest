package com.company.framework.listeners;

import com.company.framework.driver.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Test Listener implementing Observer pattern
 */
public class TestListener implements ITestListener {
    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Starting test: {}", result.getMethod().getMethodName());
        
        // Initialize WebDriver for UI tests
        if (isUiTest(result)) {
            DriverManager.getInstance().initializeDriver();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test passed: {}", result.getMethod().getMethodName());
        cleanupDriver(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: {} - {}", 
                    result.getMethod().getMethodName(), 
                    result.getThrowable().getMessage());
        
        // Take screenshot for UI tests
        if (isUiTest(result)) {
            takeScreenshot(result);
        }
        
        cleanupDriver(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Test skipped: {}", result.getMethod().getMethodName());
        cleanupDriver(result);
    }

    private boolean isUiTest(ITestResult result) {
        return result.getTestClass().getName().contains(".ui.");
    }

    private void takeScreenshot(ITestResult result) {
        try {
            ScreenshotUtil.captureScreenshot(result.getMethod().getMethodName());
        } catch (Exception e) {
            logger.error("Failed to capture screenshot", e);
        }
    }

    private void cleanupDriver(ITestResult result) {
        if (isUiTest(result)) {
            DriverManager.getInstance().quitDriver();
        }
    }
}