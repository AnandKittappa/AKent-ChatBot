/*
 * Copyright (c) 2026 Anand, AKent. All rights reserved.
 * This code is provided as-is without any warranty or guarantee.
 */

# QUICK START GUIDE - Google Gemini & Multi-Provider Support

## What's New ✨

Your ChatBot now supports **multiple AI providers** with user preference selection:

### Supported Providers:
- ✅ **OpenAI (GPT-4o)** - Default, already configured
- 🔷 **Google Gemini** - Ready to add
- 🤖 **Anthropic Claude** - Ready to add

## Architecture Overview

The application now includes:
```
ChatBot/
├── enums/ChatProvider.java          ← Defines available providers
├── service/ChatClientProviderService.java  ← Routes to correct provider
├── config/ChatClientConfiguration.java     ← Bean initialization
├── api/ChatController.java          ← Accepts user preference
└── resources/
    ├── application.properties       ← API configurations
    └── static/index.html            ← Web UI for testing
```

## Getting Started

### 1. Build the Project
```bash
cd /Users/anandkittappa/Downloads/ChatBot
./gradlew clean build
```

### 2. Run the Application
```bash
./gradlew bootRun
```

### 3. Test the API

#### Option A: Using the Web Interface
Open your browser and go to:
```
http://localhost:8080/index.html
```

#### Option B: Using cURL
```bash
# Default OpenAI provider
curl "http://localhost:8080/api/chat?prompt=Hello"

# Using Gemini
curl "http://localhost:8080/api/chat?prompt=Hello&provider=gemini"

# Get providers
curl "http://localhost:8080/api/chat/providers"
```

#### Option C: Using Browser Console
```javascript
// Simple request
fetch('/api/chat?prompt=What%20is%20AI?')
  .then(r => r.text())
  .then(console.log);

// With provider selection
fetch('/api/chat?prompt=What%20is%20AI?&provider=gemini')
  .then(r => r.text())
  .then(console.log);
```

## Adding Google Gemini Support

### Step 1: Get Gemini API Key
Visit: https://makersuite.google.com/app/apikey

### Step 2: Update application.properties
Add to `/Users/anandkittappa/Downloads/ChatBot/src/main/resources/application.properties`:
```properties
# Google Gemini Configuration
spring.ai.google.gemini.api-key=YOUR_GEMINI_API_KEY
```

### Step 3: Rebuild and Test
```bash
./gradlew clean build
./gradlew bootRun
```

Then test:
```bash
curl "http://localhost:8080/api/chat?prompt=Hello&provider=gemini"
```

## API Endpoints Reference

### 1. Chat with Provider Selection
```
GET /api/chat?prompt=<message>&provider=<provider>
```
- `prompt`: Your message (URL encoded)
- `provider`: `openai` (default) | `gemini` | `anthropic`

**Example:**
```
GET /api/chat?prompt=Explain%20quantum%20computing&provider=openai
```

### 2. List Available Providers
```
GET /api/chat/providers
```

**Response:**
```json
{
  "providers": [
    {"code": "openai", "displayName": "OpenAI GPT"},
    {"code": "gemini", "displayName": "Google Gemini"},
    {"code": "anthropic", "displayName": "Anthropic Claude"}
  ]
}
```

## Files Created/Modified

### New Files:
- ✅ `src/main/java/com/akent/ChatBot/enums/ChatProvider.java`
- ✅ `src/main/java/com/akent/ChatBot/service/ChatClientProviderService.java`
- ✅ `src/main/java/com/akent/ChatBot/config/ChatClientConfiguration.java`
- ✅ `src/main/resources/static/index.html` (Web UI)
- ✅ `MULTI_PROVIDER_SETUP.md` (Detailed guide)

### Modified Files:
- ⚠️ `build.gradle` (Added Anthropic dependency)
- ⚠️ `src/main/java/com/akent/ChatBot/api/ChatController.java`
- ⚠️ `src/main/resources/application.properties`

## Key Features

✨ **User Preference Support**
- Users specify preferred provider in each request
- Invalid providers default to OpenAI
- Extensible for future providers

🔧 **Easy Provider Addition**
- Add new provider to enum
- Implement in service
- Update properties file

🌐 **Web Testing UI**
- Beautiful interface at `/index.html`
- Test different providers
- Save prompts locally

📚 **Comprehensive Documentation**
- API endpoint references
- Architecture overview
- Setup guides for each provider

## Troubleshooting

### "Method not found" errors
```bash
./gradlew clean build
```

### API key not recognized
- Check `application.properties` for typos
- Ensure API key is valid
- Set environment variables if needed

### Wrong response from provider
- Verify provider parameter is correct
- Check internet connectivity
- Ensure API key is valid

## Next Steps

1. ✅ Add Google Gemini API key to `application.properties`
2. ✅ Test with `http://localhost:8080/index.html`
3. ✅ Update other providers (Claude, etc.)
4. ✅ Deploy to production

## Support

### Documentation Files:
- `MULTI_PROVIDER_SETUP.md` - Complete setup guide
- `GEMINI_SETUP.md` - Legacy Gemini guide (reference)
- `HELP.md` - Original project help

### API Testing:
- Use `/index.html` for interactive testing
- Use cURL scripts for automation
- Check server logs for errors

## Environment Variables (Secure Alternative)

Instead of hardcoding API keys, use environment variables:

```bash
export SPRING_AI_OPENAI_API_KEY=your_key
export SPRING_AI_GOOGLE_GEMINI_API_KEY=your_key
```

Then in `application.properties`:
```properties
spring.ai.openai.api-key=${SPRING_AI_OPENAI_API_KEY}
spring.ai.google.gemini.api-key=${SPRING_AI_GOOGLE_GEMINI_API_KEY}
```

## Questions?

Refer to:
1. `MULTI_PROVIDER_SETUP.md` for detailed setup
2. Web UI at `/index.html` for interactive testing
3. Source code comments for implementation details

