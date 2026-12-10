package org.syspulse.core.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "priorities")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ExceptionPriority {

    @Id
    @Column(nullable = false, length = 2)
    private String code;

    @Column(name = "sort_order", nullable = false, unique = true)
    private short sortOrder;

    @OneToMany(mappedBy = "priority")
    private Set<ExceptionPriorityMapping> exceptionMappings = new HashSet<>();
}
