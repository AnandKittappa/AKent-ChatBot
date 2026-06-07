# ChatBot API - Multi-Provider Support

## Overview
This ChatBot application now supports multiple AI chat providers with user preference selection:
- **OpenAI** (GPT-4o) - Primary provider
- **Google Gemini** - Secondary provider (Anthropic Claude as alternative)
- **Extensible architecture** for adding more providers

Users can specify their preferred AI provider when making requests.

## Prerequisites

### For OpenAI (Configured)
- OpenAI API key ✓
- Already configured and ready to use

### For Google Gemini
- Google Cloud Project with Gemini API enabled
- API key for Gemini
- Update `application.properties` with credentials

### For Anthropic Claude
- Anthropic API key
- Update `application.properties` with credentials

## Configuration

### application.properties

```properties
# OpenAI Configuration (Default)
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
spring.ai.openai.chat.options.model=gpt-4o

# Google Gemini Configuration (Optional)
spring.ai.google.gemini.api-key=YOUR_GEMINI_API_KEY

# Anthropic Configuration (Optional)
spring.ai.anthropic.api-key=YOUR_ANTHROPIC_API_KEY
```

## API Endpoints

### 1. Generate Chat Response with Provider Selection
**Endpoint:** `GET /api/chat`

**Parameters:**
- `prompt` (optional): The user prompt. Default: "Tell me a joke"
- `provider` (optional): AI provider to use. Default: "openai"
  - Valid values: `openai`, `gemini`, `anthropic`

**Examples:**

Using OpenAI (default):
```
GET /api/chat?prompt=What%20is%20the%20capital%20of%20France?
```

Using Google Gemini:
```
GET /api/chat?prompt=What%20is%20the%20capital%20of%20France?&provider=gemini
```

Using Anthropic Claude:
```
GET /api/chat?prompt=What%20is%20the%20capital%20of%20France?&provider=anthropic
```

Custom prompt with provider:
```
GET /api/chat?prompt=Explain%20quantum%20computing&provider=gemini
```

### 2. Get Available Providers
**Endpoint:** `GET /api/chat/providers`

**Response:**
```json
{
  "providers": [
    {
      "code": "openai",
      "displayName": "OpenAI GPT"
    },
    {
      "code": "gemini",
      "displayName": "Google Gemini"
    },
    {
      "code": "anthropic",
      "displayName": "Anthropic Claude"
    }
  ]
}
```

## Usage Examples

### cURL Examples

1. **Using default OpenAI:**
```bash
curl "http://localhost:8080/api/chat?prompt=Hello%20world"
```

2. **Using Google Gemini:**
```bash
curl "http://localhost:8080/api/chat?prompt=Hello%20world&provider=gemini"
```

3. **Using Anthropic Claude:**
```bash
curl "http://localhost:8080/api/chat?prompt=Hello%20world&provider=anthropic"
```

4. **Get available providers:**
```bash
curl "http://localhost:8080/api/chat/providers"
```

### JavaScript/Fetch Examples

```javascript
// Using default provider (OpenAI)
async function chat(prompt) {
  const response = await fetch(`/api/chat?prompt=${encodeURIComponent(prompt)}`);
  const data = await response.text();
  console.log('Response:', data);
}

// Using specific provider
async function chatWithProvider(prompt, provider) {
  const response = await fetch(
    `/api/chat?prompt=${encodeURIComponent(prompt)}&provider=${provider}`
  );
  const data = await response.text();
  console.log(`Response from ${provider}:`, data);
}

// Get available providers
async function getProviders() {
  const response = await fetch('/api/chat/providers');
  const data = await response.json();
  console.log('Available providers:', data.providers);
}

// Usage
chat('What is AI?');
chatWithProvider('What is AI?', 'gemini');
getProviders();
```

## Architecture

### Components:

1. **ChatProvider Enum** (`com.akent.ChatBot.enums.ChatProvider`)
   - Defines available AI providers
   - Provides provider lookup by code

2. **ChatClientProviderService** (`com.akent.ChatBot.service.ChatClientProviderService`)
   - Manages chat client instances
   - Routes requests to appropriate provider
   - Handles provider selection logic

3. **ChatController** (`com.akent.ChatBot.api.ChatController`)
   - REST endpoints for chat operations
   - Accepts provider preference from users
   - Provides provider information endpoint

4. **ChatClientConfiguration** (`com.akent.ChatBot.config.ChatClientConfiguration`)
   - Spring configuration for chat clients
   - Bean initialization

### Project Structure:
```
src/main/java/com/akent/ChatBot/
├── ChatBotApplication.java       (Main application class)
├── api/
│   └── ChatController.java        (REST endpoints)
├── config/
│   └── ChatClientConfiguration.java
├── enums/
│   └── ChatProvider.java          (Provider enumeration)
└── service/
    └── ChatClientProviderService.java (Provider management)
```

## Setting Up Google Gemini

### Option 1: Using Gemini API directly
1. Go to [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Create an API key
3. Add to `application.properties`:
```properties
spring.ai.google.gemini.api-key=YOUR_API_KEY
```

### Option 2: Using Vertex AI
1. Enable Vertex AI in Google Cloud Console
2. Create a service account with Vertex AI permissions
3. Download JSON key and set environment variable:
```bash
export GOOGLE_APPLICATION_CREDENTIALS="/path/to/service-account-key.json"
```

## Default Behavior

- If an invalid provider is specified, the application defaults to **OpenAI**
- If a provider's API key is not configured, requests will fail
- The application requires at least one provider to be configured

## Adding a New Provider

To add a new AI provider (e.g., Hugging Face, Azure OpenAI):

1. **Update ChatProvider Enum:**
```java
public enum ChatProvider {
    OPENAI("openai", "OpenAI GPT"),
    GEMINI("gemini", "Google Gemini"),
    NEW_PROVIDER("new_provider", "New Provider Name");
    // ...
}
```

2. **Update ChatClientProviderService:**
```java
public ChatClient getChatClient(ChatProvider provider) {
    switch (provider) {
        case NEW_PROVIDER:
            return newProviderChatClient;
        // ... other cases
    }
}
```

3. **Add dependency** to `build.gradle`:
```groovy
implementation 'org.springframework.ai:spring-ai-starter-model-xxx'
```

4. **Configure** in `application.properties`

## Error Handling

- **Invalid Provider**: Defaults to OpenAI
- **Missing API Key**: Check `application.properties`
- **API Rate Limit**: Implement retry logic if needed
- **Network Error**: Check connectivity and API endpoint availability

## Performance Considerations

- Response times vary by provider
- OpenAI typically responds fastest
- Gemini has competitive response times
- Cache responses if appropriate for your use case

## Security Best Practices

⚠️ **Important Security Notes:**
- Never commit API keys to version control
- Use environment variables for sensitive data:
```bash
export SPRING_AI_OPENAI_API_KEY=your_key
export SPRING_AI_GOOGLE_GEMINI_API_KEY=your_key
```

- Implement API rate limiting
- Monitor API usage and costs
- Use API key rotation policies

## Troubleshooting

### Provider not responding
- Verify API key is correct
- Check API quota/usage limits
- Ensure internet connectivity

### "Cannot resolve symbol" errors
- Run `./gradlew clean build`
- Check build.gradle dependencies
- Verify Spring AI version compatibility

### Different responses between providers
- Each provider has different capabilities
- Prompt engineering may differ by provider
- Some features are provider-specific

## Future Enhancements

- [ ] User preference persistence (database)
- [ ] Provider-specific configuration options
- [ ] Response time comparison metrics
- [ ] Cost tracking per provider
- [ ] Load balancing across providers
- [ ] Fallback mechanism if primary fails
- [ ] Token usage tracking
- [ ] Response caching layer

