package dev.portfolio.flags.domain;

public record EvaluationContext(String userId, String country, String plan) {
    public EvaluationContext {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
    }
}

