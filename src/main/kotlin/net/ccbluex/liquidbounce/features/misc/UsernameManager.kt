/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2025 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.features.misc

import net.ccbluex.liquidbounce.config.ConfigSystem
import net.ccbluex.liquidbounce.config.types.nesting.Configurable
import net.ccbluex.liquidbounce.event.EventListener
import net.ccbluex.liquidbounce.event.events.SessionEvent
import net.ccbluex.liquidbounce.event.handler
import net.ccbluex.liquidbounce.utils.client.logger
import net.ccbluex.liquidbounce.utils.client.mc

/**
 * Username Manager
 *
 * Automatically saves and restores the last used username
 */
object UsernameManager : Configurable("Username"), EventListener {

    var lastUsername by text("LastUsername", "")
        .doNotIncludeAlways()

    init {
        ConfigSystem.root(this)
    }

    /**
     * Restore the last used username on startup
     */
    fun restoreUsername() {
        if (lastUsername.isNotEmpty() && lastUsername != mc.session.username) {
            logger.info("Restoring last username: $lastUsername")
            AccountManager.loginCrackedAccount(lastUsername, online = false)
        }
    }

    /**
     * Save username when session changes
     */
    @Suppress("unused")
    private val sessionHandler = handler<SessionEvent> { event ->
        val username = event.session.username
        if (username.isNotEmpty() && username != lastUsername) {
            lastUsername = username
            ConfigSystem.storeConfigurable(this@UsernameManager)
            logger.info("Saved username: $username")
        }
    }

}
