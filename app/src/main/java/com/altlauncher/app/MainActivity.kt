package com.altlauncher.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.graphics.Typeface
import android.content.pm.ActivityInfo
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(5, 11, 29)
    private val panel = Color.rgb(9, 18, 43)
    private val line = Color.rgb(38, 53, 88)
    private val purple = Color.rgb(112, 28, 245)
    private val blue = Color.rgb(0, 139, 255)
    private val cyan = Color.rgb(39, 215, 244)
    private var selectedVersion = "1.21.1"
    private var selectedLoader = "Fabric"
    private var selectedPage = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        showHome()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, stroke: Int = line, radius: Float = 22f): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius.toInt()).toFloat()
            setStroke(dp(1), stroke)
        }

    private fun label(value: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) setTypeface(typeface, Typeface.BOLD)
            maxLines = 1
        }

    private fun actionButton(value: String, active: Boolean = false, onClick: () -> Unit): TextView =
        TextView(this).apply {
            text = value
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(dp(5), dp(5), dp(5), dp(5))
            background = rounded(if (active) Color.rgb(42, 20, 112) else panel,
                if (active) blue else line, 16f)
            setOnClickListener { onClick() }
        }

    private fun row(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
    }

    private fun column(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
    }

    private fun add(parent: LinearLayout, child: View, width: Int, height: Int, weight: Float = 0f) {
        val w = if (width > 0) dp(width) else width
        val h = if (height > 0) dp(height) else height
        parent.addView(child, LinearLayout.LayoutParams(w, h, weight))
    }

    private fun showHome() {
        val root = column().apply {
            setPadding(dp(8), dp(7), dp(8), dp(7))
            setBackgroundColor(bg)
        }

        val header = row().apply {
            background = rounded(panel)
            setPadding(dp(9), dp(3), dp(9), dp(3))
        }
        add(header, label("A", 27f, cyan, true), 34, 38)
        add(header, label("ALT LAUNCHER", 16f, Color.WHITE, true), 136, 38)
        add(header, label("│   Player", 13f, Color.LTGRAY), 90, 38)
        val spacer = View(this)
        add(header, spacer, 0, 1, 1f)
        add(header, label("● READY", 12f, cyan, true), 70, 38)
        add(root, header, ViewGroup.LayoutParams.MATCH_PARENT, 44)

        val body = row().apply { setPadding(0, dp(7), 0, dp(4)) }
        val left = column().apply {
            background = rounded(panel)
            setPadding(dp(4), dp(5), dp(4), dp(5))
        }
        listOf("⌂\nHome", "▱\nVersions", "✣\nMods", "♟\nAccounts", "⚙\nSettings").forEach { item ->
            val page = item.substringAfter("\n")
            add(left, actionButton(item, selectedPage == page) {
                selectedPage = page
                if (page == "Versions") showVersions()
                else if (page == "Accounts") showAccount()
                else if (page == "Settings") showSettings()
                else if (page == "Mods") showSimplePage("MODS", "Import and manage your Minecraft mods.")
                else showHome()
            }, ViewGroup.LayoutParams.MATCH_PARENT, 32)
        }
        add(body, left, 60, ViewGroup.LayoutParams.MATCH_PARENT)

        val center = column().apply {
            setPadding(dp(8), 0, dp(8), 0)
            background = rounded(Color.rgb(7, 14, 34), line, 20f)
        }
        add(center, label("♛  Player", 17f, cyan, true), ViewGroup.LayoutParams.MATCH_PARENT, 36)
        add(center, SkinPreview(), ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
        add(body, center, 0, ViewGroup.LayoutParams.MATCH_PARENT, 1f)

        val right = column().apply {
            background = rounded(panel)
            setPadding(5, 7, 5, 7)
        }
        listOf("⇩\nImport", "▽\nHUD", "▷\nProfiles", "♧\nSkins").forEach { item ->
            val title = item.substringAfter("\n")
            add(right, actionButton(item) {
                showSimplePage(title.uppercase(), "$title tools will appear here.")
            }, ViewGroup.LayoutParams.MATCH_PARENT, 39)
        }
        add(body, right, 104, ViewGroup.LayoutParams.MATCH_PARENT)
        add(root, body, ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)

        val bottom = row()
        add(bottom, actionButton("$selectedVersion  ⌄") { showVersions() }, 104, 40)
        add(bottom, actionButton("⌄") {
            selectedVersion = if (selectedVersion == "1.21.1") "1.21.4" else "1.21.1"
            showHome()
        }, 38, 40)
        add(bottom, actionButton("☷") {
            selectedLoader = if (selectedLoader == "Fabric") "Forge" else "Fabric"
            showHome()
        }, 52, 48)
        add(bottom, actionButton("◆  $selectedLoader     │     Java 21") {
            selectedLoader = if (selectedLoader == "Fabric") "Forge" else "Fabric"
            showHome()
        }, 145, 40)
        val bottomSpace = View(this)
        add(bottom, bottomSpace, 0, 1, 1f)
        val play = TextView(this).apply {
            text = "▶   PLAY"
            textSize = 20f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                intArrayOf(purple, blue)
            ).apply { cornerRadius = dp(22).toFloat() }
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Minecraft runtime is not connected yet.", Toast.LENGTH_LONG).show()
            }
        }
        add(bottom, play, 170, 46)
        add(root, bottom, ViewGroup.LayoutParams.MATCH_PARENT, 50)
        setContentView(root)
    }

    private inner class SkinPreview : View(this) {
        private val p = Paint(Paint.ANTI_ALIAS_FLAG)
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val cx = width / 2f
            val unit = (height / 8.5f).coerceAtMost(width / 8.5f).coerceAtLeast(dp(10).toFloat())
            fun block(x: Float, y: Float, w: Float, h: Float, color: Int) {
                p.color = color
                canvas.drawRect(x, y, x + w, y + h, p)
            }
            val top = height * .12f
            val skin = Color.rgb(235, 184, 151)
            val black = Color.rgb(19, 25, 39)
            val blueC = Color.rgb(0, 116, 255)
            block(cx-unit, top, unit*2, unit*2, black)
            block(cx-unit*.72f, top+unit*1.2f, unit*.55f, unit*.3f, blueC)
            block(cx+unit*.2f, top+unit*1.2f, unit*.55f, unit*.3f, blueC)
            block(cx-unit*.25f, top+unit*1.55f, unit*.5f, unit*.45f, skin)
            block(cx-unit*1.35f, top+unit*2, unit*2.7f, unit*2.8f, black)
            block(cx-unit*.18f, top+unit*2.1f, unit*.36f, unit*1.8f, blueC)
            block(cx-unit*1.75f, top+unit*2.3f, unit*.4f, unit*2.1f, blueC)
            block(cx+unit*1.35f, top+unit*2.3f, unit*.4f, unit*2.1f, blueC)
            block(cx-unit*.95f, top+unit*4.8f, unit*.8f, unit*2.2f, black)
            block(cx+unit*.15f, top+unit*4.8f, unit*.8f, unit*2.2f, black)
            block(cx-unit*.95f, top+unit*6.6f, unit*.8f, unit*.35f, blueC)
            block(cx+unit*.15f, top+unit*6.6f, unit*.8f, unit*.35f, blueC)
        }
    }

    private fun showVersions() {
        val root = column().apply { setPadding(dp(18), dp(14), dp(18), dp(14)); setBackgroundColor(bg) }
        root.addView(label("VERSIONS", 24f, Color.WHITE, true))
        listOf("1.21.1", "1.21.4", "1.20.1").forEach { v ->
            root.addView(actionButton("Minecraft $v", selectedVersion == v) {
                selectedVersion = v
                showHome()
            }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)).apply { setMargins(0, dp(5), 0, dp(5)) })
        }
        root.addView(actionButton("Back to Home") { showHome() })
        setContentView(root)
    }

    private fun showAccount() = showSimplePage("ACCOUNTS", "Microsoft sign-in will use the official secure OAuth flow.")
    private fun showSettings() = showSimplePage("SETTINGS", "Launcher preferences and display settings.")
    private fun showSimplePage(title: String, description: String) {
        val root = column().apply { setPadding(24, 18, 24, 18); setBackgroundColor(bg) }
        root.addView(label(title, 24f, Color.WHITE, true))
        root.addView(label(description, 14f, Color.LTGRAY))
        root.addView(actionButton("Back to Home") { selectedPage = "Home"; showHome() })
        setContentView(root)
    }
}
