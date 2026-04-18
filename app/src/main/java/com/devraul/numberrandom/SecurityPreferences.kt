package com.devraul.numberrandom

import android.content.Context
import android.content.SharedPreferences

class SecurityPreferences(context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences("NumberRandom", Context.MODE_PRIVATE)

    fun storeString(key: String, value: String){
        preferences.edit().putString(key, value).apply()
    }

    fun getString(key: String): String{
        return preferences.getString(key, "") ?: ""
    }
}