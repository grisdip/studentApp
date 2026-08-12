package mx.edu.bachilleres.studentApp.data.persistent

import android.content.Context
import android.content.SharedPreferences

class Shared (context: Context){
    private val prefsName = "mx.edu.bachilleres.studentApp"
    private val passwordKey = "psw_key"
    private val userNameKey = "user_name_key"

    private val sharedPreferences: SharedPreferences = context.getSharedPreferences(prefsName, 0)
    var password: String
        get() = sharedPreferences.getString(passwordKey, "").toString()
        set(value) = sharedPreferences.edit().putString(passwordKey, value).apply()

    var username: String
        get() = sharedPreferences.getString(userNameKey, "").toString()
        set(value) = sharedPreferences.edit().putString(userNameKey, value).apply()

    // True once a user has completed registration (a username was saved).
    val hasAccount: Boolean
        get() = username.isNotBlank()

    fun saveAccount(username: String, hashedPassword: String) {
        this.username = username
        this.password = hashedPassword
    }
}