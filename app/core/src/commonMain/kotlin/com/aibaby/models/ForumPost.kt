package com.aibaby.models

data class ForumPost(
    val id: String,
    val authorId: String,
    val authorName: String,
    val authorAvatar: String? = null,
    val title: String,
    val content: String,
    val category: String,
    val replyCount: Int = 0,
    val likeCount: Int = 0,
    val createdAt: String
)

data class ForumReply(
    val id: String,
    val postId: String,
    val authorId: String,
    val authorName: String,
    val content: String,
    val createdAt: String
)
