package dev.portfolio.flags.domain;

import java.util.Set;

public record CountryRule(Set<String> allowedCountries) implements TargetingRule {
    @Override
    public boolean matches(EvaluationContext context) {
        return context.country() != null && allowedCountries.contains(context.country().toUpperCase());
    }

    @Override
    public String description() {
        return "country in " + allowedCountries;
    }
}

