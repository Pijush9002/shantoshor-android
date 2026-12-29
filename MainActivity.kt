package com.pijush.shantoshor

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/**
 * Simple zero-clutter setup guide & quick offline tester for ShantoShor.
 * Branded under Pijush Chakraborty.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dp = resources.displayMetrics.density
        fun Int.px(): Int = (this * dp).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24.px(), 32.px(), 24.px(), 32.px())
            setBackgroundColor(Color.parseColor("#F5F0E8"))
        }

        val heading = TextView(this).apply {
            text = "শান্ত স্বর • Pijush Chakraborty"
            textSize = 22f
            paint.isFakeBoldText = true
            setTextColor(Color.parseColor("#1E3A30"))
        }
        val sub = TextView(this).apply {
            text = "হোয়াটসঅ্যাপে ব্যবহার করার নিয়ম:\n\n১) হোয়াটসঅ্যাপের চ্যাট বক্সে আপনার রাগী কথাটি লিখুন।\n২) লেখাটি ধরে Select All করুন।\n৩) Copy / Paste-এর পাশেই \"শান্ত স্বর\" অপশনে ট্যাপ করুন।\n৪) পছন্দের শান্ত ভার্সনটিতে ট্যাপ করলেই লেখাটি সাথে সাথে বদলে যাবে!"
            textSize = 15f
            setTextColor(Color.parseColor("#1C1917"))
            setPadding(0, 14.px(), 0, 20.px())
            setLineSpacing(6f * dp, 1.0f)
        }
        val testCard = EditText(this).apply {
            hint = "এখানে লিখে সিলেক্ট করে পরীক্ষা করুন..."
            setText("আপনার মাথা খারাপ নাকি! ছুটির দিনে বারবার কল করছেন কেন?")
            textSize = 15f
            setTextColor(Color.parseColor("#1C1917"))
            setPadding(16.px(), 16.px(), 16.px(), 16.px())
            background = GradientDrawable().apply {
                setColor(Color.parseColor("#FFFDFA"))
                cornerRadius = 14f * dp
                setStroke(1.px(), Color.parseColor("#DCD2C3"))
            }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        val privacyNote = TextView(this).apply {
            text = "🔒 ১০০% অফলাইন ও নিরাপদ: কোনো ইন্টারনেট পারমিশন নেই, কোনো ডাটা সার্ভারে যায় না।"
            textSize = 12f
            setTextColor(Color.parseColor("#635B52"))
            setPadding(0, 18.px(), 0, 0)
        }

        root.addView(heading)
        root.addView(sub)
        root.addView(testCard)
        root.addView(privacyNote)

        setContentView(ScrollView(this).apply { addView(root) })
    }
}
