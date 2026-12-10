package org.syspulse.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.syspulse.core.model.entity.RawErrorLogException;

import java.util.UUID;

public interface RawErrorLogExceptionRepository extends JpaRepository<RawErrorLogException, UUID> {
}
