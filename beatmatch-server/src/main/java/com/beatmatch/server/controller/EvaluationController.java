package com.beatmatch.server.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.beatmatch.server.classes.EvaluationResult;
import com.beatmatch.server.classes.SessionRequest;
import com.beatmatch.server.service.SyncEvaluator;

@RestController
public class EvaluationController {

    private final SyncEvaluator syncEvaluator = new SyncEvaluator();
    
    @PostMapping("/api/evaluate")
    public EvaluationResult evaluateSession(@RequestBody SessionRequest sessionRequest) {
        return syncEvaluator.EvaluateAttempt(sessionRequest);

    }
}

