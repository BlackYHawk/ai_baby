package com.aibaby.pages

import com.aibaby.navigation.AppNavigation
import com.tencent.kuikly.compose.ComposeContainer
import com.tencent.kuikly.compose.setContent
import com.tencent.kuikly.core.annotations.Page

/**
 * Kuikly entry point. The Compose host renders the full [AppNavigation]
 * stack including tab bar and all screens.
 */
@Page("HomePage")
class HomePage : ComposeContainer() {
    override fun willInit() {
        super.willInit()
        setContent { AppNavigation(scope = this) }
    }
}
