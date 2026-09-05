package com.aibaby.repositories

/**
 * Top-level factory functions used by the UI layer. They hand out
 * stub implementations today; later (Task 32) these will be wired
 * through a DI container backed by sqldelight.
 */
fun BabyRepository(): BabyRepository = BabyRepositoryImpl()
fun ArticleRepository(): ArticleRepository = ArticleRepositoryImpl()
fun ReminderRepository(): ReminderRepository = ReminderRepositoryImpl()
fun PregnancyRepository(): PregnancyRepository = PregnancyRepositoryImpl()
fun UserRepository(): UserRepository = UserRepositoryImpl()
fun PreconceptionRepository(): PreconceptionRepository = StubPreconceptionRepository()
fun ForumRepository(): ForumRepository = StubForumRepository()
fun KickRepository(): KickRepository = StubKickRepository()
fun PhotoRepository(): PhotoRepository = StubPhotoRepository()
