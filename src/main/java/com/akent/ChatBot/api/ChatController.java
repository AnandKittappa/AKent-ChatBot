/*
 * Copyright (c) 2026 Anand, AKent. All rights reserved.
 * This code is provided as-is without any warranty or guarantee.
 */

package com.akent.ChatBot.api;

import com.akent.ChatBot.enums.ChatProvider;
import com.akent.ChatBot.service.ChatClientProviderService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for chat operations supporting multiple AI providers.
 */
@RestController
public class ChatController {

    private final ChatClientProviderService chatClientProviderService;

    public ChatController(ChatClientProviderService chatClientProviderService) {
        this.chatClientProviderService = chatClientProviderService;
    }

    /**
     * Generate a response from the AI chat provider based on user preference.
     *
     * @param prompt The user's input prompt
     * @param provider The preferred AI provider (openai, gemini). Defaults to openai.
     * @return The generated response from the selected AI provider
     */
    @GetMapping("/api/chat")
    public String generateResponse(
            @RequestParam(defaultValue = "Tell me a joke") String prompt,
            @RequestParam(defaultValue = "openai") String provider) {

        ChatClient chatClient = chatClientProviderService.getChatClient(provider);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    /**
     * Get information about available chat providers.
     *
     * @return JSON string with available providers
     */
    @GetMapping("/api/chat/providers")
    public String getAvailableProviders() {
        StringBuilder providers = new StringBuilder("{\"providers\": [");

        ChatProvider[] values = ChatProvider.values();
        for (int i = 0; i < values.length; i++) {
            ChatProvider provider = values[i];
            providers.append("{\"code\":\"").append(provider.getCode())
                    .append("\",\"displayName\":\"").append(provider.getDisplayName())
                    .append("\"}");
            if (i < values.length - 1) {
                providers.append(",");
            }
        }

        providers.append("]}");
        return providers.toString();
    }
}
