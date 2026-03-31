package com.chatbot.rulebot.model;

import java.util.List;

public class Intent {
    private String id;
    private List<String> keywords;
    private String regex;
    private List<String> responses;
    private int priority = 0;

    public Intent() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<String> getKeywords() { return keywords; }
    public void setKeywords(List<String> keywords) { this.keywords = keywords; }

    public String getRegex() { return regex; }
    public void setRegex(String regex) { this.regex = regex; }

    public List<String> getResponses() { return responses; }
    public void setResponses(List<String> responses) { this.responses = responses; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
}
