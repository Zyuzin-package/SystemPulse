package org.syspulse.lib.utils;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.util.StringUtils;
import org.syspulse.lib.core.ConsoleErrorLogHandler;
import org.syspulse.lib.core.ErrorLogHandler;
import org.syspulse.lib.core.SystemPulseLogbackAppender;
import org.syspulse.lib.core.SystemPulseLogClient;

import java.util.ArrayList;
import java.util.List;

/**
 * Регистрирует appender SystemPulse в корневом logger Logback приложений Spring Boot.
 */
@AutoConfiguration
public class SystemPulseLoggingAutoConfiguration {

    @Bean
    // TODO: URL SystemPulse должен определяться автоматически; localhost — временный fallback только для локальной разработки.
    SystemPulseLogClient systemPulseLogClient(@Value("${system-pulse.url:http://localhost:8082}") String systemPulseUrl) {
        return new SystemPulseLogClient(systemPulseUrl);
    }

    @Bean
    ErrorLogHandler consoleErrorLogHandler(SystemPulseLogClient systemPulseLogClient,
                                           @Value("${system-pulse.service-name:${spring.application.name:}}") String serviceName,
                                           @Value("${system-pulse.environment:}") String environment,
                                           @Value("${system-pulse.version:}") String serviceVersion) {
        List<String> missingProperties = missingProperties(serviceName, environment, serviceVersion);
        if (!missingProperties.isEmpty()) {
            System.err.printf("WARNING: SystemPulse settings are missing: %s.%n", String.join(", ", missingProperties));
        }
        return new ConsoleErrorLogHandler(systemPulseLogClient, serviceName, environment, serviceVersion);
    }

    static List<String> missingProperties(String serviceName, String environment, String serviceVersion) {
        List<String> missingProperties = new ArrayList<>();
        if (!StringUtils.hasText(serviceName)) {
            missingProperties.add("service-name");
        }
        if (!StringUtils.hasText(environment)) {
            missingProperties.add("environment");
        }
        if (!StringUtils.hasText(serviceVersion)) {
            missingProperties.add("version");
        }
        return missingProperties;
    }

    @Bean
    SystemPulseLogbackAppender systemPulseLogbackAppender(ErrorLogHandler errorLogHandler) {
        LoggerContext loggerContext = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger rootLogger = loggerContext.getLogger(org.slf4j.Logger.ROOT_LOGGER_NAME);
        SystemPulseLogbackAppender appender = new SystemPulseLogbackAppender();
        appender.setName(SystemPulseLogbackAppender.APPENDER_NAME);
        appender.setContext(loggerContext);
        appender.setErrorLogHandler(errorLogHandler);
        appender.start();
        rootLogger.addAppender(appender);
        return appender;
    }
}
