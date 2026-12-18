package com.example.auth.auth_app_java.dsa.core;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Everything a UI needs to list a problem and pre-fill its input form.
 * It is a record of plain types, so Jackson can return it from a controller as-is.
 *
 * @param slug           stable id for URLs, e.g. "two-sum" (for LeetCode problems it is the LeetCode slug)
 * @param leetcodeNumber LeetCode problem number, or 0 for problems that are not from LeetCode
 * @param exampleInput   input map for {@link Problem#run(Map)}; a UI can use it to pre-fill the form
 * @param exampleOutput  expected result for {@link #exampleInput()}; used by the automatic example test
 */
public record ProblemInfo(
        String slug,
        int leetcodeNumber,
        String title,
        Difficulty difficulty,
        List<Topic> topics,
        String description,
        String timeComplexity,
        String spaceComplexity,
        Map<String, Object> exampleInput,
        Object exampleOutput
) {

    public ProblemInfo {
        topics = List.copyOf(topics);
        exampleInput = Collections.unmodifiableMap(new LinkedHashMap<>(exampleInput));
    }

    public static Builder of(String slug, int leetcodeNumber, String title, Difficulty difficulty) {
        return new Builder(slug, leetcodeNumber, title, difficulty);
    }

    /** Builder so problem classes read clearly instead of passing ten positional arguments. */
    public static final class Builder {
        private final String slug;
        private final int leetcodeNumber;
        private final String title;
        private final Difficulty difficulty;
        private List<Topic> topics = List.of();
        private String description = "";
        private String timeComplexity = "";
        private String spaceComplexity = "";
        private Map<String, Object> exampleInput = Map.of();
        private Object exampleOutput;

        private Builder(String slug, int leetcodeNumber, String title, Difficulty difficulty) {
            this.slug = slug;
            this.leetcodeNumber = leetcodeNumber;
            this.title = title;
            this.difficulty = difficulty;
        }

        public Builder topics(Topic... topics) {
            this.topics = List.of(topics);
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder complexity(String time, String space) {
            this.timeComplexity = time;
            this.spaceComplexity = space;
            return this;
        }

        public Builder example(Map<String, Object> input, Object output) {
            this.exampleInput = input;
            this.exampleOutput = output;
            return this;
        }

        public ProblemInfo build() {
            return new ProblemInfo(slug, leetcodeNumber, title, difficulty, topics,
                    description, timeComplexity, spaceComplexity, exampleInput, exampleOutput);
        }
    }
}
