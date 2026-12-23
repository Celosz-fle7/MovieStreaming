package com.streaming.platform.phone.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.streaming.core.designsystem.theme.PrimaryDark
import com.streaming.core.designsystem.theme.SurfaceDark
import com.streaming.core.network.newtv.NewTvSession

private data class PhoneBottomDestination(
    val id: String,
    val label: String,
    val icon: ImageVector,
    val homeTabId: String? = null,
    val route: String = PhoneRoute.HOME
)

// 5-tab mobile bottom navbar: Browse (All), TV Series, Movies, List, Profile
private val bottomDestinations = listOf(
    PhoneBottomDestination("browse", "Browse", Icons.Rounded.Explore, homeTabId = NewTvSession.TAB_ALL, route = PhoneRoute.HOME),
    PhoneBottomDestination("tv", "TV Series", Icons.Rounded.LiveTv, homeTabId = NewTvSession.TAB_SHOW, route = PhoneRoute.HOME),
    PhoneBottomDestination("movie", "Movies", Icons.Rounded.Movie, homeTabId = NewTvSession.TAB_MOVIE, route = PhoneRoute.HOME),
    PhoneBottomDestination("list", "List", Icons.Rounded.Bookmark, route = PhoneRoute.MY_LIST),
    PhoneBottomDestination("profile", "Profile", Icons.Rounded.Person, route = PhoneRoute.PROFILE)
)

@Composable
fun PhoneBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    selectedHomeTab: String = NewTvSession.TAB_ALL,
    onSelectHomeTab: (String) -> Unit = {}
) {
    Surface(
        color = SurfaceDark,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        shadowElevation = 16.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(66.dp)
                .padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomDestinations.forEach { destination ->
                val selected = if (destination.homeTabId != null) {
                    currentRoute == PhoneRoute.HOME && selectedHomeTab == destination.homeTabId
                } else {
                    currentRoute == destination.route
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable {
                            val tab = destination.homeTabId
                            if (tab != null) {
                                onSelectHomeTab(tab)
                            } else {
                                onNavigate(destination.route)
                            }
                        }
                        .padding(vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .width(44.dp)
                            .height(28.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (selected) PrimaryDark.copy(alpha = 0.2f) else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = destination.icon,
                            contentDescription = destination.label,
                            tint = if (selected) PrimaryDark else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                    Text(
                        text = destination.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (selected) PrimaryDark else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
