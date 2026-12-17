package com.streaming.platform.phone.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.streaming.feature.auth.presentation.ForgotPasswordScreen
import com.streaming.feature.auth.presentation.LoginScreen
import com.streaming.feature.auth.presentation.RegisterScreen
import com.streaming.feature.catalog.presentation.CatalogScreen
import com.streaming.feature.continuewatching.presentation.ContinueWatchingScreen
import com.streaming.feature.detail.presentation.DetailScreen
import com.streaming.feature.discover.presentation.DiscoverScreen
import com.streaming.feature.downloads.presentation.DownloadsScreen
import com.streaming.feature.helpcenter.presentation.HelpHomeScreen
import com.streaming.feature.home.presentation.HomeScreen
import com.streaming.feature.livetv.presentation.LiveTvScreen
import com.streaming.feature.mylist.presentation.MyListScreen
import com.streaming.feature.notifications.presentation.NotificationScreen
import com.streaming.feature.onboarding.presentation.OnboardingScreen
import com.streaming.feature.parentalcontrol.presentation.ParentalScreen
import com.streaming.feature.player.presentation.PlayerScreen
import com.streaming.feature.profile.presentation.ProfileScreen
import com.streaming.feature.search.presentation.SearchScreen
import com.streaming.feature.settings.presentation.SettingsHomeScreen
import com.streaming.feature.settings.presentation.account.AccountHomeScreen
import com.streaming.feature.splash.presentation.SplashScreen
import com.streaming.feature.subscription.presentation.SubscriptionScreen
import com.streaming.feature.updatecenter.presentation.UpdateCenterScreen

@Composable
fun PhoneNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    onOpenDrawer: () -> Unit = {},
    onOpenProviders: () -> Unit = {}
) {
    NavHost(
        navController = navController,
        startDestination = PhoneRoute.HOME,
        modifier = modifier
    ) {
        composable(PhoneRoute.HOME) {
            HomeScreen(
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) },
                onOpenDrawer = onOpenDrawer,
                onOpenSearch = { navController.navigate(PhoneRoute.SEARCH) },
                onOpenProviders = onOpenProviders,
                onOpenCatalog = { genre -> navController.navigate(PhoneRoute.catalog(genre)) }
            )
        }
        composable(PhoneRoute.DISCOVER) {
            DiscoverScreen(onOpenContent = { navController.navigate(PhoneRoute.detail(it)) })
        }
        composable(PhoneRoute.SEARCH) {
            SearchScreen(
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(PhoneRoute.CATALOG) {
            CatalogScreen(
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(PhoneRoute.CATALOG_GENRE) { entry ->
            val rawGenre = entry.arguments?.getString("genre").orEmpty()
            CatalogScreen(
                genre = android.net.Uri.decode(rawGenre),
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(PhoneRoute.MY_LIST) {
            MyListScreen(onOpenContent = { navController.navigate(PhoneRoute.detail(it)) })
        }
        composable(PhoneRoute.CONTINUE_WATCHING) {
            ContinueWatchingScreen(onOpenContent = { navController.navigate(PhoneRoute.detail(it)) })
        }
        composable(PhoneRoute.LIVE_TV) {
            LiveTvScreen(onOpenContent = { navController.navigate(PhoneRoute.detail(it)) })
        }
        composable(PhoneRoute.DOWNLOADS) {
            DownloadsScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.DETAIL) { entry ->
            val contentId = entry.arguments?.getString("contentId") ?: ""
            DetailScreen(
                contentId = contentId,
                onPlay = { mainId, playId -> navController.navigate(PhoneRoute.player(mainId, playId)) },
                onBack = { navController.popBackStack() },
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) }
            )
        }
        composable(PhoneRoute.PLAYER) { entry ->
            val contentId = entry.arguments?.getString("contentId") ?: ""
            val episodeId = entry.arguments?.getString("episodeId") ?: contentId
            PlayerScreen(
                contentId = contentId,
                episodeId = episodeId,
                onBack = { navController.popBackStack() },
                onOpenContent = { navController.navigate(PhoneRoute.detail(it)) }
            )
        }
        composable(PhoneRoute.SETTINGS) {
            SettingsHomeScreen(
                onNavigate = { navController.navigate(it) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(PhoneRoute.ACCOUNT) {
            AccountHomeScreen(
                onOpenSection = { navController.navigate("settings/account/$it") },
                onBack = { navController.popBackStack() }
            )
        }
        composable(PhoneRoute.PROFILE) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.UPDATE_CENTER) {
            UpdateCenterScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.SUBSCRIPTION) {
            SubscriptionScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.PARENTAL) {
            ParentalScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.HELP) {
            HelpHomeScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.NOTIFICATIONS) {
            NotificationScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.AUTH) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(PhoneRoute.HOME) },
                onRegisterClick = { navController.navigate(PhoneRoute.REGISTER) },
                onForgotPassword = { navController.navigate(PhoneRoute.FORGOT_PASSWORD) }
            )
        }
        composable(PhoneRoute.REGISTER) {
            RegisterScreen(onRegisterSuccess = { navController.popBackStack() }, onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.FORGOT_PASSWORD) {
            ForgotPasswordScreen(onBack = { navController.popBackStack() })
        }
        composable(PhoneRoute.ONBOARDING) {
            OnboardingScreen(onFinished = { navController.navigate(PhoneRoute.HOME) })
        }
        composable(PhoneRoute.SPLASH) {
            SplashScreen(onFinished = { navController.navigate(PhoneRoute.HOME) })
        }
    }
}
