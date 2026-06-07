# 🤖 ChatBot - Multi-Provider AI Application

A Spring Boot ChatBot application with support for **multiple AI providers** including OpenAI, Google Gemini, and Anthropic Claude. Users can select their preferred AI provider for each request.

## ✨ Features

- 🔄 **Multi-Provider Support**: OpenAI, Google Gemini, Anthropic Claude
- 👤 **User Preference Selection**: Choose provider per request
- 🌐 **Web UI**: Interactive testing interface at `/index.html`
- 📱 **REST API**: Clean endpoints for integration
- 🔐 **Secure**: Environment variable support for API keys
- 🐳 **Docker Ready**: Dockerfile and docker-compose included
- 📚 **Well Documented**: Comprehensive guides and examples

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Gradle 7.0+
- OpenAI API key (at minimum)

### Installation & Running

```bash
# Clone/navigate to project
cd /Users/anandkittappa/Downloads/ChatBot

# Build the project
./gradlew clean build

# Run the application
./gradlew bootRun

# Application will be available at http://localhost:8080
```

### First Test

1. **Web UI**: Open http://localhost:8080/index.html
2. **API Test**:
   ```bash
   curl "http://localhost:8080/api/chat?prompt=Hello"
   ```
3. **Get Providers**:
   ```bash
   curl "http://localhost:8080/api/chat/providers"
   ```

## 📖 Documentation

| Document | Purpose |
|----------|---------|
| **QUICKSTART.md** | Get started in 5 minutes |
| **MULTI_PROVIDER_SETUP.md** | Comprehensive setup guide |
| **IMPLEMENTATION_SUMMARY.md** | Architecture and what was built |
| **GEMINI_SETUP.md** | Gemini-specific setup |

## 🔧 Configuration

### Option 1: application.properties (Development)

Edit `src/main/resources/application.properties`:

```properties
# OpenAI
spring.ai.openai.api-key=sk-your-key-here
spring.ai.openai.chat.options.model=gpt-4o

# Google Gemini
spring.ai.google.gemini.api-key=your-key-here

# Anthropic Claude
spring.ai.anthropic.api-key=your-key-here
```

### Option 2: Environment Variables (Production)

```bash
export SPRING_AI_OPENAI_API_KEY=sk-your-key-here
export SPRING_AI_GOOGLE_GEMINI_API_KEY=your-key-here
export SPRING_AI_ANTHROPIC_API_KEY=your-key-here
```

### Option 3: .env File (Development with Docker)

Copy `.env.example` to `.env` and fill in your keys:

```bash
cp .env.example .env
# Edit .env with your API keys
```

## 📡 API Endpoints

### Chat with Provider Selection

```
GET /api/chat?prompt=<message>&provider=<provider>
```

**Parameters:**
- `prompt` (optional): User message. Default: "Tell me a joke"
- `provider` (optional): Provider to use. Options: `openai`, `gemini`, `anthropic`

**Examples:**

```bash
# Using OpenAI (default)
curl "http://localhost:8080/api/chat?prompt=What%20is%20AI?"

# Using Gemini
curl "http://localhost:8080/api/chat?prompt=What%20is%20AI?&provider=gemini"

# Using Claude
curl "http://localhost:8080/api/chat?prompt=What%20is%20AI?&provider=anthropic"
```

### Get Available Providers

```
GET /api/chat/providers
```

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

## 🌐 Web UI

Interactive testing interface available at: `http://localhost:8080/index.html`

Features:
- 🎨 Beautiful gradient interface
- 📝 Test different providers
- 💾 Save prompts to localStorage
- ⚡ Real-time responses
- 📱 Responsive design

## 🐳 Docker Deployment

### Build and Run

```bash
# Build image
docker build -t chatbot:latest .

# Run container
docker run -p 8080:8080 \
  -e SPRING_AI_OPENAI_API_KEY=sk-your-key \
  chatbot:latest

# Or use docker-compose
docker-compose up -d
```

### Environment Variables for Docker

Set via docker-compose or docker run:

```bash
-e OPENAI_API_KEY=sk-your-key
-e GEMINI_API_KEY=your-key
-e ANTHROPIC_API_KEY=your-key
```

## 🏗️ Project Structure

```
ChatBot/
├── src/main/java/com/akent/ChatBot/
│   ├── ChatBotApplication.java          # Main app
│   ├── api/
│   │   └── ChatController.java          # REST endpoints
│   ├── config/
│   │   └── ChatClientConfiguration.java # Spring config
│   ├── enums/
│   │   └── ChatProvider.java            # Provider enum
│   └── service/
│       └── ChatClientProviderService.java # Provider logic
├── src/main/resources/
│   ├── application.properties            # Configuration
│   └── static/index.html                 # Web UI
├── build.gradle                         # Dependencies
├── Dockerfile                           # Docker image
├── docker-compose.yml                   # Docker compose
├── MULTI_PROVIDER_SETUP.md              # Setup guide
├── QUICKSTART.md                        # Quick start
└── README.md                            # This file
```

## 🔑 Getting API Keys

### OpenAI
1. Go to https://platform.openai.com/api-keys
2. Click "Create new secret key"
3. Copy the key
4. Add to configuration

### Google Gemini
1. Go to https://makersuite.google.com/app/apikey
2. Click "Create API Key"
3. Copy the key
4. Add to configuration

### Anthropic Claude
1. Go to https://console.anthropic.com/
2. Create an API key
3. Copy the key
4. Add to configuration

## 🧪 Testing

### Manual Testing

```bash
# Test default provider
curl "http://localhost:8080/api/chat?prompt=Hello%20world"

# Test specific provider
curl "http://localhost:8080/api/chat?prompt=Hello&provider=gemini"

# Get providers
curl "http://localhost:8080/api/chat/providers"
```

### Using Test Script

```bash
chmod +x test-chatbot.sh
./test-chatbot.sh
```

### JavaScript/Fetch

```javascript
// Test with JavaScript
const response = await fetch('/api/chat?prompt=Hello&provider=gemini');
const data = await response.text();
console.log(data);
```

## 🔒 Security Best Practices

⚠️ **Important:**

- ❌ Never commit API keys to version control
- ✅ Use environment variables for secrets
- ✅ Use `.env` files locally (add to `.gitignore`)
- ✅ Implement API rate limiting
- ✅ Monitor API usage and costs
- ✅ Rotate API keys regularly

### .gitignore

```
.env
*.log
build/
*.jar
.gradle/
.idea/
*.iml
```

## 📊 Architecture

```
┌─────────────────┐
│   Web UI / API  │
│   Clients       │
└────────┬────────┘
         │
    ┌────▼─────────────────┐
    │  ChatController       │
    │  /api/chat            │
    │  /api/chat/providers  │
    └────┬──────────────────┘
         │
    ┌────▼────────────────────────────┐
    │ ChatClientProviderService        │
    │ - Manages chat clients           │
    │ - Routes to selected provider    │
    └────┬──────────────────────────────┘
         │
    ┌────┴──────────────┬──────────────┬───────────────┐
    │                   │              │               │
    ▼                   ▼              ▼               ▼
  OpenAI            Gemini          Claude        Others
  Client            Client          Client       (Extensible)
    │                   │              │               │
    └───────────────────┴──────────────┴───────────────┘
              │
              ▼
         Response
```

## 🚀 Production Deployment

### Using Docker Compose

```bash
# Create .env file with production keys
cp .env.example .env
# Edit .env with your production API keys

# Deploy
docker-compose up -d

# Monitor
docker-compose logs -f
```

### Using Kubernetes

```bash
# Create configmap
kubectl create configmap chatbot-config --from-file=application.properties

# Create secret
kubectl create secret generic chatbot-secrets \
  --from-literal=OPENAI_API_KEY=sk-... \
  --from-literal=GEMINI_API_KEY=... \
  --from-literal=ANTHROPIC_API_KEY=...

# Deploy
kubectl apply -f deployme kubectl apply -f deployment.yaml
```

## 📈 Monitoring

### Health Check Endpoint

```bash
curl "http://localhost:8080/api/chat/providers"
```

### Docker Health Check

Built-in health check that monitors `/api/chat/providers` endpoint.

### Logging

Configure logging in `application.properties`:

```properties
logging.level.root=INFO
logging.level.com.akent=DEBUG
```

## 🐛 Troubleshooting

### Problem: "API key not found"
**Solution:** Check `application.properties` or environment variables

### Problem: "Invalid provider"
**Solution:** Defaults to OpenAI. Check provider code spelling

### Problem: Port 8080 already in use
**Solution:** Change port:
```bash
java -jar build/libs/ChatBot-0.0.1-SNAPSHOT.jar --server.port=8081
```

### Problem: Build fails
**Solution:** 
```bash
./gradlew clean
./gradlew build
```

## 📝 Copyright

© 2026 Anand, AKent. All rights reserved.

This code is provided as-is without any warranty or guarantee.

## 🤝 Contributing

Feel free to enhance this application:
- Add new AI providers
- Improve UI
- Add caching
- Implement rate limiting
- Add authentication

## 📚 Additional Resources

- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [OpenAI API](https://platform.openai.com/docs)
- [Google Gemini API](https://ai.google.dev/)
- [Anthropic Claude API](https://docs.anthropic.com/)

## 📞 Support

Refer to the included documentation files for detailed information:
- QUICKSTART.md - Start here
- MULTI_PROVIDER_SETUP.md - Complete guide
- IMPLEMENTATION_SUMMARY.md - Architecture details

---

**Happy Chatting!** 🚀

