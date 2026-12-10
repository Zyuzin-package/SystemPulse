package org.syspulse.targetserver.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.syspulse.targetserver.utils.exception.DemoCustomException;

import java.util.concurrent.ThreadLocalRandom;

@Service
@ConditionalOnProperty(prefix = "target-service.random-errors", name = "enabled", havingValue = "true")
public class RandomErrorProducer {

    private static final Logger log = LoggerFactory.getLogger(RandomErrorProducer.class);

    @Scheduled(fixedDelayString = "${target-service.random-errors.delay:15s}")
    public void generate() {
        try {
            throw nextError();
        } catch (RuntimeException error) {
            log.error("Generated scheduled test error", error);
        }
    }

    private RuntimeException nextError() {
        return switch (ThreadLocalRandom.current().nextInt(3)) {
            case 0 -> new DemoCustomException("Generated scheduled custom exception");
            case 1 -> new IllegalStateException("Generated scheduled illegal state");
            default -> new IllegalArgumentException("Generated scheduled invalid argument");
        };
    }
}
