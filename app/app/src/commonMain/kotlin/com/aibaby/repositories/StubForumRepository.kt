package com.aibaby.repositories

import com.aibaby.models.AppResult
import com.aibaby.models.ForumPost
import com.aibaby.models.ForumReply

class StubForumRepository : ForumRepository {
    override fun getAllPosts(): AppResult<List<ForumPost>> = AppResult.Success(emptyList())
    override fun getPostById(id: String): AppResult<ForumPost?> = AppResult.Success(null)
    override fun getPostsByCategory(category: String): AppResult<List<ForumPost>> = AppResult.Success(emptyList())
    override fun createPost(post: ForumPost): AppResult<ForumPost> = AppResult.Success(post)
    override fun getReplies(postId: String): AppResult<List<ForumReply>> = AppResult.Success(emptyList())
    override fun createReply(reply: ForumReply): AppResult<ForumReply> = AppResult.Success(reply)
}
