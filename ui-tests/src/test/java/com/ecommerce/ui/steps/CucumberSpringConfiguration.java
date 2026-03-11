package com.ecommerce.ui.steps;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@CucumberContextConfiguration
@SpringBootTest(classes = {com.ecommerce.ui.config.PlaywrightConfig.class})
@ContextConfiguration(classes = {com.ecommerce.ui.config.PlaywrightConfig.class})
public class CucumberSpringConfiguration {
}

