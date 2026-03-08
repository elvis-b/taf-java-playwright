package com.ecommerce.reporting;

import com.ecommerce.framework.config.ApiProperties;
import com.ecommerce.framework.config.UiProperties;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Writes Allure environment.properties files based on configuration.
 */

public final class AllureEnvironmentWriter {

    private AllureEnvironmentWriter() {
    }

    /**
     * Writes an environment.properties file into the default Allure results directory.
     *
     * @param environment  Spring profile or logical environment name
     * @param apiProperties API configuration
     * @param uiProperties  UI configuration
     * @throws IOException when the file cannot be written
     */

    public static void writeEnvironment(String environment,
                                        ApiProperties apiProperties,
                                        UiProperties uiProperties) throws IOException {
        Path resultsDir = Path.of("target", "allure-results");
        Files.createDirectories(resultsDir);

        Map<String, String> entries = new LinkedHashMap<>();
        entries.put("Environment", environment);
        entries.put("API.Base.URL", apiProperties.getBaseUrl());
        entries.put("UI.Base.URL", uiProperties.getBaseUrl());
        entries.put("Browser", uiProperties.getBrowser());
        entries.put("Spring.Profile", environment);

        String content = entries.entrySet()
                .stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining(System.lineSeparator()));

        Files.writeString(resultsDir.resolve("environment.properties"), content);
    }

}
