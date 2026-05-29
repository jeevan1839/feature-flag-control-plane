package dev.portfolio.flags.domain;

import java.util.List;

public record FeatureFlag(
        String key,
        boolean enabled,
        int rolloutPercentage,
        List<TargetingRule> targetingRules
) {
    public FeatureFlag {
        if (rolloutPercentage < 0 || rolloutPercentage > 100) {
            throw new IllegalArgumentException("rolloutPercentage must be 0-100");
        }
        targetingRules = List.copyOf(targetingRules);
    }
}

