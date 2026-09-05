package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.Family
import com.aibaby.models.User

interface UserRepository {
    fun getCurrentUser(): AppResult<User?>
    fun login(phone: String, code: String): AppResult<User>
    fun register(phone: String, code: String): AppResult<User>
    fun sendVerificationCode(phone: String): AppResult<Unit>
    fun updateProfile(user: User): AppResult<User>
    fun getFamily(familyId: String): AppResult<Family?>
    fun logout(): AppResult<Unit>
}
