/*
 * Copyright (c) 2026 Anand, AKent. All rights reserved.
 * This code is provided as-is without any warranty or guarantee.
 */

# ChatBot API - Google Gemini Support

## Overview
This ChatBot application now supports multiple AI providers:
- **OpenAI** (GPT-4o) - Default provider
- **Google Gemini** (via Vertex AI)

Users can specify their preferred AI provider when making requests.

## Prerequisites

### For OpenAI
- OpenAI API key
- Already configured in `application.properties`

### For Google Gemini
- Google Cloud Project with Vertex AI enabled
- Service account credentials (JSON file)
- Project ID and location set in `application.properties`

## Configuration

### application.properties

```properties
# OpenAI Configuration
spring.ai.openai.api-key=YOUR_OPENAI_API_KEY
spring.ai.openai.chat.options.model=gpt-4o

# Google Gemini Configuration
spring.ai.vertexai.project-id=YOUR_GCP_PROJECT_ID
spring.ai.vertexai.location=us-central1
spring.ai.vertexai.gemini.chat.options.model=gemini-pro
```

## API Endpoints

### 1. Generate Chat Response
**Endpoint:** `GET /api/chat`

**Parameters:**
- `prompt` (optional): The user prompt. Default: "Tell me a joke"
- `provider` (optional): AI provider to use. Default: "openai"
  - Valid values: `openai`, `gemini`

**Examples:**

Using OpenAI (default):
```
GET /api/chat?prompt=What%20is%20the%20capital%20of%20France?
```

Using Google Gemini:
```
GET /api/chat?prompt=What%20is%20the%20capital%20of%20France?&provider=gemini
```

Using custom prompt with OpenAI:
```
GET /api/chat?prompt=Explain%20quantum%20computing&provider=openai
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
    }
  ]
}
```

## Usage Examples

### cURL Examples

1. Using default OpenAI provider:
```bash
curl "http://localhost:8080/api/chat?prompt=Hello%20world"
```

2. Using Google Gemini:
```bash
curl "http://localhost:8080/api/chat?prompt=Hello%20world&provider=gemini"
```

3. Get available providers:
```bash
curl "http://localhost:8080/api/chat/providers"
```

### JavaScript/Fetch Examples

```javascript
// Using OpenAI (default)
fetch('/api/chat?prompt=What%20is%20AI?')
  .then(response => response.text())
  .then(data => console.log(data));

// Using Google Gemini
fetch('/api/chat?prompt=What%20is%20AI?&provider=gemini')
  .then(response => response.text())
  .then(data => console.log(data));

// Get available providers
fetch('/api/chat/providers')
  .then(response => response.json())
  .then(data => console.log(data));
```

## Setting Up Google Gemini (Vertex AI)

1. **Enable Vertex AI in Google Cloud Console:**
   - Go to Google Cloud Console
   - Enable the Vertex AI API

2. **Create a Service Account:**
   - Go to IAM & Admin > Service Accounts
   - Create a new service account
   - Grant it the "Vertex AI User" role

3. **Create and Download JSON Key:**
   - In the service account, go to Keys
   - Create a new JSON key
   - Download and save it

4. **Set Environment Variable (on your machine):**
   ```bash
   export GOOGLE_APPLICATION_CREDENTIALS="/path/to/your/service-account-key.json"
   ```

   Or configure in your IDE/deployment environment as needed.

5. **Update application.properties:**
   ```properties
   spring.ai.vertexai.project-id=your-project-id
   spring.ai.vertexai.location=us-central1
   ```

## Architecture

- **ChatProvider Enum**: Defines available AI providers
- **ChatClientProviderService**: Manages and provides ChatClient instances based on user preference
- **ChatController**: REST endpoints that accept provider preference
- **ChatClientConfiguration**: Spring configuration for initializing chat clients

## Error Handling

- If an invalid provider is specified, the application defaults to OpenAI
- Ensure API keys are properly configured for the selected provider
- Check that service account credentials are accessible for Google Gemini

## Future Enhancements

- Add support for more AI providers (Anthropic Claude, etc.)
- User preferences stored in database
- Provider-specific configuration options
- Response times comparison between providers
- Cost tracking per provider

