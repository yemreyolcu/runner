package emre.tech.runner;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConfigLogger implements ApplicationRunner {

    private final Environment env;

    @Value("${spring.application.name}")
    private String appName;

    @Value("${custom.config.value:NOT_FOUND}")
    private String customConfigValue;

    @Override
    public void run(ApplicationArguments args) {
        String activeProfiles = String.join(", ", env.getActiveProfiles());

        System.out.println("========================================");
        System.out.println("Application Config Summary");
        System.out.println("----------------------------------------");
        System.out.println("App Name          : " + appName);
        System.out.println("Active Profiles   : " + activeProfiles);
        System.out.println("Config Server URL : " + env.getProperty("spring.cloud.config.uri"));
        System.out.println("Custom Value      : " + customConfigValue);
        System.out.println("========================================");
    }
}
