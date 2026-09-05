package com.aibaby.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.aibaby.screens.auth.LoginScreen
import com.aibaby.screens.auth.OnboardingScreen
import com.aibaby.screens.auth.RegisterScreen
import com.aibaby.screens.auth.AgreementScreen
import com.aibaby.auth.WeChatLogin
import com.aibaby.screens.baby.BabyDetailScreen
import com.aibaby.screens.baby.BabyGrowthScreen
import com.aibaby.screens.baby.BabyInfoEditScreen
import com.aibaby.screens.baby.BabyProfileScreen
import com.aibaby.screens.baby.GrowthAddScreen
import com.aibaby.screens.baby.GrowthDetailScreen
import com.aibaby.screens.baby.GrowthRecordsScreen
import com.aibaby.screens.checkup.CheckupAddScreen
import com.aibaby.screens.checkup.CheckupListScreen
import com.aibaby.screens.forum.ForumDetailScreen
import com.aibaby.screens.forum.ForumPostScreen
import com.aibaby.screens.forum.ForumScreen
import com.aibaby.screens.guest.GuestScreen
import com.aibaby.screens.guest.PreconceptionGuestScreen
import com.aibaby.screens.guest.PregnancyGuestScreen
import com.aibaby.screens.home.HomeScreen
import com.aibaby.screens.home.HomeNavigation
import com.aibaby.screens.info.ArticleDetailScreen
import com.aibaby.screens.info.InfoFeedScreen
import com.aibaby.screens.preconception.BBTAddScreen
import com.aibaby.screens.preconception.BBTScreen
import com.aibaby.screens.preconception.CheckupPreAddScreen
import com.aibaby.screens.preconception.CheckupPreScreen
import com.aibaby.screens.preconception.IntimacyAddScreen
import com.aibaby.screens.preconception.IntimacyScreen
import com.aibaby.screens.preconception.OvulationAddScreen
import com.aibaby.screens.preconception.OvulationScreen
import com.aibaby.screens.preconception.PreconceptionArticlesScreen
import com.aibaby.screens.preconception.PreconceptionScreen
import com.aibaby.screens.pregnancy.KickCounterScreen
import com.aibaby.screens.pregnancy.KickRecordsScreen
import com.aibaby.screens.pregnancy.PregnancyPhotoAddScreen
import com.aibaby.screens.pregnancy.PregnancyPhotosScreen
import com.aibaby.screens.pregnancy.PregnancyScreen
import com.aibaby.screens.pregnancy.PrenatalAddScreen
import com.aibaby.screens.prenatal.PrenatalRecordsScreen
import com.aibaby.screens.reminders.RemindersScreen
import com.aibaby.screens.settings.AboutScreen
import com.aibaby.screens.settings.PrivacyPermissionsScreen
import com.aibaby.screens.settings.PrivacyScreen
import com.aibaby.screens.settings.ProfileInfoScreen
import com.aibaby.screens.settings.SettingsScreen
import com.aibaby.screens.vaccine.VaccineAddScreen
import com.aibaby.screens.vaccine.VaccineListScreen
import com.aibaby.components.StatusBar
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.Column
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.foundation.layout.padding
import com.aibaby.components.TabBar
import com.aibaby.modules.UserPreferences
import com.aibaby.components.TabItem
import com.tencent.kuikly.core.pager.Pager

enum class Screen {
    PregnancyGuest,
    BabyGuest,
    PreconceptionGuest,
    Guest,
    Onboarding,
    Login,
    Register,
    Home,
    Pregnancy,
    KickCounter,
    KickRecords,
    PregnancyPhotos,
    PregnancyPhotoAdd,
    PrenatalAdd,
    PrenatalRecords,
    Preconception,
    Ovulation,
    OvulationAdd,
    BBT,
    BBTAdd,
    Intimacy,
    IntimacyAdd,
    CheckupPre,
    CheckupPreAdd,
    PreconceptionArticles,
    Forum,
    ForumDetail,
    ForumPost,
    BabyGrowth,
    BabyDetail,
    BabyInfoEdit,
    BabyProfile,
    GrowthAdd,
    GrowthDetail,
    GrowthRecords,
    Reminders,
    Settings,
    ProfileInfo,
    Privacy,
    About,
    PrivacyPermissions,
    CheckupList,
    CheckupAdd,
    VaccineList,
    VaccineAdd,
    InfoFeed,
    ArticleDetail,
    Agreement,
}
@Composable
fun AppNavigation(pager: Pager) {
    Column(Modifier.fillMaxSize()) {
        StatusBar()

        // 导航状态 - 在 Column 作用域中，以便 TabBar 也能访问
        val initialScreen = remember {
            val userMode = UserPreferences.getUserMode(pager)
            when (userMode) {
                UserPreferences.UserMode.PRECONCEPTION -> Screen.Preconception
                UserPreferences.UserMode.PREGNANCY -> Screen.Pregnancy
                UserPreferences.UserMode.BABY -> Screen.BabyGrowth
                null -> Screen.Onboarding
            }
        }
        var currentScreen by remember { mutableStateOf(initialScreen) }
        var selectedTab by remember { mutableStateOf(TabItem.HOME) }
        var selectedBabyId by remember { mutableStateOf("") }
        var selectedPostId by remember { mutableStateOf("") }
        var selectedArticleId by remember { mutableStateOf("") }
        var agreementTitle by remember { mutableStateOf("") }
        var agreementUrl by remember { mutableStateOf("") }

        fun navigate(screen: Screen) {
            currentScreen = screen
        }

        fun back() {
            currentScreen = when (currentScreen) {
                Screen.Login, Screen.Register -> Screen.Guest
                Screen.BabyDetail, Screen.BabyInfoEdit, Screen.BabyProfile -> Screen.BabyGrowth
                Screen.GrowthAdd, Screen.GrowthDetail, Screen.GrowthRecords -> Screen.BabyGrowth
                Screen.CheckupAdd -> Screen.CheckupList
                Screen.VaccineAdd -> Screen.VaccineList
                Screen.ProfileInfo, Screen.Privacy, Screen.About, Screen.PrivacyPermissions -> Screen.Settings
                Screen.KickCounter, Screen.KickRecords, Screen.PregnancyPhotos, Screen.PregnancyPhotoAdd, Screen.PrenatalAdd -> Screen.Pregnancy
                Screen.Ovulation, Screen.OvulationAdd, Screen.BBT, Screen.BBTAdd, Screen.Intimacy, Screen.IntimacyAdd, Screen.CheckupPre, Screen.CheckupPreAdd, Screen.PreconceptionArticles -> Screen.Preconception
                Screen.ForumDetail, Screen.ForumPost -> Screen.Forum
                Screen.ArticleDetail -> Screen.InfoFeed
                Screen.Agreement -> Screen.Login
                Screen.PrenatalRecords -> Screen.Pregnancy
                Screen.Preconception, Screen.Pregnancy, Screen.BabyGrowth -> {
                    val userMode = UserPreferences.getUserMode(pager)
                    if (userMode != null) Screen.Onboarding else Screen.Home
                }
                else -> Screen.Home
            }
        }

        Box(Modifier.weight(1f)) {

    androidx.compose.runtime.key(currentScreen) {
        when (currentScreen) {
            Screen.Guest -> GuestScreen(
                onNavigateToLogin = { navigate(Screen.Login) },
                onNavigateToHome = { navigate(Screen.Home) },
                onBack = { navigate(Screen.Onboarding) }
            )

            Screen.PregnancyGuest -> PregnancyGuestScreen(
                onNavigateToLogin = { navigate(Screen.Login) },
                onBack = { back() }
            )

            Screen.BabyGuest -> GuestScreen(
                onNavigateToLogin = { navigate(Screen.Login) },
                onNavigateToHome = { navigate(Screen.Home) },
                onBack = { navigate(Screen.Onboarding) }
            )

            Screen.PreconceptionGuest -> PreconceptionGuestScreen(
                onNavigateToLogin = { navigate(Screen.Login) },
                onBack = { back() }
            )

            Screen.Onboarding -> OnboardingScreen(
                onModeSelected = { mode ->
                    if (UserPreferences.isLoggedIn(pager)) {
                        // 已登录：保存模式并进入对应主页面
                        UserPreferences.saveUserMode(pager, mode)
                        when (mode) {
                            UserPreferences.UserMode.PRECONCEPTION -> navigate(Screen.Preconception)
                            UserPreferences.UserMode.PREGNANCY -> navigate(Screen.Pregnancy)
                            UserPreferences.UserMode.BABY -> navigate(Screen.BabyGrowth)
                        }
                    } else {
                        // 未登录：跳转对应状态的 guest 页面
                        when (mode) {
                            UserPreferences.UserMode.PRECONCEPTION -> navigate(Screen.PreconceptionGuest)
                            UserPreferences.UserMode.PREGNANCY -> navigate(Screen.PregnancyGuest)
                            UserPreferences.UserMode.BABY -> navigate(Screen.BabyGuest)
                        }
                    }
                }
            )

            Screen.Login -> LoginScreen(
                onLogin = { _, _ ->
                    UserPreferences.setLoggedIn(pager, true)
                    navigate(Screen.Home)
                },
                onNavigateToRegister = { navigate(Screen.Register) },
                onBack = { back() },
                onWechatLogin = {
                    WeChatLogin.login(
                        pager,
                        onSuccess = {
                            UserPreferences.setLoggedIn(pager, true)
                            navigate(Screen.Home)
                        }
                    )
                },
                onAgreement = { title, url ->
                    agreementTitle = title
                    agreementUrl = url
                    navigate(Screen.Agreement)
                }
            )

            Screen.Register -> RegisterScreen(
                onRegister = { _, _ ->
                    UserPreferences.setLoggedIn(pager, true)
                    navigate(Screen.Home)
                },
                onNavigateToLogin = { navigate(Screen.Login) },
                onBack = { back() },
                onWechatLogin = {
                    WeChatLogin.login(
                        pager,
                        onSuccess = {
                            UserPreferences.setLoggedIn(pager, true)
                            navigate(Screen.Home)
                        }
                    )
                }
            )

            Screen.Home -> HomeScreen(
                navigation = HomeNavigation(
                    onPregnancy = { navigate(Screen.Pregnancy) },
                    onBaby = { navigate(Screen.BabyGrowth) },
                    onCheckups = { navigate(Screen.CheckupList) },
                    onVaccines = { navigate(Screen.VaccineList) },
                    onInfoFeed = { navigate(Screen.InfoFeed) },
                    onReminders = { navigate(Screen.Reminders) },
                    onBabyDetail = { id ->
                        selectedBabyId = id
                        navigate(Screen.BabyDetail)
                    },
                    onNotifications = { },
                    onSettings = { navigate(Screen.Settings) },
                    onForum = { navigate(Screen.Forum) },
                    onForumDetail = { navigate(Screen.ForumDetail) },
                    onKick = { navigate(Screen.KickCounter) },
                    onPhotos = { navigate(Screen.PregnancyPhotos) },
                    onArticleDetail = { navigate(Screen.ArticleDetail) }
                )
            )

            Screen.Pregnancy -> PregnancyScreen(
                onBack = { back() },
                onNavigateToCheckups = { navigate(Screen.CheckupList) },
                onNavigateToFetalMovement = { navigate(Screen.KickCounter) },
                onNavigateToUltrasounds = { navigate(Screen.PrenatalRecords) },
                onNavigateToPhotos = { navigate(Screen.PregnancyPhotos) },
                onNavigateToReminders = { navigate(Screen.Reminders) }
            )

            Screen.KickCounter -> KickCounterScreen(
                onBack = { back() },
                onNavigateToRecords = { navigate(Screen.KickRecords) }
            )

            Screen.KickRecords -> KickRecordsScreen(onBack = { back() })

            Screen.PregnancyPhotos -> PregnancyPhotosScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.PregnancyPhotoAdd) }
            )

            Screen.PregnancyPhotoAdd -> PregnancyPhotoAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.PrenatalAdd -> PrenatalAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.PrenatalRecords -> PrenatalRecordsScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.PrenatalAdd) }
            )

            Screen.Preconception -> PreconceptionScreen(
                onBack = { back() },
                onNavigateToOvulation = { navigate(Screen.Ovulation) },
                onNavigateToBBT = { navigate(Screen.BBT) },
                onNavigateToIntimacy = { navigate(Screen.Intimacy) },
                onNavigateToCheckupPre = { navigate(Screen.CheckupPre) },
                onNavigateToArticles = { navigate(Screen.PreconceptionArticles) }
            )

            Screen.Ovulation -> OvulationScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.OvulationAdd) }
            )

            Screen.OvulationAdd -> OvulationAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.BBT -> BBTScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.BBTAdd) }
            )

            Screen.BBTAdd -> BBTAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.Intimacy -> IntimacyScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.IntimacyAdd) }
            )

            Screen.IntimacyAdd -> IntimacyAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.CheckupPre -> CheckupPreScreen(
                onBack = { back() },
                onAdd = { navigate(Screen.CheckupPreAdd) }
            )

            Screen.CheckupPreAdd -> CheckupPreAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.PreconceptionArticles -> PreconceptionArticlesScreen(onBack = { back() })

            Screen.Forum -> ForumScreen(
                onBack = { back() },
                onNavigateToDetail = { id ->
                    selectedPostId = id
                    navigate(Screen.ForumDetail)
                },
                onNavigateToPost = { navigate(Screen.ForumPost) }
            )

            Screen.ForumDetail -> ForumDetailScreen(
                postId = selectedPostId,
                onBack = { back() }
            )

            Screen.ForumPost -> ForumPostScreen(
                onBack = { back() },
                onPost = { back() }
            )

            Screen.BabyGrowth -> BabyGrowthScreen(
                onBack = { back() },
                onNavigateToBabyDetail = { id ->
                    selectedBabyId = id
                    navigate(Screen.BabyDetail)
                },
                onNavigateToVaccines = { navigate(Screen.VaccineList) },
                onNavigateToCheckups = { navigate(Screen.CheckupList) }
            )

            Screen.BabyDetail -> BabyDetailScreen(
                babyId = selectedBabyId,
                onBack = { back() }
            )

            Screen.BabyInfoEdit -> BabyInfoEditScreen(
                babyId = selectedBabyId.ifEmpty { null },
                onBack = { back() },
                onSave = { back() }
            )

            Screen.BabyProfile -> BabyProfileScreen(onBack = { back() })

            Screen.GrowthAdd -> GrowthAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.GrowthDetail -> GrowthDetailScreen(onBack = { back() })

            Screen.GrowthRecords -> GrowthRecordsScreen(onBack = { back() })

            Screen.Reminders -> RemindersScreen(
                onBack = { back() },
                onAddReminder = { }
            )

            Screen.Settings -> SettingsScreen(
                onBack = { back() },
                onNavigateToProfile = { navigate(Screen.ProfileInfo) },
                onNavigateToPrivacy = { navigate(Screen.Privacy) },
                onNavigateToAbout = { navigate(Screen.About) },
                onNavigateToPrivacyPermissions = { navigate(Screen.PrivacyPermissions) },
                onLogout = {
                    UserPreferences.clear(pager)
                    navigate(Screen.Onboarding)
                }
            )

            Screen.ProfileInfo -> ProfileInfoScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.Privacy -> PrivacyScreen(onBack = { back() })

            Screen.About -> AboutScreen(onBack = { back() })

            Screen.PrivacyPermissions -> PrivacyPermissionsScreen(onBack = { back() })

            Screen.CheckupList -> CheckupListScreen(
                onBack = { back() },
                onAddCheckup = { navigate(Screen.CheckupAdd) }
            )

            Screen.CheckupAdd -> CheckupAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.VaccineList -> VaccineListScreen(
                onBack = { back() },
                onAddVaccine = { navigate(Screen.VaccineAdd) }
            )

            Screen.VaccineAdd -> VaccineAddScreen(
                onBack = { back() },
                onSave = { back() }
            )

            Screen.InfoFeed -> InfoFeedScreen(onBack = { back() })

            Screen.ArticleDetail -> ArticleDetailScreen(
                articleId = selectedArticleId,
                onBack = { back() }
            )

            Screen.Agreement -> AgreementScreen(
                title = agreementTitle,
                url = agreementUrl,
                onBack = { back() }
            )
        }
    }
    }

    val showTabBar = currentScreen in setOf(
        Screen.Home, Screen.Pregnancy, Screen.BabyGrowth, Screen.Reminders, Screen.Settings, Screen.InfoFeed
    )

    if (showTabBar) {
        TabBar(selectedTab = selectedTab) { tab ->
            selectedTab = tab
            currentScreen = when (tab) {
                TabItem.HOME -> Screen.Home
                TabItem.BABY -> Screen.BabyGrowth
                TabItem.INFO -> Screen.InfoFeed
                TabItem.REMINDERS -> Screen.Reminders
            }
        }
    }
    }
}
