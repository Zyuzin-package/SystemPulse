package org.syspulse.lib.utils;

import org.junit.jupiter.api.Test;
import org.syspulse.lib.core.SystemPulseLogClient;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class SystemPulseLoggingAutoConfigurationTest {

    @Test
    void warnsAboutBlankSystemPulseMetadata() {
        PrintStream originalErrorStream = System.err;
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        System.setErr(new PrintStream(errorOutput, true, StandardCharsets.UTF_8));

        try {
            new SystemPulseLoggingAutoConfiguration().consoleErrorLogHandler(
                    new SystemPulseLogClient("http://localhost:8080"), " ", "", "1.0.0");
        } finally {
            System.setErr(originalErrorStream);
        }

        assertThat(errorOutput.toString(StandardCharsets.UTF_8))
                .isEqualTo("WARNING: SystemPulse settings are missing: service-name, environment." + System.lineSeparator());
    }

    @Test
    void acceptsFilledSystemPulseMetadata() {
        assertThat(SystemPulseLoggingAutoConfiguration.missingProperties("target-service", "local", "1.0.0"))
                .isEmpty();
    }
}
