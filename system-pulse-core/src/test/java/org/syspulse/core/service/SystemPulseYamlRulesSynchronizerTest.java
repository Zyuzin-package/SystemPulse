package org.syspulse.core.service;

import org.junit.jupiter.api.Test;
import org.syspulse.core.config.SystemPulseRulesProperties;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SystemPulseYamlRulesSynchronizerTest {

    @Test
    void acceptsRuleWithExceptionClass() {
        SystemPulseRulesProperties.Rule rule = rule("demo-custom");
        rule.getMatch().setExceptionClass("org.syspulse.targetserver.utils.exception.DemoCustomException");

        assertThatCode(() -> SystemPulseYamlRulesSynchronizer.validateRules(List.of(rule)))
                .doesNotThrowAnyException();
    }

    @Test
    void rejectsRuleWithBothMatchConditions() {
        SystemPulseRulesProperties.Rule rule = rule("ambiguous");
        rule.getMatch().setExceptionClass("java.lang.IllegalArgumentException");
        rule.getMatch().setErrorCode("INVALID_ARGUMENT");

        assertThatThrownBy(() -> SystemPulseYamlRulesSynchronizer.validateRules(List.of(rule)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("SystemPulse rule must contain exactly one match condition: ambiguous");
    }

    @Test
    void rejectsOverlappingRulesWithDifferentPriorities() {
        SystemPulseRulesProperties.Rule firstRule = rule("global-illegal-state");
        firstRule.getMatch().setExceptionClass("java.lang.IllegalStateException");
        SystemPulseRulesProperties.Rule secondRule = rule("target-illegal-state");
        secondRule.getMatch().setExceptionClass("java.lang.IllegalStateException");
        secondRule.getMatch().setService("target-service");
        secondRule.setPriority("P2");

        assertThatThrownBy(() -> SystemPulseYamlRulesSynchronizer.validateRules(List.of(firstRule, secondRule)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Conflicting SystemPulse rules: global-illegal-state, target-illegal-state");
    }

    private SystemPulseRulesProperties.Rule rule(String id) {
        SystemPulseRulesProperties.Rule rule = new SystemPulseRulesProperties.Rule();
        rule.setId(id);
        rule.setPriority("P1");
        return rule;
    }
}
