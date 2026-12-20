package com.android.securitytool

import android.app.Activity
import android.os.Bundle
import android.os.Build
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.app.KeyguardManager
import android.provider.Settings
import java.net.Socket
import kotlin.concurrent.thread

class MainActivity : Activity() {

    private val dark = Color.rgb(15,20,35)
    private val card = Color.rgb(30,40,60)
    private val history = mutableListOf<String>()

    private fun dp(v:Int) =
        (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState)
        history.addAll(
            getSharedPreferences("BB",0)
                .getStringSet("history",emptySet())?.toList()
                ?: emptyList()
        )
        home()
    }

    private fun add(root:LinearLayout,text:String,size:Float=17f) {
        val t=TextView(this).apply {
            this.text=text
            textSize=size
            setTextColor(Color.WHITE)
            setPadding(dp(14),dp(14),dp(14),dp(14))
            setBackgroundColor(card)
        }
        val p=LinearLayout.LayoutParams(-1,-2)
        p.setMargins(0,dp(5),0,dp(5))
        root.addView(t,p)
    }

    private fun button(root:LinearLayout,text:String,action:()->Unit) {
        val b=Button(this)
        b.text=text
        b.setOnClickListener { action() }
        root.addView(b)
    }

    private fun input(hint:String):EditText {
        return EditText(this).apply {
            this.hint=hint
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setSingleLine(true)
        }
    }

    private fun page(title:String):LinearLayout {
        return LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL
            setPadding(dp(16),dp(20),dp(16),dp(20))
            setBackgroundColor(dark)
            add(this,title,24f)
        }
    }

    private fun show(root:LinearLayout) {
        val scroll=ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun save(text:String) {
        history.add(0,text)
        while(history.size>30) history.removeAt(history.lastIndex)
        getSharedPreferences("BB",0).edit()
            .putStringSet("history",history.toSet()).apply()
    }

    private fun back(root:LinearLayout) {
        button(root,"BACK TO HOME") { home() }
    }

    private fun home() {
        val root=page("BLACK BIRD SECURITY")
        add(root,"Professional Security Toolkit")

        val tools=listOf(
            "Network Scanner","IP Scanner","Port Scanner",
            "Wi-Fi Analyzer","Device Information",
            "Security Checker","Scan History","Settings"
        )

        tools.forEach { name ->
            button(root,"◈  $name") {
                when(name) {
                    "Network Scanner" -> network()
                    "IP Scanner" -> ip()
                    "Port Scanner" -> ports()
                    "Wi-Fi Analyzer" -> wifi()
                    "Device Information" -> device()
                    "Security Checker" -> security()
                    "Scan History" -> historyPage()
                    "Settings" -> settings()
                }
            }
        }
        show(root)
    }

    private fun network() {
        val root=page("NETWORK SCANNER")
        try {
            val cm=getSystemService(Context.CONNECTIVITY_SERVICE)
                as ConnectivityManager
            val props=cm.getLinkProperties(cm.activeNetwork)
            val caps=cm.getNetworkCapabilities(cm.activeNetwork)

            val type=when {
                caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)==true -> "Wi-Fi"
                caps?.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)==true -> "Mobile Data"
                else -> "Disconnected"
            }

            add(root,"Connection: $type")
            add(root,"IP Address:\n${props?.linkAddresses?.joinToString("\n") ?: "Unavailable"}")
            add(root,"Gateway:\n${props?.routes?.filter{it.isDefaultRoute}?.joinToString("\n") ?: "Unavailable"}")
            add(root,"DNS:\n${props?.dnsServers?.joinToString("\n") ?: "Unavailable"}")
            save("Network checked")
        } catch(e:Exception) {
            add(root,"Network information unavailable: ${e.message}")
        }
        back(root)
        show(root)
    }

    private fun ip() {
        val root=page("IP SCANNER")
        try {
            val cm=getSystemService(Context.CONNECTIVITY_SERVICE)
                as ConnectivityManager
            val props=cm.getLinkProperties(cm.activeNetwork)
            add(root,"Local IP:\n${props?.linkAddresses?.joinToString("\n") ?: "Unavailable"}")
            add(root,"Router:\n${props?.routes?.filter{it.isDefaultRoute}?.joinToString("\n") ?: "Unavailable"}")
            add(root,"This displays your own network information.")
            save("IP checked")
        } catch(e:Exception) {
            add(root,"IP information unavailable")
        }
        back(root)
        show(root)
    }

    private fun ports() {
        val root=page("PORT SCANNER")
        add(root,"Only scan systems you own or have permission to test.")
        val host=input("Your authorized IP address")
        root.addView(host)

        button(root,"SCAN COMMON PORTS") {
            val address=host.text.toString().trim()
            if(address.isEmpty()) {
                Toast.makeText(this,"Enter IP",Toast.LENGTH_SHORT).show()
                return@button
            }
            add(root,"Scanning...")
            thread {
                val result=StringBuilder()
                for(port in listOf(22,53,80,443,8080)) {
                    val status=try {
                        Socket().use {
                            it.connect(java.net.InetSocketAddress(address,port),700)
                        }
                        "OPEN"
                    } catch(e:Exception) {
                        "CLOSED / FILTERED"
                    }
                    result.append("$port : $status\n")
                }
                runOnUiThread {
                    add(root,result.toString())
                    save("Port scan: $address")
                }
            }
        }
        back(root)
        show(root)
    }

    private fun wifi() {
        val root=page("WI-FI ANALYZER")
        try {
            val cm=getSystemService(Context.CONNECTIVITY_SERVICE)
                as ConnectivityManager
            val caps=cm.getNetworkCapabilities(cm.activeNetwork)
            add(root,"Wi-Fi: ${caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)==true}")
            add(root,"Internet: ${caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)==true}")
            add(root,"Validated: ${caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)==true}")
            save("Wi-Fi checked")
        } catch(e:Exception) {
            add(root,"Wi-Fi information unavailable")
        }
        back(root)
        show(root)
    }

    private fun device() {
        val root=page("DEVICE INFORMATION")
        add(root,"Brand: ${Build.BRAND}")
        add(root,"Manufacturer: ${Build.MANUFACTURER}")
        add(root,"Model: ${Build.MODEL}")
        add(root,"Android: ${Build.VERSION.RELEASE}")
        add(root,"SDK: ${Build.VERSION.SDK_INT}")
        add(root,"Device: ${Build.DEVICE}")
        save("Device information viewed")
        back(root)
        show(root)
    }

    private fun security() {
        val root=page("SECURITY CHECKER")
        val km=getSystemService(Context.KEYGUARD_SERVICE)
            as KeyguardManager
        add(root,"Screen Lock: ${if(km.isDeviceSecure) "SECURE" else "NOT SECURE"}")
        val adb=Settings.Global.getInt(contentResolver,Settings.Global.ADB_ENABLED,0)
        add(root,"USB Debugging: ${if(adb==1) "ENABLED" else "DISABLED"}")
        add(root,"Basic checks only. Not a malware scan.")
        save("Security check completed")
        back(root)
        show(root)
    }

    private fun historyPage() {
        val root=page("SCAN HISTORY")
        if(history.isEmpty()) add(root,"No history")
        history.forEach { add(root,it) }
        button(root,"CLEAR HISTORY") {
            history.clear()
            getSharedPreferences("BB",0).edit().remove("history").apply()
            historyPage()
        }
        back(root)
        show(root)
    }

    private fun settings() {
        val root=page("SETTINGS")
        add(root,"BLACK BIRD SECURITY")
        add(root,"Version 1.0")
        button(root,"CLEAR HISTORY") {
            history.clear()
            getSharedPreferences("BB",0).edit().remove("history").apply()
            Toast.makeText(this,"History cleared",Toast.LENGTH_SHORT).show()
        }
        back(root)
        show(root)
    }
}
