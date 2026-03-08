package com.ecommerce.ui.steps;

import com.ecommerce.framework.config.ApiProperties;
import com.ecommerce.framework.testdata.TestDataManager;
import com.ecommerce.ui.config.PlaywrightConfig;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ContextConfiguration;

/**
 * Spring configuration for Cucumber UI tests.
 * This class enables Spring dependency injection in Cucumber step definitions and hooks.
 *
 * IMPORTANT: This class must be in a package that Cucumber scans (steps or hooks package).
 */
@CucumberContextConfiguration
@SpringBootTest(classes = {com.ecommerce.ui.config.PlaywrightConfig.class})
@ContextConfiguration(classes = {com.ecommerce.ui.config.PlaywrightConfig.class})
public class CucumberSpringConfiguration {
}

