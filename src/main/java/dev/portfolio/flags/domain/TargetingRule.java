package dev.portfolio.flags.domain;

public interface TargetingRule {
    boolean matches(EvaluationContext context);

    String description();
}

