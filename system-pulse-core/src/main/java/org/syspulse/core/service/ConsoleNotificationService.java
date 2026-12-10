package org.syspulse.core.service;

import org.springframework.stereotype.Service;
import org.syspulse.core.model.entity.RawErrorLogException;

@Service
public class ConsoleNotificationService implements NotificationService {

    @Override
    public void notifyAbout(RawErrorLogException logException) {
        System.out.println(logException);
    }
}
