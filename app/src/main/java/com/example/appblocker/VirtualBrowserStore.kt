package com.example.appblocker

import android.content.Context

// Standalone "Block virtual browsers" switch. When on, app-cloners, virtual-
// machine / sandbox apps, and browsers whose address bar can't be read are
// blocked, so they can't be used as a loophole around Strict Mode and block
// lists. Independent of the adult filter. Frozen on by Strict Mode, like the
// other protections.
object VirtualBrowserStore {

    private const val PREFS_NAME = "app_blocker_prefs"
    private const val KEY_ENABLED = "virtual_browser_block_enabled"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isEnabled(context: Context): Boolean = prefs(context).getBoolean(KEY_ENABLED, false)

    fun setEnabled(context: Context, value: Boolean) {
        prefs(context).edit().putBoolean(KEY_ENABLED, value).apply()
    }
}
