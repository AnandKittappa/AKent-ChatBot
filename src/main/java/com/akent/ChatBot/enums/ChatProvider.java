/*
 * Copyright (c) 2026 Anand, AKent. All rights reserved.
 * This code is provided as-is without any warranty or guarantee.
 */

package com.akent.ChatBot.enums;

/**
 * Enumeration for supported AI chat providers.
 */
public enum ChatProvider {
    OPENAI("openai", "OpenAI GPT"),
    GEMINI("gemini", "Google Gemini");

    private final String code;
    private final String displayName;

    ChatProvider(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public String getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Get ChatProvider from code string.
     * Defaults to OpenAI if provider is not found.
     */
    public static ChatProvider fromCode(String code) {
        if (code == null || code.isEmpty()) {
            return OPENAI;
        }
        for (ChatProvider provider : ChatProvider.values()) {
            if (provider.code.equalsIgnoreCase(code)) {
                return provider;
            }
        }
        return OPENAI; // Default provider
    }
}

