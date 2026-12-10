package org.syspulse.core.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "raw_error_log_exceptions")
@Getter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RawErrorLogException {

    @Id
    @Column(name = "event_id", nullable = false)
    private UUID eventId;

    @Column(name = "occurred_at", nullable = false)
    private OffsetDateTime occurredAt;

    @Column(name = "log_level", nullable = false, length = 16)
    private String level;

    @Column(name = "service_name", nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private String environment;

    @Column(name = "service_version", nullable = false)
    private String serviceVersion;

    @Column(nullable = false, length = 1024)
    private String logger;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "exception_class", length = 1024)
    private String exceptionClass;

    @Column(name = "stack_trace", columnDefinition = "TEXT")
    private String stackTrace;

    @Column(name = "trace_id")
    private String traceId;

    @Column(name = "error_code")
    private String errorCode;
}
