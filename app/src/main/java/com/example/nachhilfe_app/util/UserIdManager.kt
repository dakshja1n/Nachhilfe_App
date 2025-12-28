package com.example.nachhilfe_app.util

import android.content.Context
import android.content.SharedPreferences
import java.util.UUID
import androidx.core.content.edit

class UserIdManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val userIdKey = "user_id"

    fun getUserId(): String {
        var userId = prefs.getString(userIdKey, null)
        if (userId == null) {
            userId = UUID.randomUUID().toString()
            prefs.edit { putString(userIdKey, userId) }
        }
        return userId
    }
}
