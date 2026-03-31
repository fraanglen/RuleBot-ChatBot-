package com.chatbot.rulebot.model;

public class IntentResponse {
    private String reply;
    private String intentId;

    public IntentResponse() {}
    public IntentResponse(String reply, String intentId) {
        this.reply = reply;
        this.intentId = intentId;
    }

    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }
    public String getIntentId() { return intentId; }
    public void setIntentId(String intentId) { this.intentId = intentId; }
}
