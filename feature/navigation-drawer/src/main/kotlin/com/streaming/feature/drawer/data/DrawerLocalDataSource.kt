package com.streaming.feature.drawer.data

class DrawerLocalDataSource {
    private var sidebarExpanded = true
    fun setExpanded(value: Boolean) { sidebarExpanded = value }
    fun isExpanded(): Boolean = sidebarExpanded
}
