package com.gramaangana.data.repository

import com.gramaangana.data.model.ActivityLog
import com.gramaangana.data.model.AppUser
import com.gramaangana.data.model.Complaint
import com.gramaangana.data.model.ComplaintDraft
import com.gramaangana.data.model.ComplaintStatus
import com.gramaangana.data.model.ProjectUpdate
import com.gramaangana.data.model.Severity
import com.gramaangana.data.model.UserRole
import com.gramaangana.utils.ComplaintIDGenerator
import java.time.LocalDateTime

class GramaAnganaRepository {
    private val now: LocalDateTime get() = LocalDateTime.now()

    private val currentUser = AppUser(
        uid = "demo-citizen",
        name = "Chetan",
        phone = "+91 98765 43210",
        role = UserRole.Citizen
    )

    private val complaints = mutableListOf(
        Complaint(
            complaintId = "GA-2026-18342",
            citizenId = "demo-citizen",
            citizenName = "Chetan",
            category = "Road/Pothole",
            aiCategory = "Road safety",
            severity = Severity.High,
            title = "Large pothole on main road",
            description = "A deep pothole near the bus stop is unsafe for two-wheelers.",
            gpsAddress = "Ward 04, Hesaraghatta",
            gpsLat = 13.1395,
            gpsLng = 77.4783,
            status = ComplaintStatus.InProgress,
            priorityScore = 9,
            createdAt = now.minusDays(2),
            updatedAt = now.minusHours(4),
            timeline = listOf(
                ActivityLog("Submitted", "Photo and GPS evidence received.", now.minusDays(2)),
                ActivityLog("Assigned", "Road works team assigned.", now.minusDays(1)),
                ActivityLog("Work started", "Repair crew marked the section.", now.minusHours(4))
            )
        ),
        Complaint(
            complaintId = "GA-2026-74629",
            citizenId = "demo-citizen",
            citizenName = "Chetan",
            category = "Streetlight",
            aiCategory = "Electrical maintenance",
            severity = Severity.Medium,
            title = "Streetlight not working",
            description = "The light near the anganwadi has been off for three nights.",
            gpsAddress = "Ward 04, Hesaraghatta",
            gpsLat = 13.1386,
            gpsLng = 77.4803,
            status = ComplaintStatus.Pending,
            priorityScore = 6,
            createdAt = now.minusHours(18),
            updatedAt = now.minusHours(18),
            timeline = listOf(
                ActivityLog("Submitted", "Complaint queued for official review.", now.minusHours(18))
            )
        )
    )

    private val projects = listOf(
        ProjectUpdate("PRJ-01", "Drinking water pipeline upgrade", "Hesaraghatta", "Rs 18.4L", 0.72f, "In progress"),
        ProjectUpdate("PRJ-02", "School compound wall repair", "Hesaraghatta", "Rs 6.8L", 0.35f, "Tender approved")
    )

    fun user(): AppUser = currentUser

    fun complaints(): List<Complaint> = complaints.sortedByDescending { it.updatedAt }

    fun projects(): List<ProjectUpdate> = projects

    fun submitComplaint(draft: ComplaintDraft): Complaint {
        val submitted = Complaint(
            complaintId = ComplaintIDGenerator.generate(),
            citizenId = currentUser.uid,
            citizenName = currentUser.name,
            category = draft.category,
            aiCategory = suggestCategory(draft.title, draft.description),
            severity = draft.severity,
            title = draft.title,
            description = draft.description,
            gpsAddress = "${currentUser.ward}, ${currentUser.village}",
            gpsLat = 13.1395,
            gpsLng = 77.4783,
            status = ComplaintStatus.Pending,
            priorityScore = priorityFor(draft.severity),
            createdAt = now,
            updatedAt = now,
            timeline = listOf(ActivityLog("Submitted", "Panchayat officials have been notified.", now))
        )
        complaints.add(0, submitted)
        return submitted
    }

    fun suggestCategory(title: String, description: String): String {
        val text = "$title $description".lowercase()
        return when {
            "water" in text || "pipe" in text -> "Water Supply"
            "light" in text || "electric" in text -> "Streetlight"
            "drain" in text || "sewage" in text -> "Drainage/Sewage"
            "waste" in text || "garbage" in text -> "Waste/Sanitation"
            "road" in text || "pothole" in text -> "Road/Pothole"
            else -> "Other"
        }
    }

    fun botReply(input: String): String {
        val text = input.lowercase()
        return when {
            "status" in text || "complaint" in text -> {
                val latest = complaints().first()
                "${latest.complaintId} is ${latest.status.label}. Last update: ${latest.timeline.lastOrNull()?.body ?: "Queued for review"}"
            }
            "project" in text -> "Two public projects are active in your village. The water pipeline upgrade is 72% complete."
            "sla" in text -> "High priority complaints are escalated quickly. Water is 24 hours, road is 72 hours, and streetlight is 12 hours."
            else -> "I can help with complaint status, civic services, project updates, and escalation rules."
        }
    }

    private fun priorityFor(severity: Severity): Int = when (severity) {
        Severity.Low -> 3
        Severity.Medium -> 6
        Severity.High -> 9
    }
}
