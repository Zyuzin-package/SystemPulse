package org.syspulse.core.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "exception_priority_mappings")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ExceptionPriorityMapping {

    @Id
    @Column(name = "exception_class", nullable = false, length = 1024)
    private String exceptionClass;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "priority_code", nullable = false)
    private ExceptionPriority priority;

    @Column(name = "should_notify", nullable = false)
    private boolean shouldNotify;
}
