package com.llombardi.plugins.alwaysdebug

import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.impl.ActionConfigurationCustomizer

class BlockRunActionConfigurator : ActionConfigurationCustomizer {
    override fun customize(actionManager: ActionManager) {
        val runActions = listOf(
            "Run",
            "RunClass",
            "RunContext"
        )

        for (id in runActions) {
            if (actionManager.getAction(id) != null) {
                actionManager.unregisterAction(id)
                actionManager.registerAction(id, BlockRunAction())
            }
        }
    }
}