package com.goldai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private val bg = Color.rgb(15, 18, 25)
    private val gold = Color.rgb(230, 180, 65)
    private val white = Color.WHITE
    private val gray = Color.rgb(160, 165, 175)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(20, 28, 20, 24)

        scroll.addView(root)
        setContentView(scroll)

        addText(root, "GoldAI", 32f, gold, true)
        addText(root, "XAUUSD AI ASSISTANT", 13f, gray)

        addSpace(root, 24)
        addText(root, "● DEMO MODE — НЕТ LIVE-ДАННЫХ", 15f, gold, true)

        addSpace(root, 22)
        addText(root, "КОТИРОВКИ БРОКЕРОВ", 17f, white, true)

        addCard(root, "EXNESS", "Нет подключения")
        addCard(root, "JUSTMARKETS", "Нет подключения")

        addSpace(root, 22)
        addText(root, "ТОРГОВЫЙ СИГНАЛ", 17f, white, true)
        addCard(root, "NO TRADE", "Ожидание подключения реальных котировок")

        addSpace(root, 22)
        addText(root, "ТАЙМФРЕЙМЫ", 17f, white, true)
        addText(root, "M1     M5     M15     H1     H4", 18f, gold, true)

        addSpace(root, 22)
        addText(root, "NEWS AI", 17f, white, true)
        addCard(root, "НОВОСТИ", "Ожидание подключения экономического календаря")

        addSpace(root, 26)
        addText(
            root,
            "GoldAI — аналитический помощник для XAUUSD. " +
                "Данные пока не подключены. Это демонстрационный интерфейс, " +
                "а не торговая рекомендация.",
            13f,
            gray
        )
    }

    private fun addText(
        parent: LinearLayout,
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) {
        val view = TextView(this)
        view.text = value
        view.textSize = size
        view.setTextColor(color)
        if (bold) view.setTypeface(null, android.graphics.Typeface.BOLD)
        parent.addView(view)
    }

    private fun addSpace(parent: LinearLayout, height: Int) {
        val space = TextView(this)
        space.height = height
        parent.addView(space)
    }

    private fun addCard(parent: LinearLayout, title: String, subtitle: String) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(16, 16, 16, 16)
        card.setBackgroundColor(Color.rgb(29, 34, 45))

        val heading = TextView(this)
        heading.text = title
        heading.textSize = 18f
        heading.setTextColor(gold)
        heading.setTypeface(null, android.graphics.Typeface.BOLD)

        val description = TextView(this)
        description.text = subtitle
        description.textSize = 14f
        description.setTextColor(white)
        description.setPadding(0, 8, 0, 0)

        card.addView(heading)
        card.addView(description)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 10, 0, 0)
        parent.addView(card, params)
    }
}
