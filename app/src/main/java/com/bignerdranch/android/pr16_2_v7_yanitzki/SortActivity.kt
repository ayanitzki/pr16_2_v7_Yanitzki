package com.bignerdranch.android.pr16_2_v7_yanitzki

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class SortActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sort)
        val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        val savedSort = prefs.getString("last_sort", "Не выбрано")
        findViewById<TextView>(R.id.tvResult).text = "Последний выбранный способ:\n$savedSort"
    }
}