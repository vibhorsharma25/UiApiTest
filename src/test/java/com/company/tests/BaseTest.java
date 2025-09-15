package com.company.tests;

import com.company.framework.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

/**
 * Base Test Class
 * Common setup and configuration for all test classes
 */
public abstract class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected ConfigManager configManager;

    @BeforeClass
    public void baseSetUp() {
        configManager = ConfigManager.getInstance();
        logger.info("Base test setup completed for environment: {}", configManager.getEnvironment());
    }
}