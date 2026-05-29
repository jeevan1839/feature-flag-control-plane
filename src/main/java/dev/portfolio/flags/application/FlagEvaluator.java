package dev.portfolio.flags.application;

import dev.portfolio.flags.domain.EvaluationContext;
import dev.portfolio.flags.domain.FeatureFlag;
import dev.portfolio.flags.domain.FlagDecision;
import dev.portfolio.flags.domain.TargetingRule;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

@Service
public class FlagEvaluator {
    private final FlagRepository repository;

    public FlagEvaluator(FlagRepository repository) {
        this.repository = repository;
    }

    public FlagDecision evaluate(String flagKey, EvaluationContext context) {
        FeatureFlag flag = repository.findByKey(flagKey)
                .orElseThrow(() -> new IllegalArgumentException("unknown flag: " + flagKey));

        if (!flag.enabled()) {
            return new FlagDecision(flag.key(), false, bucket(flag.key(), context.userId()), List.of(), "flag disabled");
        }

        List<String> matchedRules = flag.targetingRules().stream()
                .filter(rule -> rule.matches(context))
                .map(TargetingRule::description)
                .toList();

        if (matchedRules.size() != flag.targetingRules().size()) {
            return new FlagDecision(flag.key(), false, bucket(flag.key(), context.userId()), matchedRules, "targeting rules not satisfied");
        }

        int bucket = bucket(flag.key(), context.userId());
        boolean enabled = bucket < flag.rolloutPercentage();
        String reason = enabled ? "within rollout bucket" : "outside rollout bucket";
        return new FlagDecision(flag.key(), enabled, bucket, matchedRules, reason);
    }

    private int bucket(String flagKey, String userId) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest((flagKey + ":" + userId).getBytes(StandardCharsets.UTF_8));
            String firstBytes = HexFormat.of().formatHex(bytes).substring(0, 8);
            return Math.floorMod(Long.valueOf(firstBytes, 16).intValue(), 100);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is required", e);
        }
    }
}

