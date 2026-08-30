/*
    LibrePods - AirPods liberated from Apple’s ecosystem
    Copyright (C) 2025 LibrePods contributors

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/

package me.kavishdevar.librepods.services

import android.service.notification.NotificationListenerService

/**
 * Holds no notification-handling logic of its own; its only purpose is to be an enabled
 * NotificationListenerService component, which is what MediaSessionManager.getActiveSessions()
 * requires in order to read other apps' playback state (used for automatic ANC/Transparency
 * switching based on media playback).
 */
class MediaSessionListenerService : NotificationListenerService()
