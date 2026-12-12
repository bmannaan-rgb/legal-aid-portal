package com.legalaid.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request payload accepted by POST /api/chatbot/message.
 */
public class ChatbotRequest {

    @NotBlank(message = "Message must not be empty.")
    @Size(max = 500, message = "Message must not exceed 500 characters.")
    private String message;

    public ChatbotRequest() {
    }

    public ChatbotRequest(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
