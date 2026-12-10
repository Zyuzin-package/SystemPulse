package org.syspulse.core.api;

import org.syspulse.model.RawLogEvent;
import org.syspulse.core.service.RawErrorLogExceptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Принимает записи логов от подключённых сервисов.
 */
@RestController
public class LogEventController {

    private final RawErrorLogExceptionService rawErrorLogExceptionService;

    public LogEventController(RawErrorLogExceptionService rawErrorLogExceptionService) {
        this.rawErrorLogExceptionService = rawErrorLogExceptionService;
    }

    @PostMapping("/api/systempulse/v1/logs")
    public ResponseEntity<Void> receive(@RequestBody RawLogEvent logEvent) {
        rawErrorLogExceptionService.save(logEvent);
        return ResponseEntity.accepted().build();
    }
}
