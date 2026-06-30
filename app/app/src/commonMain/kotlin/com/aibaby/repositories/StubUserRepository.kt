package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Family
import com.aibaby.models.User

class UserRepositoryImpl : UserRepository {
    override fun getCurrentUser(): AppResult<User?> = AppResult.Success(null)
    override fun login(phone: String, code: String): AppResult<User> =
        AppResult.Success(User("u1", phone, null, "用户", null, "f1"))
    override fun register(phone: String, code: String): AppResult<User> =
        AppResult.Success(User("u1", phone, null, "新用户", null, "f1"))
    override fun sendVerificationCode(phone: String): AppResult<Unit> = AppResult.Success(Unit)
    override fun updateProfile(user: User): AppResult<User> = AppResult.Success(user)
    override fun getFamily(familyId: String): AppResult<Family?> = AppResult.Success(null)
    override fun logout(): AppResult<Unit> = AppResult.Success(Unit)
}
