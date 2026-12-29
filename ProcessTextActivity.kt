package com.pijush.shantoshor

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/**
 * Pops up directly inside WhatsApp (or any app) when the user selects text
 * and taps "শান্ত স্বর" right next to Copy / Paste.
 * Replaces the selected text immediately if the input box is editable!
 */
class ProcessTextActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rawText = intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString().orEmpty()
        val isReadOnly = intent.getBooleanExtra(Intent.EXTRA_PROCESS_TEXT_READONLY, false)

        if (rawText.isBlank()) {
            finish()
            return
        }

        val result = ShantoShorEngine.process(rawText)
        val dp = resources.displayMetrics.density
        fun Int.px(): Int = (this * dp).toInt()

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20.px(), 18.px(), 20.px(), 18.px())
            background = GradientDrawable().apply {
                setColor(Color.parseColor("#FFFDFA"))
                cornerRadius = 20f * dp
                setStroke(1.px(), Color.parseColor("#DCD2C3"))
            }
        }

        // Header
        val title = TextView(this).apply {
            text = "শান্ত স্বর • Pijush Chakraborty"
            textSize = 15f
            setTextColor(Color.parseColor("#1E3A30"))
            paint.isFakeBoldText = true
        }
        val heatBadge = TextView(this).apply {
            text = "রাগের তাপমাত্রা: ${result.heatScore}% → ${result.safeScore}%  |  ${result.warningText}"
            textSize = 12f
            setTextColor(Color.parseColor("#B4533C"))
            setPadding(0, 6.px(), 0, 12.px())
        }
        card.addView(title)
        card.addView(heatBadge)

        fun addOption(label: String, accentHex: String, bodyText: String) {
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(14.px(), 12.px(), 14.px(), 12.px())
                background = GradientDrawable().apply {
                    setColor(Color.parseColor("#FAF7F2"))
                    cornerRadius = 14f * dp
                    setStroke(1.px(), Color.parseColor(accentHex))
                }
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply { bottomMargin = 10.px() }
                isClickable = true
                isFocusable = true
                setOnClickListener { applyChoice(bodyText, isReadOnly) }
            }

            val lblView = TextView(this).apply {
                text = label
                textSize = 11f
                paint.isFakeBoldText = true
                setTextColor(Color.parseColor(accentHex))
            }
            val txtView = TextView(this).apply {
                text = bodyText
                textSize = 14f
                setTextColor(Color.parseColor("#1C1917"))
                setPadding(0, 4.px(), 0, 0)
            }
            box.addView(lblView)
            box.addView(txtView)
            card.addView(box)
        }

        val (l1, l2, l3) = when (result.detectedLang) {
            "hi" -> Triple("नरम और आत्मीय (टैप करें)", "विनम्र पर दृढ़ (टैप करें)", "छोटा और सीधा (टैप करें)")
            "en" -> Triple("Warm & Empathetic (Tap to replace)", "Firm & Respectful (Tap to replace)", "Short & Direct (Tap to replace)")
            else -> Triple("নরম ও আন্তরিক (ট্যাপ করে বদলান)", "ভদ্র কিন্তু দৃঢ় (ট্যাপ করে বদলান)", "ছোট ও সরাসরি (ট্যাপ করে বদলান)")
        }

        addOption(l1, "#1E3A30", result.soft)
        addOption(l2, "#9A7440", result.firm)
        addOption(l3, "#635B52", result.short)

        val scroll = ScrollView(this).apply { addView(card) }
        setContentView(scroll)

        window?.apply {
            setLayout(
                (resources.displayMetrics.widthPixels * 0.92).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setGravity(Gravity.CENTER)
        }
    }

    private fun applyChoice(replacement: String, isReadOnly: Boolean) {
        if (!isReadOnly) {
            val out = Intent().putExtra(Intent.EXTRA_PROCESS_TEXT, replacement)
            setResult(RESULT_OK, out)
        } else {
            val cb = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            cb.setPrimaryClip(ClipData.newPlainText("ShantoShor", replacement))
            Toast.makeText(this, "শান্ত মেসেজটি কপি করা হয়েছে!", Toast.LENGTH_SHORT).show()
        }
        finish()
    }
}
