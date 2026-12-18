package com.example.auth.auth_app_java.dsa.core;

import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Holds every {@link Problem} bean. Spring injects all of them into the constructor, so adding a new
 * problem class needs no registration code. Problems are ordered by LeetCode number, then title.
 */
@Component
public class ProblemRegistry {

    private final Map<String, Problem> bySlug;

    public ProblemRegistry(List<Problem> problems) {
        Map<String, Problem> map = new LinkedHashMap<>();
        problems.stream()
                .sorted(Comparator.comparing(Problem::info, ProblemRegistry::compare))
                .forEach(problem -> {
                    String slug = problem.info().slug();
                    if (map.putIfAbsent(slug, problem) != null) {
                        throw new IllegalStateException("Duplicate problem slug: " + slug);
                    }
                });
        this.bySlug = Collections.unmodifiableMap(map);
    }

    public List<ProblemInfo> all() {
        return bySlug.values().stream().map(Problem::info).toList();
    }

    public Optional<Problem> find(String slug) {
        if (slug == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(bySlug.get(slug.toLowerCase(Locale.ROOT)));
    }

    private static int compare(ProblemInfo a, ProblemInfo b) {
        int byNumber = Integer.compare(sortNumber(a), sortNumber(b));
        return byNumber != 0 ? byNumber : a.title().compareToIgnoreCase(b.title());
    }

    private static int sortNumber(ProblemInfo info) {
        return info.leetcodeNumber() > 0 ? info.leetcodeNumber() : Integer.MAX_VALUE;
    }
}
