package com.streaming.platform.tv.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.streaming.feature.catalog.presentation.CatalogScreen
import com.streaming.feature.detail.presentation.DetailScreen
import com.streaming.feature.discover.presentation.DiscoverScreen
import com.streaming.feature.downloads.presentation.DownloadsScreen
import com.streaming.feature.helpcenter.presentation.HelpHomeScreen
import com.streaming.feature.home.presentation.HomeScreen
import com.streaming.feature.mylist.presentation.MyListScreen
import com.streaming.feature.player.presentation.PlayerScreen
import com.streaming.feature.profile.presentation.ProfileScreen
import com.streaming.feature.search.presentation.SearchScreen
import com.streaming.feature.settings.presentation.account.AccountHomeScreen
import com.streaming.feature.settings.presentation.account.devices.ConnectedDevicesScreen
import com.streaming.feature.settings.presentation.account.overview.AccountOverviewScreen
import com.streaming.feature.settings.presentation.account.parental.ParentalControlScreen
import com.streaming.feature.settings.presentation.account.preferences.WatchPreferencesScreen
import com.streaming.feature.settings.presentation.account.privacy.PrivacyScreen
import com.streaming.feature.settings.presentation.account.profiles.ProfileManagementScreen
import com.streaming.feature.settings.presentation.account.security.SecurityScreen
import com.streaming.feature.settings.presentation.account.subscription.AccountSubscriptionScreen
import com.streaming.feature.settings.presentation.account.support.AccountHelpScreen
import com.streaming.feature.updatecenter.presentation.UpdateCenterScreen
import com.streaming.platform.tv.layout.TvSettingsLayout

@Composable
fun TvNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = TvRoute.HOME) {
        composable(TvRoute.HOME) {
            HomeScreen(
                onOpenContent = { navController.navigate(TvRoute.detail(it)) },
                onOpenDetail = { navController.navigate(TvRoute.detail(it)) },
                onOpenCatalog = { genre -> navController.navigate(TvRoute.catalog(genre)) },
                showHeroBanner = true,
                isTv = true
            )
        }
        composable(TvRoute.CATALOG) {
            CatalogScreen(
                onOpenContent = { navController.navigate(TvRoute.detail(it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(TvRoute.CATALOG_GENRE) { entry ->
            val rawGenre = entry.arguments?.getString("genre").orEmpty()
            CatalogScreen(
                genre = android.net.Uri.decode(rawGenre),
                onOpenContent = { navController.navigate(TvRoute.detail(it)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(TvRoute.SEARCH) {
            SearchScreen(onOpenContent = { navController.navigate(TvRoute.detail(it)) })
        }
        composable(TvRoute.DISCOVER) {
            DiscoverScreen(onOpenContent = { navController.navigate(TvRoute.detail(it)) })
        }
        composable(TvRoute.MY_LIST) {
            MyListScreen(onOpenContent = { navController.navigate(TvRoute.detail(it)) })
        }
        composable(TvRoute.DOWNLOADS) {
            DownloadsScreen(onBack = { navController.popBackStack() })
        }
        composable(TvRoute.DETAIL) { entry ->
            val contentId = entry.arguments?.getString("contentId") ?: ""
            DetailScreen(
                contentId = contentId,
                onPlay = { mainId, playId -> navController.navigate(TvRoute.player(mainId, playId)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(TvRoute.PLAYER) { entry ->
            val contentId = entry.arguments?.getString("contentId") ?: ""
            val episodeId = entry.arguments?.getString("episodeId") ?: contentId
            PlayerScreen(
                contentId = contentId,
                episodeId = episodeId,
                onBack = { navController.popBackStack() },
                onOpenContent = { navController.navigate(TvRoute.detail(it)) }
            )
        }
        composable(TvRoute.UPDATE_CENTER) {
            UpdateCenterScreen(onBack = { navController.popBackStack() })
        }
        composable(TvRoute.SETTINGS) {
            TvSettingsLayout(
                onNavigate = { navController.navigate(it) },
                onBack = { navController.popBackStack() }
            )
        }
        composable("settings/account") {
            AccountHomeScreen(
                onOpenSection = { navController.navigate("settings/account/$it") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("settings/account/overview") {
            AccountOverviewScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/profiles") {
            ProfileManagementScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/subscription") {
            AccountSubscriptionScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/security") {
            SecurityScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/devices") {
            ConnectedDevicesScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/parental") {
            ParentalControlScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/privacy") {
            PrivacyScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/preferences") {
            WatchPreferencesScreen(onBack = { navController.popBackStack() })
        }
        composable("settings/account/support") {
            AccountHelpScreen(onBack = { navController.popBackStack() })
        }
        composable(TvRoute.PROFILE) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onOpenSettings = { navController.navigate(TvRoute.SETTINGS) },
                onOpenAccount = { navController.navigate("settings/account") },
                onOpenUpdateCenter = { navController.navigate(TvRoute.UPDATE_CENTER) },
                onOpenHelp = { navController.navigate(TvRoute.HELP) },
                onNavigate = { route ->
                    if (route.startsWith("settings/account") || route == TvRoute.UPDATE_CENTER || route == TvRoute.HELP) {
                        navController.navigate(route)
                    } else {
                        navController.navigate(TvRoute.SETTINGS)
                    }
                }
            )
        }
        composable(TvRoute.HELP) {
            HelpHomeScreen(onBack = { navController.popBackStack() })
        }
    }
}
