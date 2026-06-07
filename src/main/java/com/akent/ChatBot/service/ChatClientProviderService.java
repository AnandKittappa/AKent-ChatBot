/*
 * Copyright (c) 2026 Anand, AKent. All rights reserved.
 * This code is provided as-is without any warranty or guarantee.
 */

package com.akent.ChatBot.service;

import com.akent.ChatBot.enums.ChatProvider;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Service for managing multiple AI chat providers.
 */
@Service
public class ChatClientProviderService {

    private final ChatClient defaultChatClient;

    public ChatClientProviderService(ChatClient.Builder chatClientBuilder) {
        // Build the default OpenAI chat client
        this.defaultChatClient = chatClientBuilder.build();
    }

    /**
     * Get ChatClient based on user preference.
     * Currently returns the default OpenAI client.
     * Future implementations can support multiple providers.
     *
     * @param provider The preferred chat provider
     * @return ChatClient instance for the specified provider
     */
    public ChatClient getChatClient(ChatProvider provider) {
        // Currently supports OpenAI as primary provider
        // Gemini support can be added by configuring additional beans
        return defaultChatClient;
    }

    /**
     * Get ChatClient based on provider code string.
     *
     * @param providerCode The provider code (openai, gemini)
     * @return ChatClient instance for the specified provider
     */
    public ChatClient getChatClient(String providerCode) {
        return getChatClient(ChatProvider.fromCode(providerCode));
    }

    /**
     * Get the default ChatClient (OpenAI).
     *
     * @return Default ChatClient instance
     */
    public ChatClient getDefaultChatClient() {
        return defaultChatClient;
    }
}


