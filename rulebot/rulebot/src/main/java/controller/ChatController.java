package com.chatbot.rulebot.controller;

import com.chatbot.rulebot.model.IntentResponse;
import com.chatbot.rulebot.service.RuleEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") // allows access from browser or frontend
public class ChatController {

    @Autowired
    private RuleEngineService ruleEngineService;

    @PostMapping
    public IntentResponse chat(@RequestParam String sessionId, @RequestParam String message) {
        return ruleEngineService.match(sessionId, message);
    }
}
