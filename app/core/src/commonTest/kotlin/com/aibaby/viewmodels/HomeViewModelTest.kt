package com.aibaby.viewmodels

import com.aibaby.repositories.ArticleRepository
import com.aibaby.repositories.BabyRepository
import com.aibaby.repositories.FakeArticleRepository
import com.aibaby.repositories.FakeBabyRepository
import com.aibaby.repositories.networkError
import com.aibaby.repositories.sampleArticle
import com.aibaby.repositories.sampleBaby
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Test
    fun load_populates_babies_and_articles() = runTest(dispatcher) {
        val babyRepo: BabyRepository = FakeBabyRepository().apply {
            getBabiesResult = com.aibaby.models.AppResult.Success(listOf(sampleBaby()))
        }
        val articleRepo: ArticleRepository = FakeArticleRepository().apply {
            getAllArticlesResult = com.aibaby.models.AppResult.Success(listOf(sampleArticle()))
        }
        val vm = HomeViewModel(babyRepo, articleRepo, scope = this)

        vm.load()
        advanceUntilIdle()

        assertEquals(1, vm.babies.value.size)
        assertEquals("小宝", vm.babies.value.first().name)
        assertEquals(1, vm.articles.value.size)
        assertEquals("新生儿护理指南", vm.articles.value.first().title)
        assertNull(vm.error.value)
        assertEquals(false, vm.isLoading.value)
    }

    @Test
    fun load_sets_error_when_baby_repo_fails() = runTest(dispatcher) {
        val babyRepo: BabyRepository = FakeBabyRepository().apply {
            getBabiesResult = networkError("timeout")
        }
        val articleRepo: ArticleRepository = FakeArticleRepository()
        val vm = HomeViewModel(babyRepo, articleRepo, scope = this)

        vm.load()
        advanceUntilIdle()

        assertTrue(vm.error.value != null)
        assertEquals("timeout", vm.error.value)
        assertTrue(vm.babies.value.isEmpty())
    }

    @Test
    fun load_sets_error_when_article_repo_fails() = runTest(dispatcher) {
        val babyRepo: BabyRepository = FakeBabyRepository().apply {
            getBabiesResult = com.aibaby.models.AppResult.Success(listOf(sampleBaby()))
        }
        val articleRepo: ArticleRepository = FakeArticleRepository().apply {
            getAllArticlesResult = networkError("server error")
        }
        val vm = HomeViewModel(babyRepo, articleRepo, scope = this)

        vm.load()
        advanceUntilIdle()

        assertEquals("server error", vm.error.value)
        assertTrue(vm.articles.value.isEmpty())
        assertEquals(1, vm.babies.value.size)
    }
}
