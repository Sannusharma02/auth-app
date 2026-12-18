package com.example.auth.auth_app_java.dsa.controllers;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.DsaService;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.RunResult;
import com.example.auth.auth_app_java.dsa.core.Topic;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/dsa")
public class DsaController {

    private final DsaService dsaService;

    public DsaController(DsaService dsaService) {
        this.dsaService = dsaService;
    }

    // GET /api/v1/dsa/problems?topic=ARRAYS&difficulty=EASY   (both filters optional)
    @GetMapping("/problems")
    public List<ProblemInfo> list(
            @RequestParam(value = "topic", required = false) Topic topic,
            @RequestParam(value = "difficulty", required = false) Difficulty difficulty) {
        return dsaService.list(topic, difficulty);
    }

    // GET /api/v1/dsa/problems/two-sum
    @GetMapping("/problems/{slug}")
    public ProblemInfo get(@PathVariable("slug") String slug) {
        return dsaService.get(slug);
    }

    // POST /api/v1/dsa/problems/two-sum/run   (empty body runs the example)
    @PostMapping("/problems/{slug}/run")
    public RunResult run(
            @PathVariable("slug") String slug,
            @RequestBody(required = false) Map<String, Object> input) {
        return dsaService.run(slug, input);
    }
}