package dev.portfolio.flags.web;

import dev.portfolio.flags.application.FlagEvaluator;
import dev.portfolio.flags.domain.EvaluationContext;
import dev.portfolio.flags.domain.FlagDecision;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlagController {
    private final FlagEvaluator evaluator;

    public FlagController(FlagEvaluator evaluator) {
        this.evaluator = evaluator;
    }

    @PostMapping("/flags/{key}/evaluate")
    public FlagDecision evaluate(@PathVariable String key, @RequestBody @Valid EvaluationRequest request) {
        return evaluator.evaluate(key, new EvaluationContext(request.userId(), request.country(), request.plan()));
    }

    public record EvaluationRequest(@NotBlank String userId, String country, String plan) {
    }
}

