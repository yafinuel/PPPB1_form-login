package com.example.contactapp

import android.content.Context
import android.content.SharedPreferences

class PrefManager private constructor(context: Context){

    private val sharedPreferences: SharedPreferences

//    object yang bisa diakses yanpa harus init class
    companion object {
        private const val PREF_FILENAME = "AuthAppsPrefs"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"

        @Volatile
        private var instance: PrefManager? = null

        fun getInstance(context: Context): PrefManager {
            return instance?: synchronized(this) {
                instance ?: PrefManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }

    init {
        sharedPreferences = context.getSharedPreferences(PREF_FILENAME, Context.MODE_PRIVATE)
    }

//    buat fungsi untuk menyimpan data status login
    fun setLogginIn(isLoggedIn:Boolean){
        var editor = sharedPreferences.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
        editor.apply()
    }
    //    Fungsi untuk cek apakah user sudah login
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun saveUsername(username: String){
        var editor= sharedPreferences.edit()
//        Update base value
        editor.putString(KEY_USERNAME, username)
        editor.apply()
    }

    fun savePassword(password: String){
        var editor = sharedPreferences.edit()
        editor.putString(KEY_PASSWORD, password)
        editor.apply()
    }

//    Ambil atau baca username
    fun getUsername():String {
        return sharedPreferences.getString(KEY_USERNAME, "")?: ""
    }

    fun getPassword(): String {
        return sharedPreferences.getString(KEY_PASSWORD, "")?: ""
    }
}