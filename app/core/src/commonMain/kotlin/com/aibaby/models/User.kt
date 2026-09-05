package com.aibaby.models

data class User(
    val id: String,
    val phone: String?,
    val wechatOpenid: String?,
    val nickname: String,
    val avatarUrl: String?,
    val familyId: String?
)

data class Family(
    val id: String,
    val name: String,
    val members: List<FamilyMember> = emptyList()
)

data class FamilyMember(
    val userId: String,
    val role: String,
    val nickname: String,
    val avatarUrl: String?
)
