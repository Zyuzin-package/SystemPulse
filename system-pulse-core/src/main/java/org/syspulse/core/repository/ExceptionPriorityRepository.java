package org.syspulse.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.syspulse.core.model.entity.ExceptionPriority;

public interface ExceptionPriorityRepository extends JpaRepository<ExceptionPriority, String> {
}
