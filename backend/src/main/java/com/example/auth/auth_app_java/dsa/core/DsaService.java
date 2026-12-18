package com.example.auth.auth_app_java.dsa.core;

import com.example.auth.auth_app_java.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * The one class a future controller needs. It lists, filters and runs problems and throws the exceptions
 * your GlobalExceptionalHandler already understands (404 for unknown slug, 400 for bad input).
 */
@Service
public class DsaService {

    private final ProblemRegistry registry;

    public DsaService(ProblemRegistry registry) {
        this.registry = registry;
    }

    /** Both filters are optional; pass {@code null} to skip one. */
    public List<ProblemInfo> list(Topic topic, Difficulty difficulty) {
        return registry.all().stream()
                .filter(info -> topic == null || info.topics().contains(topic))
                .filter(info -> difficulty == null || info.difficulty() == difficulty)
                .toList();
    }

    public ProblemInfo get(String slug) {
        return find(slug).info();
    }

    /** Runs the problem. A {@code null} or empty input runs the example from {@link ProblemInfo}. */
    public RunResult run(String slug, Map<String, Object> input) {
        Problem problem = find(slug);
        Map<String, Object> actualInput = (input == null || input.isEmpty())
                ? problem.info().exampleInput()
                : input;

        long start = System.nanoTime();
        Object output = problem.run(actualInput);
        long elapsedMicros = (System.nanoTime() - start) / 1_000;

        return new RunResult(problem.info().slug(), actualInput, output, elapsedMicros);
    }

    private Problem find(String slug) {
        return registry.find(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found: " + slug));
    }
}
