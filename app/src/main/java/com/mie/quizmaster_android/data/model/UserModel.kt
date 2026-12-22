package com.mie.quizmaster_android.data.model

data class UserModel(
    val id: String = "",
    val email: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val contact: String = "",
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "firstName" to firstName,
            "lastName" to lastName,
            "contact" to contact,
        )
    }
}
