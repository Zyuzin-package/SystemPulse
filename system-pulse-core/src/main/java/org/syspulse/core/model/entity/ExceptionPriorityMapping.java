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
    @Column(name = "rule_id", nullable = false, length = 255)
    private String ruleId;

    @Column(name = "exception_class", length = 1024)
    private String exceptionClass;

    @Column(name = "error_code", length = 255)
    private String errorCode;

    @Column(name = "service_name", length = 255)
    private String serviceName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "priority_code", nullable = false)
    private ExceptionPriority priority;

    @Column(name = "should_notify", nullable = false)
    private boolean shouldNotify;

    @Column(nullable = false)
    private boolean removed;

    @Column(name = "rule_source", nullable = false, length = 32)
    private String ruleSource;

    public static ExceptionPriorityMapping create(String ruleId, String exceptionClass, String errorCode,
                                                  String serviceName, ExceptionPriority priority, boolean shouldNotify,
                                                  boolean removed, String ruleSource) {
        ExceptionPriorityMapping mapping = new ExceptionPriorityMapping();
        mapping.ruleId = ruleId;
        mapping.update(exceptionClass, errorCode, serviceName, priority, shouldNotify, removed, ruleSource);
        return mapping;
    }

    public void update(String exceptionClass, String errorCode, String serviceName, ExceptionPriority priority,
                       boolean shouldNotify, boolean removed, String ruleSource) {
        this.exceptionClass = exceptionClass;
        this.errorCode = errorCode;
        this.serviceName = serviceName;
        this.priority = priority;
        this.shouldNotify = shouldNotify;
        this.removed = removed;
        this.ruleSource = ruleSource;
    }
}
