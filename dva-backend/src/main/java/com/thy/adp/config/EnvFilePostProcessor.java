package com.thy.adp.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class EnvFilePostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String workDir = System.getProperty("user.dir");
        Path envFile = Paths.get(workDir, ".env").normalize();
        if (!Files.exists(envFile)) {
            envFile = Paths.get(workDir, "..", ".env").normalize();
        }
        if (!Files.exists(envFile)) {
            return;
        }
        Map<String, Object> props = new HashMap<>();
        try {
            Files.lines(envFile)
                .filter(line -> !line.isBlank() && !line.startsWith("#") && line.contains("="))
                .forEach(line -> {
                    int idx = line.indexOf('=');
                    props.put(line.substring(0, idx).trim(), line.substring(idx + 1).trim());
                });
        } catch (IOException e) {
            return;
        }
        environment.getPropertySources().addLast(new MapPropertySource("rootDotenv", props));
    }
}