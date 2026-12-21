
package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Button
import android.net.ConnectivityManager
import android.content.Context

class MainActivity : Activity() {

    private val dark = Color.rgb(15, 20, 35)
    private val card = Color.rgb(30, 40, 60)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(25, 40, 25, 30)
        layout.setBackgroundColor(dark)

        val title = TextView(this)
        title.text = "BLACK BIRD SECURITY"
        title.textSize = 27f
        title.setTextColor(white)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val tools = listOf(
            "NETWORK SCANNER",
            "DEVICE INFORMATION",
            "WIFI INFORMATION",
            "SECURITY CHECK"
        )

        for (tool in tools) {
            val button = Button(this)
            button.text = tool
            layout.addView(button)
            button.setOnClickListener {
                if (tool == "NETWORK SCANNER") {
                    showNetworkScanner()
                } else {
                    showMessage("$tool - Coming Soon")
                }
            }
        }

        setContentView(layout)
    }

    private fun showNetworkScanner() {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.setBackgroundColor(dark)

        val title = TextView(this)
        title.text = "NETWORK SCANNER"
        title.textSize = 28f
        title.setTextColor(white)
        layout.addView(title)

        val info = TextView(this)
        info.textSize = 18f
        info.setTextColor(white)
        info.setPadding(15, 25, 15, 25)
        info.setBackgroundColor(card)

        try {
            val cm = getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager

            val network = cm.activeNetwork
            val capabilities = cm.getNetworkCapabilities(network)

            info.text = if (network != null && capabilities != null) {
                "NETWORK STATUS: CONNECTED\n\nNetwork information available."
            } else {
                "NETWORK STATUS: DISCONNECTED"
            }

        } catch (e: SecurityException) {
            info.text = "Network permission missing. Please rebuild the APK."
        } catch (e: Exception) {
            info.text = "Network information unavailable: ${e.message}"
        }

        layout.addView(info)

        val back = Button(this)
        back.text = "BACK TO HOME"
        layout.addView(back)
        back.setOnClickListener { showHome() }

        setContentView(layout)
    }

    private fun showMessage(message: String) {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.setBackgroundColor(dark)

        val text = TextView(this)
        text.text = message
        text.textSize = 22f
        text.setTextColor(white)
        layout.addView(text)

        val back = Button(this)
        back.text = "BACK TO HOME"
        layout.addView(back)
        back.setOnClickListener { showHome() }

        setContentView(layout)
    }
}
