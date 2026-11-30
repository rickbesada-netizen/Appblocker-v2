package com.example.appblocker

import android.content.Context

// Decides whether an app should be blocked as a "virtual browser" loophole.
// Returns a BlockDecision to show, or null to allow. Only acts when the
// standalone "Block virtual browsers" switch is on.
object VirtualBrowserGuard {

    fun decision(context: Context, pkg: String): BlockDecision? {
        if (!VirtualBrowserStore.isEnabled(context)) return null
        if (pkg == context.packageName) return null

        val isLoophole =
            VirtualBrowserBlocklist.contains(pkg) ||
                // A browser we recognise but whose address bar we can't read is a
                // bypass risk - block it while this option is on.
                (BrowserUrlReader.isKnownBrowserPackage(pkg) &&
                    !BrowserUrlReader.isSupportedBrowser(pkg))

        if (!isLoophole) return null

        return BlockDecision(
            title = "${AppCatalog.label(context, pkg)} is blocked",
            subtitle = "Virtual and unverifiable browsers are blocked so they can't be " +
                "used to get around your blocks. Use Chrome, Firefox, Samsung Internet or Edge."
        )
    }
}
