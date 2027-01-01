package com.example.mysalah

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*
import java.time.LocalDate

class MainActivity : Activity() {
    private val prayers = listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha")
    private lateinit var prefs: android.content.SharedPreferences
    private lateinit var layout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("salah", MODE_PRIVATE)
        showApp()
    }

    private fun showApp() {
        val today = LocalDate.now()
        layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 40, 30, 30)
            setBackgroundColor(Color.rgb(240, 247, 241))
        }

        val title = TextView(this).apply {
            text = "🌙 My Salah"
            textSize = 30f
            setTextColor(Color.rgb(20, 90, 60))
        }
        layout.addView(title)

        val date = TextView(this).apply {
            text = today.toString()
            textSize = 18f
        }
        layout.addView(date)

        prayers.forEach { prayer ->
            val check = CheckBox(this).apply {
                text = prayer
                textSize = 20f
                isChecked = prefs.getBoolean("${today}_$prayer", false)
                setOnCheckedChangeListener { _, checked ->
                    prefs.edit().putBoolean("${today}_$prayer", checked).apply()
                }
            }
            layout.addView(check)
        }

        val report = TextView(this).apply {
            textSize = 18f
            text = "\n2027 Prayer Report\n\n" +
                prayers.joinToString("\n") { prayer ->
                    val count = (1..365).count { day ->
                        val d = LocalDate.of(2027, 1, 1).plusDays((day - 1).toLong())
                        prefs.getBoolean("${d}_$prayer", false)
                    }
                    "$prayer: $count"
                }
        }
        layout.addView(report)
        setContentView(layout)
    }
}
