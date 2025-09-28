package com.example.anubhavaiapp

import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AIService {
    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = "YOUR_API_KEY_HERE"
    )
    
    suspend fun generateGeneralInfo(): String = withContext(Dispatchers.IO) {
        try {
            val topics = listOf(
                "artificial intelligence and machine learning",
                "space exploration and astronomy",
                "renewable energy and sustainability",
                "ancient civilizations and history",
                "modern technology innovations",
                "nature and wildlife",
                "human psychology and behavior",
                "future of transportation",
                "medical breakthroughs",
                "environmental conservation"
            )
            
            val randomTopic = topics.random()
            
            val prompt = """
                You are an AI assistant that provides interesting and educational information. 
                Please provide fascinating information about: $randomTopic
                
                Include:
                - Key facts and interesting details
                - Recent developments or discoveries
                - Why this topic matters
                - Fun or surprising aspects
                
                Keep the response engaging and informative, suitable for a mobile app user who wants to learn something new.
            """.trimIndent()
            
            val response = generativeModel.generateContent(prompt)
            response.text ?: "Unable to generate information at this time."
            
        } catch (e: Exception) {
            Log.e("AIService", "Error generating content", e)
            "Error generating information: ${e.message}"
        }
    }
    
    suspend fun generateCustomInfo(customPrompt: String): String = withContext(Dispatchers.IO) {
        try {
            val prompt = """
                You are an AI assistant that provides helpful and educational information. 
                Please answer the following question or provide information about the requested topic: $customPrompt
                
                Include:
                - Clear and accurate information
                - Interesting facts or details
                - Practical applications or examples
                - Any relevant context that would be helpful
                
                Keep the response engaging and informative, suitable for a mobile app user who wants to learn.
            """.trimIndent()
            
            val response = generativeModel.generateContent(prompt)
            response.text ?: "Unable to generate information at this time."
            
        } catch (e: Exception) {
            Log.e("AIService", "Error generating custom content", e)
            "Error generating information: ${e.message}"
        }
    }
}
