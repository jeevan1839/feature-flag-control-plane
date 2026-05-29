package dev.portfolio.flags.domain;

import java.util.List;

public record FlagDecision(String flagKey, boolean enabled, int bucket, List<String> matchedRules, String reason) {
}

