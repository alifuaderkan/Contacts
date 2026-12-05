package org.fossify.contacts.helpers

import android.content.Context
import androidx.annotation.DrawableRes
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.commons.helpers.TAB_FAVORITES
import org.fossify.commons.helpers.TAB_GROUPS
import org.fossify.contacts.R
import org.fossify.contacts.extensions.config
import org.fossify.contacts.views.IosTabBar

/** The visible tabs in their order, a page index of the main view pager is an index of this list. */
fun Context.getVisibleTabs(tabsMask: Int = config.showTabs) = tabsList.filter { tabsMask and it != 0 }

@DrawableRes
fun getIosTabIcon(tab: Int) = when (tab) {
    TAB_FAVORITES -> R.drawable.ic_ios_tab_favorites
    TAB_GROUPS -> R.drawable.ic_ios_tab_groups
    else -> R.drawable.ic_ios_tab_contacts
}

fun Context.getIosTabLabel(tab: Int): String {
    val stringId = when (tab) {
        TAB_FAVORITES -> org.fossify.commons.R.string.favorites_tab
        TAB_GROUPS -> org.fossify.commons.R.string.groups_tab
        else -> org.fossify.commons.R.string.contacts_tab
    }

    return getString(stringId)
}

/**
 * The items of the bottom tab bar. The dialer is another app, so its Keypad item is an action
 * that opens it instead of a tab, like the Keypad of the iOS Phone app.
 */
fun Context.getIosTabBarItems(tabs: List<Int>, showKeypad: Boolean): List<IosTabBar.Item> {
    val items = tabs.map { tab -> IosTabBar.Item(icon = getIosTabIcon(tab), label = getIosTabLabel(tab)) }
    return if (showKeypad) {
        items + IosTabBar.Item(
            icon = R.drawable.ic_ios_tab_keypad,
            label = getString(R.string.dialpad),
            isAction = true
        )
    } else {
        items
    }
}

fun Context.updateIosTabBarColors(tabBar: IosTabBar) {
    tabBar.setColors(
        active = getProperPrimaryColor(),
        inactive = getIosInactiveColor(),
        background = getIosBarColor(),
        separator = getIosSeparatorColor()
    )
}
