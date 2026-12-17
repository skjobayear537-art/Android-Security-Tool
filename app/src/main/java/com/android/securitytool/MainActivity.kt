package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Android Security Tool"
        title.textSize = 26f
        title.setTextColor(Color.BLACK)

        val info = TextView(this)
        info.text = "Welcome to Cybersecurity Learning"
        info.textSize = 18f
        info.setTextColor(Color.DKGRAY)

        layout.addView(title)
        layout.addView(info)

        setContentView(layout)
    }
}
