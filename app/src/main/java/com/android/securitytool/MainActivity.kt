
package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Toast

class MainActivity : Activity() {

    private val dark = Color.rgb(15, 20, 35)
    private val card = Color.rgb(30, 40, 60)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun showDashboard() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(20, 30, 20, 20)
        root.setBackgroundColor(dark)

        val heading = TextView(this)
        heading.text = "BLACK BIRD SECURITY"
        heading.textSize = 25f
        heading.setTextColor(white)
        heading.gravity = Gravity.CENTER
        root.addView(heading)

        val subtitle = TextView(this)
        subtitle.text = "Professional Security Toolkit"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 10, 0, 25)
        root.addView(subtitle)

        val tools = listOf(
            "Network Scanner",
            "IP Scanner",
            "Port Scanner",
            "Wi-Fi Analyzer",
            "Device Information",
            "Security Checker",
            "Scan History",
            "Settings"
        )

        for (tool in tools) {
            val item = TextView(this)
            item.text = "   ◈   $tool"
            item.textSize = 18f
            item.setTextColor(white)
            item.setBackgroundColor(card)
            item.gravity = Gravity.CENTER_VERTICAL
            item.setPadding(15, 20, 15, 20)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            )
            params.setMargins(0, 6, 0, 6)

            root.addView(item, params)

            item.setOnClickListener {
                Toast.makeText(
                    this,
                    "$tool - Coming Soon",
                    Toast.LENGTH_SHORT
                ).show()
            } 
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }
}
