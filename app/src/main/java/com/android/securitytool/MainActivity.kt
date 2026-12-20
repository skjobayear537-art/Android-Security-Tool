
package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.content.Context

class MainActivity : Activity() {

    private val dark = Color.rgb(15, 20, 35)
    private val card = Color.rgb(30, 40, 60)

    private fun dp(v: Int) =
        (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun addItem(root: LinearLayout, text: String): TextView {
        val item = TextView(this).apply {
            this.text = text
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(18), dp(16), dp(18))
            setBackgroundColor(card)
        }

        val params = LinearLayout.LayoutParams(-1, -2)
        params.setMargins(0, dp(6), 0, dp(6))
        root.addView(item, params)
        return item
    }

    private fun showDashboard() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(dp(16), dp(24), dp(16), dp(20))
        root.setBackgroundColor(dark)

        addItem(root, "BLACK BIRD SECURITY")
        addItem(root, "Professional Security Toolkit")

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
            val item = addItem(root, "◈   $tool")
            item.setOnClickListener {
                if (tool == "Network Scanner") {
                    showNetworkScanner()
                } else {
                    showComingSoon(tool)
                }
            }
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showComingSoon(tool: String) {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(dp(16), dp(24), dp(16), dp(20))
        root.setBackgroundColor(dark)

        addItem(root, tool)
        addItem(root, "This feature is under development.")

        addItem(root, "← BACK").setOnClickListener {
            showDashboard()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showNetworkScanner() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(dp(16), dp(24), dp(16), dp(20))
        root.setBackgroundColor(dark)

        addItem(root, "NETWORK SCANNER")
        addItem(root, "Network Information")

        try {
            val cm = getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager

            val network = cm.activeNetwork
            val caps = cm.getNetworkCapabilities(network)
            val props = cm.getLinkProperties(network)

            val connection = when {
                caps?.hasTransport(
                    NetworkCapabilities.TRANSPORT_WIFI
                ) == true -> "Wi-Fi"

                caps?.hasTransport(
                    NetworkCapabilities.TRANSPORT_CELLULAR
                ) == true -> "Mobile Data"

                else -> "Disconnected / Other"
            }

            addItem(root, "Connection: $connection")

            val ips = props?.linkAddresses
                ?.map { it.address.hostAddress }
                ?: emptyList()

            addItem(
                root,
                "Local IP:\n${ips.joinToString("\n").ifEmpty { "Not available" }}"
            )

            val gateway = props?.routes
                ?.filter { it.isDefaultRoute }
                ?.mapNotNull { it.gateway?.hostAddress }
                ?: emptyList()

            addItem(
                root,
                "Gateway:\n${gateway.joinToString("\n").ifEmpty { "Not available" }}"
            )

            val dns = props?.dnsServers
                ?.mapNotNull { it.hostAddress }
                ?: emptyList()

            addItem(
                root,
                "DNS:\n${dns.joinToString("\n").ifEmpty { "Not available" }}"
            )

        } catch (e: Exception) {
            addItem(root, "Network information unavailable.")
        }

        addItem(root, "← BACK TO HOME").setOnClickListener {
            showDashboard()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }
}
