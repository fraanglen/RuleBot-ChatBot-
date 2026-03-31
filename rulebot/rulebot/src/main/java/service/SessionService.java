package com.chatbot.rulebot.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionService {
    private final Map<String, Deque<String>> sessions = new ConcurrentHashMap<>();
    private final int HISTORY_LIMIT = 10;

    public void addMessage(String sessionId, String message) {
        sessions.putIfAbsent(sessionId, new ArrayDeque<>());
        Deque<String> dq = sessions.get(sessionId);
        if (dq.size() >= HISTORY_LIMIT) dq.removeFirst();
        dq.addLast(message);
    }

    public List<String> getHistory(String sessionId) {
        Deque<String> dq = sessions.get(sessionId);
        if (dq == null) return Collections.emptyList();
        return new ArrayList<>(dq);
    }

    public void clear(String sessionId) {
        sessions.remove(sessionId);
    }
}
