package org.syspulse.core.service;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.syspulse.core.config.SystemPulseRulesProperties;
import org.syspulse.core.model.entity.ExceptionPriority;
import org.syspulse.core.model.entity.ExceptionPriorityMapping;
import org.syspulse.core.repository.ExceptionPriorityMappingRepository;
import org.syspulse.core.repository.ExceptionPriorityRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class SystemPulseYamlRulesSynchronizer implements ApplicationRunner {

    private static final String YAML_SOURCE = "YAML";

    private final SystemPulseRulesProperties rulesProperties;
    private final ExceptionPriorityMappingRepository mappingRepository;
    private final ExceptionPriorityRepository priorityRepository;

    public SystemPulseYamlRulesSynchronizer(SystemPulseRulesProperties rulesProperties,
                                            ExceptionPriorityMappingRepository mappingRepository,
                                            ExceptionPriorityRepository priorityRepository) {
        this.rulesProperties = rulesProperties;
        this.mappingRepository = mappingRepository;
        this.priorityRepository = priorityRepository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        List<SystemPulseRulesProperties.Rule> rules = rulesProperties.getRules();
        validateRules(rules);

        for (SystemPulseRulesProperties.Rule rule : rules) {
            ExceptionPriority priority = priorityRepository.findById(rule.getPriority())
                    .orElseThrow(() -> new IllegalStateException("Unknown priority: " + rule.getPriority()));
            String exceptionClass = emptyToNull(rule.getMatch().getExceptionClass());
            String errorCode = emptyToNull(rule.getMatch().getErrorCode());
            String serviceName = emptyToNull(rule.getMatch().getService());

            mappingRepository.findById(rule.getId())
                    .ifPresentOrElse(
                            mapping -> mapping.update(exceptionClass, errorCode, serviceName, priority,
                                    rule.isNotify(), rule.isRemoved(), YAML_SOURCE),
                            () -> mappingRepository.save(ExceptionPriorityMapping.create(rule.getId(), exceptionClass,
                                    errorCode, serviceName, priority, rule.isNotify(), rule.isRemoved(), YAML_SOURCE))
                    );
        }
    }

    static void validateRules(List<SystemPulseRulesProperties.Rule> rules) {
        Set<String> ids = new HashSet<>();
        for (SystemPulseRulesProperties.Rule rule : rules) {
            if (!StringUtils.hasText(rule.getId())) {
                throw new IllegalStateException("SystemPulse rule id must not be blank");
            }
            if (!ids.add(rule.getId())) {
                throw new IllegalStateException("Duplicate SystemPulse rule id: " + rule.getId());
            }
            if (rule.getMatch() == null) {
                throw new IllegalStateException("SystemPulse rule match must be specified: " + rule.getId());
            }
            boolean hasExceptionClass = StringUtils.hasText(rule.getMatch().getExceptionClass());
            boolean hasErrorCode = StringUtils.hasText(rule.getMatch().getErrorCode());
            if (hasExceptionClass == hasErrorCode) {
                throw new IllegalStateException("SystemPulse rule must contain exactly one match condition: " + rule.getId());
            }
            if (!StringUtils.hasText(rule.getPriority())) {
                throw new IllegalStateException("SystemPulse rule priority must not be blank: " + rule.getId());
            }
        }
        for (int firstIndex = 0; firstIndex < rules.size(); firstIndex++) {
            for (int secondIndex = firstIndex + 1; secondIndex < rules.size(); secondIndex++) {
                SystemPulseRulesProperties.Rule firstRule = rules.get(firstIndex);
                SystemPulseRulesProperties.Rule secondRule = rules.get(secondIndex);
                if (matchesSameEvent(firstRule, secondRule) && hasDifferentResult(firstRule, secondRule)) {
                    throw new IllegalStateException("Conflicting SystemPulse rules: "
                            + firstRule.getId() + ", " + secondRule.getId());
                }
            }
        }
    }

    private static boolean matchesSameEvent(SystemPulseRulesProperties.Rule firstRule,
                                            SystemPulseRulesProperties.Rule secondRule) {
        boolean sameExceptionClass = StringUtils.hasText(firstRule.getMatch().getExceptionClass())
                && firstRule.getMatch().getExceptionClass().equals(secondRule.getMatch().getExceptionClass());
        boolean sameErrorCode = StringUtils.hasText(firstRule.getMatch().getErrorCode())
                && firstRule.getMatch().getErrorCode().equals(secondRule.getMatch().getErrorCode());
        return (sameExceptionClass || sameErrorCode) && servicesOverlap(firstRule, secondRule);
    }

    private static boolean servicesOverlap(SystemPulseRulesProperties.Rule firstRule,
                                           SystemPulseRulesProperties.Rule secondRule) {
        String firstService = firstRule.getMatch().getService();
        String secondService = secondRule.getMatch().getService();
        return !StringUtils.hasText(firstService) || !StringUtils.hasText(secondService)
                || firstService.equals(secondService);
    }

    private static boolean hasDifferentResult(SystemPulseRulesProperties.Rule firstRule,
                                              SystemPulseRulesProperties.Rule secondRule) {
        return !firstRule.getPriority().equals(secondRule.getPriority())
                || firstRule.isNotify() != secondRule.isNotify()
                || firstRule.isRemoved() != secondRule.isRemoved();
    }

    private static String emptyToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }
}
