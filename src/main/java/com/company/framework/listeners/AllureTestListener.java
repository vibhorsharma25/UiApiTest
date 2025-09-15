package com.company.framework.listeners;

import io.qameta.allure.Attachment;
import com.company.framework.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Allure Test Listener for enhanced reporting
 */
public class AllureTestListener implements ITestListener {
    private static final Logger logger = LoggerFactory.getLogger(AllureTestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        logger.info("Capturing screenshot for failed test: {}", result.getMethod().getMethodName());
        
        try {
            // Capture screenshot for UI tests
            if (result.getTestClass().getName().contains(".ui.") && 
                DriverManager.getInstance().getDriver() != null) {
                saveScreenshot();
            }
            
            // Capture logs
            saveTextLog(result.getThrowable().getMessage());
        } catch (Exception e) {
            logger.error("Failed to capture test failure artifacts", e);
        }
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] saveScreenshot() {
        try {
            return ((TakesScreenshot) DriverManager.getInstance().getDriver())
                    .getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            logger.error("Failed to capture screenshot", e);
            return new byte[0];
        }
    }

    @Attachment(value = "Error Log", type = "text/plain")
    public String saveTextLog(String message) {
        return message;
    }
}