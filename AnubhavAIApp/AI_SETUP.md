# AI Setup Guide

## Google Generative AI API Key Setup

To use the "Generate Info" functionality, you need to set up a Google Generative AI API key.

### Steps:

1. **Get API Key:**
   - Go to [Google AI Studio](https://aistudio.google.com/)
   - Sign in with your Google account
   - Create a new API key
   - Copy the API key

2. **Add API Key to AIService:**
   - Open `app/src/main/java/com/example/anubhavaiapp/AIService.kt`
   - Replace `"YOUR_API_KEY_HERE"` with your actual API key:
   ```kotlin
   private val generativeModel = GenerativeModel(
       modelName = "gemini-2.5-flash",
       apiKey = "YOUR_API_KEY_HERE"
   )
   ```

3. **Security Note:**
   - For production apps, consider using environment variables or secure storage
   - Never commit API keys to version control

## Features

✅ **Simple Clean UI** - Minimalist interface focused on AI generation
✅ **Generate Info Button** - One-click AI-powered information generation
✅ **Random Topics** - Generates information about various interesting topics
✅ **Loading States** - Shows progress indicator while generating
✅ **Error Handling** - Graceful error handling with user feedback
✅ **Dialog Display** - Clean dialog interface for displaying AI-generated content

## How It Works

1. The app presents a simple interface with a "Generate Info" button
2. Clicking the button sends a request to Google's Gemini AI
3. The AI randomly selects from various topics and generates educational content
4. The information is displayed in a dialog for the user to read

## Topics Covered

The AI generates information about various topics including:
- Artificial intelligence and machine learning
- Space exploration and astronomy
- Renewable energy and sustainability
- Ancient civilizations and history
- Modern technology innovations
- Nature and wildlife
- Human psychology and behavior
- Future of transportation
- Medical breakthroughs
- Environmental conservation

## Usage

- Open the app
- Click "Generate Info" button
- Read the AI-generated information about a random topic
- Click "Generate Info" again for new content
