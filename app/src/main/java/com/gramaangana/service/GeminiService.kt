package com.gramaangana.service

data class AiComplaintAnalysis(
    val category: String,
    val priorityScore: Int,
    val explanation: String
)

class GeminiService {
    suspend fun analyzeComplaint(title: String, description: String): AiComplaintAnalysis {
        val text = "$title $description".lowercase()
        val category = when {
            "water" in text -> "Water Supply"
            "light" in text -> "Streetlight"
            "drain" in text -> "Drainage/Sewage"
            "road" in text || "pothole" in text -> "Road/Pothole"
            else -> "Other"
        }
        return AiComplaintAnalysis(
            category = category,
            priorityScore = if ("emergency" in text || "danger" in text) 9 else 6,
            explanation = "Local heuristic fallback. Replace this with Gemini REST using GEMINI_API_KEY."
        )
    }
}
