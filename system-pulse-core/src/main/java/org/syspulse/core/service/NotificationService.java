package org.syspulse.core.service;

import org.syspulse.core.model.entity.RawErrorLogException;

public interface NotificationService {

    void notifyAbout(RawErrorLogException logException);
}
