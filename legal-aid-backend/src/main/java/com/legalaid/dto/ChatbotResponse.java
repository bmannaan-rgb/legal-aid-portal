package com.legalaid.dto;

import java.util.List;

/**
 * Response payload returned by POST /api/chatbot/message.
 */
public class ChatbotResponse {

    private String reply;
    private String topic;
    private String disclaimer;
    private List<String> suggestedQuestions;
    private String relatedPage;
    private String officialSourceUrl;

    public ChatbotResponse() {
    }

    public ChatbotResponse(
            String reply,
            String topic,
            String disclaimer,
            List<String> suggestedQuestions,
            String relatedPage,
            String officialSourceUrl) {
        this.reply = reply;
        this.topic = topic;
        this.disclaimer = disclaimer;
        this.suggestedQuestions = suggestedQuestions;
        this.relatedPage = relatedPage;
        this.officialSourceUrl = officialSourceUrl;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }

    public List<String> getSuggestedQuestions() {
        return suggestedQuestions;
    }

    public void setSuggestedQuestions(List<String> suggestedQuestions) {
        this.suggestedQuestions = suggestedQuestions;
    }

    public String getRelatedPage() {
        return relatedPage;
    }

    public void setRelatedPage(String relatedPage) {
        this.relatedPage = relatedPage;
    }

    public String getOfficialSourceUrl() {
        return officialSourceUrl;
    }

    public void setOfficialSourceUrl(String officialSourceUrl) {
        this.officialSourceUrl = officialSourceUrl;
    }
}
