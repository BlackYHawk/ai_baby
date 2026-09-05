package com.aibaby

import com.aibaby.modules.BuglyModule
import com.aibaby.modules.DBModule
import com.aibaby.modules.PushModule

/**
 * App bootstrap. The host application (Android wrapper) is responsible
 * for instantiating the Kuikly Compose runtime and loading the [com.aibaby.pages.HomePage]
 * entry point. This object exposes the cross-platform initialisation
 * sequence the host invokes before composing the first page.
 */
object App {
    fun bootstrap(ctx: Any) {
        DBModule.init(ctx)
        BuglyModule.init(ctx, appId = "stub-app-id")
        PushModule.init(ctx)
    }
}
