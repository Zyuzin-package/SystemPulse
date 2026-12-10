package org.syspulse.core.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
	private static final Logger log = LoggerFactory.getLogger(LogEventController.class);

    public LogEventController(RawErrorLogExceptionService rawErrorLogExceptionService) {
        this.rawErrorLogExceptionService = rawErrorLogExceptionService;
    }

	// TODO: На будущее добавить сюда кафку, чтобы при приеме сообщения сразу публиковалось событие в кафку и говорилось 200 ОК
	//        а что на стороне ядра происходит будет отдельно обрабатываться.
	//        Соответственно RawErrorLogExceptionService выносим в консумера, тут продюсер. Топик один, партиция одна
	@PostMapping("/api/systempulse/v1/logs")
    public ResponseEntity<Void> receive(@RequestBody RawLogEvent logEvent) {
		try {
			rawErrorLogExceptionService.save(logEvent);
		} catch (Exception exception){
			log.error("Failed to save SystemPulse log event", exception);
		}

        return ResponseEntity.accepted().build();
    }
}
