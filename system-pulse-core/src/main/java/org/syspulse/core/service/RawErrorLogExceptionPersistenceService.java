package org.syspulse.core.service;

import org.springframework.stereotype.Service;
import org.syspulse.core.model.entity.RawErrorLogException;
import org.syspulse.core.repository.RawErrorLogExceptionRepository;
import org.syspulse.model.RawLogEvent;

@Service
public class RawErrorLogExceptionPersistenceService {

    private final RawErrorLogExceptionRepository rawErrorLogExceptionRepository;

    public RawErrorLogExceptionPersistenceService(RawErrorLogExceptionRepository rawErrorLogExceptionRepository) {
        this.rawErrorLogExceptionRepository = rawErrorLogExceptionRepository;
    }

    public RawErrorLogException save(RawLogEvent logEvent) {
        RawErrorLogException logException = RawErrorLogException.builder()
                .eventId(logEvent.getEventId())
                .occurredAt(logEvent.getOccurredAt())
                .level(logEvent.getLevel())
                .serviceName(logEvent.getService().getName())
                .environment(logEvent.getService().getEnvironment())
                .serviceVersion(logEvent.getService().getVersion())
                .logger(logEvent.getLogger())
                .message(logEvent.getMessage())
                .exceptionClass(logEvent.getExceptionClass())
                .stackTrace(logEvent.getStackTrace())
                .traceId(logEvent.getTraceId())
                .errorCode(logEvent.getErrorCode())
                .build();

        return rawErrorLogExceptionRepository.save(logException);
    }
}
