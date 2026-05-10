package com.bignerdranch.android.pr16_2_v7_yanitzki

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private val products = arrayOf(
        "Смартфон Samsung",
        "Ноутбук ASUS",
        "Наушники Sony",
        "Планшет Apple",
        "Клавиатура Logitech",
        "Монитор Dell"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listView)
        val btnSettings = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.GoToSort)

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, products)
        listView.adapter = adapter

        btnSettings.setOnClickListener {
            val prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)

            val selectedSort = "По названию (А-Я)"
            prefs.edit().putString("last_sort", selectedSort).apply()

            startActivity(Intent(this, SortActivity::class.java))
        }
    }
}