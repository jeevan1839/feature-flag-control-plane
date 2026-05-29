package dev.portfolio.flags.adapters;

import dev.portfolio.flags.application.FlagRepository;
import dev.portfolio.flags.domain.CountryRule;
import dev.portfolio.flags.domain.FeatureFlag;
import dev.portfolio.flags.domain.PlanRule;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Repository
public class InMemoryFlagRepository implements FlagRepository {
    private final Map<String, FeatureFlag> flags = Map.of(
            "new-checkout", new FeatureFlag(
                    "new-checkout",
                    true,
                    50,
                    List.of(new CountryRule(Set.of("IN", "US")), new PlanRule(Set.of("PRO", "ENTERPRISE")))
            ),
            "ai-assistant", new FeatureFlag(
                    "ai-assistant",
                    true,
                    20,
                    List.of(new PlanRule(Set.of("ENTERPRISE")))
            )
    );

    @Override
    public Optional<FeatureFlag> findByKey(String key) {
        return Optional.ofNullable(flags.get(key));
    }
}

