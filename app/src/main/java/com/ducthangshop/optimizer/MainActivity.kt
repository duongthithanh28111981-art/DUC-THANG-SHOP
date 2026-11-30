package com.ducthangshop.optimizer

import android.app.Activity
import android.os.Bundle
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(210, 25, 42)
    private val dark = Color.rgb(25, 25, 29)

    private val prefs by lazy {
        getSharedPreferences("modes", MODE_PRIVATE)
    }

    private lateinit var touch: Switch
    private lateinit var sensitivity: Switch
    private lateinit var crosshair: Switch
    private lateinit var game: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = red
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(245,245,247))
            setPadding(20,20,20,20)
        }

        val title = TextView(this).apply {
            text = "DUC THANG SHOP"
            textSize = 26f
            setTextColor(red)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "GAMING OPTIMIZER V1"
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0,10,0,20)
        }

        root.addView(subtitle)

        touch = createSwitch(
            root,
            "TỐI ƯU TOUCH",
            "Hỗ trợ chế độ chơi game",
            "touch"
        )

        sensitivity = createSwitch(
            root,
            "TỐI ƯU NHẠY MÀN",
            "Hỗ trợ thiết lập cảm ứng",
            "sensitivity"
        )

        crosshair = createSwitch(
            root,
            "TỐI ƯU TÂM SÚNG",
            "Hỗ trợ tùy chỉnh tâm ngắm",
            "crosshair"
        )

        val label = TextView(this).apply {
            text = "CHỌN TRÒ CHƠI"
            textSize = 17f
            setTextColor(red)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0,25,0,10)
        }

        root.addView(label)

        game = Spinner(this)

        val games = listOf(
            "Free Fire",
            "Free Fire MAX"
        )

        game.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            games
        )

        root.addView(game)

        val apply = Button(this).apply {
            text = "ÁP DỤNG & MỞ GAME"
            setTextColor(Color.WHITE)
            setBackgroundColor(red)

            setOnClickListener {
                applyGame()
            }
        }

        val params = LinearLayout.LayoutParams(
            -1,
            -2
        )

        params.topMargin = 25

        root.addView(apply, params)

        val footer = TextView(this).apply {
            text = "NO ROOT • NO SHIZUKU"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0,20,0,0)
        }

        root.addView(footer)

        val scroll = ScrollView(this)
        scroll.addView(root)

        setContentView(scroll)
    }

    private fun createSwitch(
        root: LinearLayout,
        name: String,
        description: String,
        key: String
    ): Switch {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            setPadding(15,15,15,15)
            elevation = 3f
        }

        val toggle = Switch(this).apply {

            text = name
            textSize = 15f

            isChecked = prefs.getBoolean(key, false)

            setOnCheckedChangeListener { _, checked ->

                prefs.edit()
                    .putBoolean(key, checked)
                    .apply()

                Toast.makeText(
                    this@MainActivity,
                    "$name đã ${if (checked) "BẬT" else "TẮT"}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val desc = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(Color.GRAY)
        }

        card.addView
