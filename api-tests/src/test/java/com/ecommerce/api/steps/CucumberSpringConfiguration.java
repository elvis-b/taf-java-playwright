package com.ecommerce.api.steps;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@CucumberContextConfiguration
@SpringBootTest(classes = {com.ecommerce.api.config.ApiClientFactory.class})
@ContextConfiguration(classes = {com.ecommerce.api.config.ApiClientFactory.class})
public class CucumberSpringConfiguration {
}

