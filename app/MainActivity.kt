package com.elauncher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.view.ViewGroup
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var clock: TextView
    private lateinit var date: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(20, 20, 25)
        window.navigationBarColor = Color.rgb(20, 20, 25)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(20, 20, 25))
        }

        clock = TextView(this).apply {
            textSize = 64f
            setTextColor(Color.WHITE)
            typeface = Typeface.create(
                "sans-serif-light",
                Typeface.NORMAL
            )
            gravity = Gravity.CENTER
        }

        date = TextView(this).apply {
            textSize = 17f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(clock)
        layout.addView(date)

        setContentView(layout)

        updateClock()
    }

    private fun updateClock() {
        clock.text = SimpleDateFormat(
            "hh:mm",
            Locale.getDefault()
        ).format(Date())

        date.text = SimpleDateFormat(
            "EEEE, dd MMMM",
            Locale.getDefault()
        ).format(Date())
    }
}
