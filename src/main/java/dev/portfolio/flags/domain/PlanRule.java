package dev.portfolio.flags.domain;

import java.util.Set;

public record PlanRule(Set<String> allowedPlans) implements TargetingRule {
    @Override
    public boolean matches(EvaluationContext context) {
        return context.plan() != null && allowedPlans.contains(context.plan().toUpperCase());
    }

    @Override
    public String description() {
        return "plan in " + allowedPlans;
    }
}

