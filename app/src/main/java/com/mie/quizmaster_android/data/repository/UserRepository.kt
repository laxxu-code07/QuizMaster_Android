package com.mie.quizmaster_android.data.repository

import com.mie.quizmaster_android.data.model.UserModel

interface UserRepository {
    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    )

    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    )

    fun addUserToDatabase(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    )

    fun editProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    )

    fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    )

    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    )

    fun getAllUsers(
        callback: (Boolean, String, List<UserModel>?) -> Unit
    )

    fun logout(
        callback: (Boolean, String) -> Unit
    )

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    )
}
