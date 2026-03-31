package com.chatbot.rulebot.service;

import com.chatbot.rulebot.model.Intent;
import com.chatbot.rulebot.model.IntentResponse;
import com.chatbot.rulebot.util.TextUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;  // ✅ changed from javax → jakarta

import java.io.InputStream;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class RuleEngineService {
    private List<Intent> intents = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();
    private final Random random = new Random();

    @PostConstruct
    public void init() {
        try (InputStream is = getClass().getResourceAsStream("/intents.json")) {
            if (is == null) {
                System.err.println("⚠️ intents.json not found!");
                return;
            }

            List<Intent> loaded = mapper.readValue(is, new TypeReference<>() {});
            intents = loaded.stream()
                    .sorted(Comparator.comparingInt(Intent::getPriority).reversed())
                    .collect(Collectors.toList());

            System.out.println("✅ Loaded " + intents.size() + " intents successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public IntentResponse match(String sessionId, String message) {
        String text = TextUtils.normalize(message);

        // 🔹 First: Try regex match
        for (Intent intent : intents) {
            if (intent.getRegex() != null && !intent.getRegex().isBlank()) {
                Pattern p = Pattern.compile(intent.getRegex(), Pattern.CASE_INSENSITIVE);
                if (p.matcher(message).find()) return randomResponse(intent);
            }
        }

        // 🔹 Second: Keyword matching
        Intent best = null;
        int bestCount = 0;
        for (Intent intent : intents) {
            if (intent.getKeywords() == null) continue;
            int count = 0;
            for (String kw : intent.getKeywords()) {
                if (text.contains(TextUtils.normalize(kw))) count++;
            }
            if (count > bestCount) {
                bestCount = count;
                best = intent;
            }
        }

        // 🔹 Return the best match or fallback
        if (best != null && bestCount > 0) return randomResponse(best);

        return new IntentResponse(
                "Sorry, I didn't understand that. Try asking about hours, contact, or password reset.",
                "fallback"
        );
    }

    private IntentResponse randomResponse(Intent intent) {
        List<String> resp = intent.getResponses();
        String r = resp.get(random.nextInt(resp.size()));
        return new IntentResponse(r, intent.getId());
    }
}
