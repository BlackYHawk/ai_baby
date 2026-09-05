package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.ForumPost
import com.aibaby.models.ForumReply

interface ForumRepository {
    fun getAllPosts(): AppResult<List<ForumPost>>
    fun getPostById(id: String): AppResult<ForumPost?>
    fun getPostsByCategory(category: String): AppResult<List<ForumPost>>
    fun createPost(post: ForumPost): AppResult<ForumPost>
    fun getReplies(postId: String): AppResult<List<ForumReply>>
    fun createReply(reply: ForumReply): AppResult<ForumReply>
}
