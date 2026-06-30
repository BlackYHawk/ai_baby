package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.ForumPost
import com.aibaby.models.ForumReply
import com.aibaby.repositories.ForumRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ForumViewModel(
    private val repo: ForumRepository,
    private val scope: CoroutineScope? = null,
) : ViewModel() {

    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _posts = MutableStateFlow<List<ForumPost>>(emptyList())
    val posts: StateFlow<List<ForumPost>> = _posts.asStateFlow()

    private val _currentPost = MutableStateFlow<ForumPost?>(null)
    val currentPost: StateFlow<ForumPost?> = _currentPost.asStateFlow()

    private val _replies = MutableStateFlow<List<ForumReply>>(emptyList())
    val replies: StateFlow<List<ForumReply>> = _replies.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun load() {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val r = repo.getAllPosts()) {
                    is AppResult.Success -> _posts.value = r.data
                    is AppResult.Error -> _error.value = r.message
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadPost(id: String) {
        coroutineScope.launch {
            when (val r = repo.getPostById(id)) {
                is AppResult.Success -> _currentPost.value = r.data
                is AppResult.Error -> _error.value = r.message
            }
            when (val r = repo.getReplies(id)) {
                is AppResult.Success -> _replies.value = r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }

    fun createPost(post: ForumPost) {
        coroutineScope.launch {
            when (val r = repo.createPost(post)) {
                is AppResult.Success -> _posts.value = listOf(r.data) + _posts.value
                is AppResult.Error -> _error.value = r.message
            }
        }
    }

    fun createReply(reply: ForumReply) {
        coroutineScope.launch {
            when (val r = repo.createReply(reply)) {
                is AppResult.Success -> _replies.value = _replies.value + r.data
                is AppResult.Error -> _error.value = r.message
            }
        }
    }
}
