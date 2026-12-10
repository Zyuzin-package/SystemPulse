package org.syspulse.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.syspulse.core.model.entity.ExceptionPriorityMapping;

public interface ExceptionPriorityMappingRepository extends JpaRepository<ExceptionPriorityMapping, String> {
}
