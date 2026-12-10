package org.syspulse.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SystemPulseCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(SystemPulseCoreApplication.class, args);
    }
}
