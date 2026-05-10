package com.gramaangana.service

/*
 * Production wiring point:
 * - Add google-services.json to the app module.
 * - Apply com.google.gms.google-services in app/build.gradle.kts.
 * - Replace the in-memory repository with Firebase Auth, Firestore, Storage, and FCM calls.
 *
 * The UI and domain model are already separated so that swap is mechanical.
 */
interface FirebaseIntegration {
    suspend fun sendOtp(phone: String): Result<String>
    suspend fun verifyOtp(verificationId: String, otp: String): Result<String>
    suspend fun uploadComplaintPhoto(complaintId: String, bytes: ByteArray): Result<String>
    suspend fun notifyOfficials(complaintId: String): Result<Unit>
}
