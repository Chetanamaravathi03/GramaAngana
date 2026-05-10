package com.gramaangana.data.model

import java.time.LocalDateTime

enum class UserRole(val route: String) {
    Citizen("citizen"),
    Official("official"),
    Admin("admin")
}

enum class ComplaintStatus(val label: String) {
    Pending("Pending"),
    UnderReview("Under review"),
    Assigned("Assigned"),
    InProgress("In progress"),
    WorkCompleted("Work completed"),
    Resolved("Resolved"),
    Rejected("Rejected"),
    Escalated("Escalated")
}

enum class Severity(val label: String) {
    Low("Low"),
    Medium("Medium"),
    High("High emergency")
}

data class AppUser(
    val uid: String,
    val name: String,
    val phone: String,
    val role: UserRole,
    val village: String = "Hesaraghatta",
    val panchayat: String = "North Panchayat",
    val ward: String = "Ward 04",
    val approvalStatus: String = "approved"
)

data class Complaint(
    val complaintId: String,
    val citizenId: String,
    val citizenName: String,
    val category: String,
    val aiCategory: String,
    val severity: Severity,
    val title: String,
    val description: String,
    val gpsAddress: String,
    val gpsLat: Double,
    val gpsLng: Double,
    val status: ComplaintStatus,
    val priorityScore: Int,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    val photoCount: Int = 1,
    val timeline: List<ActivityLog> = emptyList()
)

data class ActivityLog(
    val title: String,
    val body: String,
    val at: LocalDateTime
)

data class ProjectUpdate(
    val projectId: String,
    val title: String,
    val village: String,
    val budget: String,
    val progress: Float,
    val status: String
)

data class GramBotMessage(
    val text: String,
    val fromUser: Boolean
)

data class ComplaintDraft(
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val severity: Severity = Severity.Medium
)
