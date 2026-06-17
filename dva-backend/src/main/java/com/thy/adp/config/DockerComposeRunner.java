package com.thy.adp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Paths;

@Component
public class DockerComposeRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DockerComposeRunner.class);

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String workDir = System.getProperty("user.dir");
        File composeFile = Paths.get(workDir, "docker-compose.yml").normalize().toFile();
        if (!composeFile.exists()) {
            composeFile = Paths.get(workDir, "..", "docker-compose.yml").normalize().toFile();
        }

        log.info("docker-compose.yml path: {}", composeFile.getAbsolutePath());
        log.info("docker-compose.yml exists: {}", composeFile.exists());

        if (!composeFile.exists()) {
            log.warn("docker-compose.yml bulunamadi, Docker Compose baslatilmiyor.");
            return;
        }

        File envFile = composeFile.toPath().getParent().resolve(".env").toFile();
        new ProcessBuilder("cmd", "/c", "docker", "compose",
                "-f", composeFile.getAbsolutePath(),
                "--env-file", envFile.getAbsolutePath(),
                "up", "-d", "--build")
                .inheritIO()
                .start();
    }
}
