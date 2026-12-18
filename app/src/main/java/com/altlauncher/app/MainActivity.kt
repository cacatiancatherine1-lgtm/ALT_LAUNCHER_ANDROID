package com.altlauncher.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 27)
    private val purple = Color.rgb(121, 44, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun base(): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(bg)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

    private fun text(
        value: String,
        size: Float,
        color: Int = Color.WHITE,
        bold: Boolean = false
    ): TextView = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
        gravity = Gravity.CENTER
        setPadding(8, 12, 8, 12)
    }

    private fun button(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
            setOnClickListener { action() }
        }

    private fun showHome() {
        val root = base()
        root.addView(text("✦ ALT LAUNCHER", 24f, Color.rgb(174, 137, 255), true))
        root.addView(text("ANDROID NATIVE FOUNDATION · v1.7", 11f, Color.LTGRAY))
        root.addView(text("PLAYER", 13f, Color.CYAN, true))
        root.addView(text("Your Minecraft launcher workspace", 18f, Color.WHITE, true))
        root.addView(text("Purple × Electric Blue", 13f, Color.LTGRAY))
        root.addView(button("▶  PLAY", ::showNotReady))
        root.addView(button("Versions", ::showVersions))
        root.addView(button("Microsoft Account", ::showAccount))
        root.addView(button("Settings", ::showSettings))
        root.addView(text("Preview foundation only. Game engine is not connected.", 11f, Color.LTGRAY))
        setContentView(root)
    }

    private fun showVersions() {
        val root = base()
        root.addView(text("VERSIONS", 23f, Color.WHITE, true))
        root.addView(text("Version selection UI foundation", 13f, Color.LTGRAY))
        listOf("1.21.11", "1.21.10", "1.21.8", "1.20.1").forEach { version ->
            root.addView(button("Minecraft $version") {
                Toast.makeText(this, "$version selected for preview", Toast.LENGTH_SHORT).show()
            })
        }
        root.addView(button("Back", ::showHome))
        setContentView(root)
    }

    private fun showAccount() {
        val root = base()
        root.addView(text("MICROSOFT ACCOUNT", 22f, Color.WHITE, true))
        root.addView(text("Secure sign-in will use Microsoft's official authentication flow.", 14f, Color.LTGRAY))
        root.addView(button("Connect Microsoft (not active yet)") {
            Toast.makeText(this, "OAuth setup and app registration are required first.", Toast.LENGTH_LONG).show()
        })
        root.addView(text("Never type your Microsoft password into a custom launcher form.", 12f, Color.CYAN))
        root.addView(button("Back", ::showHome))
        setContentView(root)
    }

    private fun showSettings() {
        val root = base()
        root.addView(text("SETTINGS", 23f, Color.WHITE, true))
        root.addView(text("Runtime, memory and storage settings will be added after Android runtime integration.", 14f, Color.LTGRAY))
        root.addView(button("Back", ::showHome))
        setContentView(root)
    }

    private fun showNotReady() {
        Toast.makeText(this, "Minecraft Java runtime is not connected yet.", Toast.LENGTH_LONG).show()
    }
}
