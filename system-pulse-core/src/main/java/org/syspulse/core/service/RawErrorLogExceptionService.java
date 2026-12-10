package org.syspulse.core.service;

import org.springframework.stereotype.Service;
import org.syspulse.core.model.entity.RawErrorLogException;
import org.syspulse.model.RawLogEvent;

@Service
public class RawErrorLogExceptionService {

    private final RawErrorLogExceptionPersistenceService rawErrorLogExceptionPersistenceService;
    private final NotificationService notificationService;

    public RawErrorLogExceptionService(RawErrorLogExceptionPersistenceService rawErrorLogExceptionPersistenceService, NotificationService notificationService) {
        this.rawErrorLogExceptionPersistenceService = rawErrorLogExceptionPersistenceService;
        this.notificationService = notificationService;
    }

    public void save(RawLogEvent logEvent) {
        RawErrorLogException logException = rawErrorLogExceptionPersistenceService.save(logEvent);
        notificationService.notifyAbout(logException);
    }
}
