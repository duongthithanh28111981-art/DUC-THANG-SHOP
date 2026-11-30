package com.ducthangshop.optimizer

import android.app.Activity
import android.os.Bundle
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

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = red
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(245, 245, 247))
            setPadding(dp(20), dp(20), dp(20), dp(20))
        }

        val title = TextView(this).apply {
            text = "DUC THANG SHOP"
            textSize = 27f
            setTextColor(red)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "GAMING OPTIMIZER V1.1"
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(20))
        }

        root.addView(subtitle)

        val banner = TextView(this).apply {
            text = "WELCOME TO DUC THANG SHOP"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setPadding(dp(12), dp(15), dp(12), dp(15))
            setBackgroundColor(dark)
        }

        root.addView(banner)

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
            setPadding(0, dp(25), 0, dp(10))
        }

        root.addView(label)

        game = Spinner(this)

        val games = listOf(
            "Free Fire Việt Nam",
            "Free Fire MAX"
        )

        game.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            games
        )

        root.addView(game)

        val applyButton = Button(this).apply {
            text = "ÁP DỤNG & MỞ GAME"
            textSize = 15f
            setTextColor(Color.WHITE)
            setBackgroundColor(red)

            setOnClickListener {
                applyGame()
            }
        }

        val buttonParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        buttonParams.topMargin = dp(25)

        root.addView(applyButton, buttonParams)

        val footer = TextView(this).apply {
            text = "NO ROOT • NO SHIZUKU"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, 0)
        }

        root.addView(footer)

        val note = TextView(this).apply {
            text = "Các chế độ quản lý trong ứng dụng, không trực tiếp thay đổi thông số cảm ứng hoặc tâm ngắm của game."
            textSize = 11f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, 0)
        }

        root.addView(note)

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
            setPadding(dp(15), dp(15), dp(15), dp(15))
            elevation = dp(3).toFloat()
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

        card.addView(toggle)
        card.addView(desc)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.topMargin = dp(15)

        root.addView(card, params)

        return toggle
    }

    private fun applyGame() {

        touch.isChecked = true
        sensitivity.isChecked = true
        crosshair.isChecked = true

        val packageName = when (game.selectedItemPosition) {
            0 -> "com.garena.ffvn"
            1 -> "com.dts.freefiremax"
            else -> "com.garena.ffvn"
        }

        val launchIntent =
            packageManager.getLaunchIntentForPackage(packageName)

        if (launchIntent != null) {

            Toast.makeText(
                this,
                "ĐÃ BẬT 3 CHẾ ĐỘ! ĐANG MỞ GAME",
                Toast.LENGTH_LONG
            ).show()

            startActivity(launchIntent)

        } else {

            Toast.makeText(
                this,
                "KHÔNG TÌM THẤY GAME! HÃY KIỂM TRA CÀI ĐẶT.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
