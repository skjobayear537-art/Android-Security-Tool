package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Toast

class MainActivity : Activity() {

    private val dark = Color.rgb(15, 20, 35)
    private val card = Color.rgb(30, 40, 60)
    private val white = Color.WHITE

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun showDashboard() {

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(dp(16), dp(24), dp(16), dp(20))
        root.setBackgroundColor(dark)

        val heading = TextView(this).apply {
            text = "BLACK BIRD SECURITY"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(8))
        }

        root.addView(
            heading,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        val subtitle = TextView(this).apply {
            text = "Professional Security Toolkit"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(5), 0, dp(25))
        }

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

            val item = TextView(this).apply {
                text = "   ◈   $tool"
                textSize = 18f
                setTextColor(white)
                setBackgroundColor(card)
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(16), dp(16), dp(16), dp(16))
                minHeight = dp(64)
            }

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )

            params.setMargins(0, dp(6), 0, dp(6))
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
        scroll.setFillViewport(true)
        scroll.setBackgroundColor(dark)
        scroll.addView(root)

        setContentView(scroll)
    }
}
