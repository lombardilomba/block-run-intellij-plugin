package com.llombardi.plugins.alwaysdebug

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.ui.Messages

class BlockRunAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        Messages.showInfoMessage(
            "Run has been disabled. Real developers only use Debug.",
            "Run Blocked"
        )
    }

    override fun update(e: AnActionEvent) {
        e.presentation.isEnabled = false
    }

    override fun getActionUpdateThread(): ActionUpdateThread {
        return ActionUpdateThread.EDT
    }
}