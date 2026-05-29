package dev.portfolio.flags.application;

import dev.portfolio.flags.domain.CountryRule;
import dev.portfolio.flags.domain.EvaluationContext;
import dev.portfolio.flags.domain.FeatureFlag;
import dev.portfolio.flags.domain.PlanRule;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class FlagEvaluatorTest {
    @Test
    void rejectsWhenTargetingRulesDoNotMatch() {
        FlagEvaluator evaluator = new FlagEvaluator(key -> Optional.of(new FeatureFlag(
                key,
                true,
                100,
                List.of(new CountryRule(Set.of("IN")), new PlanRule(Set.of("PRO")))
        )));

        var decision = evaluator.evaluate("new-checkout", new EvaluationContext("user-1", "US", "PRO"));

        assertThat(decision.enabled()).isFalse();
        assertThat(decision.reason()).isEqualTo("targeting rules not satisfied");
    }

    @Test
    void enablesWhenTargetingMatchesAndRolloutIsFull() {
        FlagEvaluator evaluator = new FlagEvaluator(key -> Optional.of(new FeatureFlag(
                key,
                true,
                100,
                List.of(new CountryRule(Set.of("IN")), new PlanRule(Set.of("PRO")))
        )));

        var decision = evaluator.evaluate("new-checkout", new EvaluationContext("user-1", "IN", "PRO"));

        assertThat(decision.enabled()).isTrue();
        assertThat(decision.matchedRules()).hasSize(2);
    }
}

