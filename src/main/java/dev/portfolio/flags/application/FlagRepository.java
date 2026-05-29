package dev.portfolio.flags.application;

import dev.portfolio.flags.domain.FeatureFlag;

import java.util.Optional;

public interface FlagRepository {
    Optional<FeatureFlag> findByKey(String key);
}

