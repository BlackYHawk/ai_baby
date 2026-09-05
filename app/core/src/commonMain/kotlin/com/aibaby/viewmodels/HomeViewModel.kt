package com.aibaby.viewmodels

import com.aibaby.models.AppResult
import com.aibaby.models.Article
import com.aibaby.models.Baby
import com.aibaby.repositories.ArticleRepository
import com.aibaby.repositories.BabyRepository
import com.tencent.kuikly.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the home page.
 *
 * Loads the list of babies for the current family and the list of articles
 * in parallel. Repositories return [AppResult] values so the ViewModel can
 * surface success/error states to the UI without throwing.
 *
 * @param scope Override for testing; defaults to a [SupervisorJob] + [Dispatchers.Main] scope.
 */
class HomeViewModel(
    private val babyRepo: BabyRepository,
    private val articleRepo: ArticleRepository,
    private val scope: CoroutineScope? = null,
) : ViewModel() {

    private val coroutineScope: CoroutineScope
        get() = scope ?: CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _babies = MutableStateFlow<List<Baby>>(emptyList())
    val babies: StateFlow<List<Baby>> = _babies.asStateFlow()

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * Triggers loading of babies and articles. Sets [isLoading] true for the
     * duration. On error from any repository, [error] is set; previously
     * populated lists are preserved.
     */
    fun load(familyId: String = "family-1") {
        coroutineScope.launch {
            _isLoading.value = true
            try {
                when (val result = babyRepo.getBabies(familyId)) {
                    is AppResult.Success -> _babies.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
                when (val result = articleRepo.getAllArticles()) {
                    is AppResult.Success -> _articles.value = result.data
                    is AppResult.Error -> _error.value = result.message
                }
            } finally {
                _isLoading.value = false
            }
        }
    }
}
