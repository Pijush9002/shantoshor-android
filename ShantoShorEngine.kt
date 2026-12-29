package com.pijush.shantoshor

/**
 * ShantoShor Local Privacy-First Engine by Pijush Chakraborty.
 * Runs 100% offline on the device — zero data ever leaves WhatsApp or your phone.
 */
object ShantoShorEngine {

    data class RewriteResult(
        val detectedLang: String,
        val heatScore: Int,
        val safeScore: Int,
        val warningText: String,
        val soft: String,
        val firm: String,
        val short: String
    )

    private val triggers = listOf(
        "মাথা খারাপ" to 28,
        "গোলাম" to 26,
        "ফালতু" to 24,
        "চালাকি" to 20,
        "সবসময়" to 14,
        "কখনোই" to 14,
        "বারবার" to 12,
        "পাগল" to 25,
        "তুই" to 12,
        "दिमाग खराब" to 28,
        "गुलाम" to 26,
        "चालाकी" to 20,
        "हमेशा" to 14,
        "बार-बार" to 12,
        "बंद करो" to 14,
        "ridiculous" to 22,
        "stupid" to 28,
        "crazy" to 24,
        "slave" to 25,
        "never" to 14,
        "always" to 12,
        "stop" to 12,
        "idiot" to 30,
        "shut up" to 28
    )

    fun sanitize(input: String): String =
        input.replace(Regex("[\\u0000-\\u0008\\u000B\\u000C\\u000E-\\u001F\\u007F]"), "")
            .trim()
            .take(1200)

    fun detectLanguage(text: String): String {
        if (text.any { it in '\u0980'..'\u09FF' }) return "bn"
        if (text.any { it in '\u0900'..'\u097F' }) return "hi"
        return "en"
    }

    fun process(rawInput: String): RewriteResult {
        val text = sanitize(rawInput)
        val lower = text.lowercase()
        val lang = detectLanguage(text)

        var score = 0
        for ((word, weight) in triggers) {
            if (lower.contains(word.lowercase())) score += weight
        }
        val excl = text.count { it == '!' }
        if (excl > 0) score += (excl * 8).coerceAtMost(22)
        if (text.length > 10 && score == 0) score = 14
        val heat = score.coerceAtMost(98)
        val safe = (heat * 0.2).toInt().coerceIn(8, 20)

        val hasCall = Regex("কল|ফোন|कॉल|फोन|call|phone").containsMatchIn(lower)
        val hasHoliday = Regex("ছুটি|রবিবার|छुट्टी|weekend|holiday|sunday").containsMatchIn(lower)
        val hasMoney = Regex("টাকা|ধার|ভাড়া|किराया|पैसे|उधार|rent|money|pay|taka").containsMatchIn(lower)

        return when (lang) {
            "bn" -> {
                val (s, f, sh) = when {
                    hasCall || hasHoliday -> Triple(
                        "আমি আজ ছুটিতে আছি এবং ব্যক্তিগত কাজে ব্যস্ত থাকায় এখন কল ধরতে পারছি না। জরুরি কিছু থাকলে লিখে জানালে সুবিধা হয়, কাল সকালে অফিস শুরু হলেই দেখে নিচ্ছি।",
                        "আজ আমার ছুটির দিন হওয়ায় আমি কাজের কল নিতে পারছি না। খুব জরুরি না হলে আমরা আগামীকাল অফিস সময়ে আলোচনা করব।",
                        "আজ ছুটিতে আছি, কল ধরতে পারছি না। কাল সকালে কথা বলব।"
                    )
                    hasMoney -> Triple(
                        "আশা করি ভালো আছো। আমার এখন জরুরি কিছু খরচ পড়ে গেছে, তাই পাওনা টাকাটা এই সপ্তাহে পেলে খুব উপকার হতো। কবে দিতে পারবে একটু জানাবে?",
                        "অনেক দিন হয়ে গেছে, ধার দেওয়া টাকাটা এখন আমার সত্যিই প্রয়োজন। দয়া করে একটি নির্দিষ্ট তারিখ জানাও কবে ফেরত দেবে।",
                        "পাওনা টাকাটা জরুরি দরকার। কবে দিচ্ছো একটু নিশ্চিত করো।"
                    )
                    else -> Triple(
                        "এই বিষয়টি নিয়ে আমি বেশ চিন্তিত ও কিছুটা মন খারাপ অনুভব করছি। তর্ক না করে শান্তভাবে এর একটি ভালো সমাধান বের করলে সবার জন্যই ভালো হয়।",
                        "বিষয়টি নিয়ে আমার স্পষ্ট আপত্তি আছে এবং এটি এভাবে চলতে পারে না। দয়া করে শান্তভাবে আলোচনা করে একটি সমাধান ঠিক করি।",
                        "বিষয়টি নিয়ে আমার আপত্তি আছে। শান্তভাবে কথা বলে সমাধান করা জরুরি।"
                    )
                }
                val warn = if (heat >= 55) "উচ্চ ঝুঁকি: এই মেসেজ পাঠালে তর্ক বা ভুল বোঝাবুঝি বাড়তে পারে।" else "সুরটি আরেকটু শান্ত ও স্পষ্ট করলে ভালো ফল পাবেন।"
                RewriteResult("bn", heat, safe, warn, s, f, sh)
            }
            "hi" -> {
                val (s, f, sh) = when {
                    hasCall || hasHoliday -> Triple(
                        "मैं आज छुट्टी पर हूँ और अभी कॉल नहीं उठा पा रहा हूँ। कोई ज़रूरी बात हो तो कृपया मैसेज लिख दें, कल सुबह मैं सबसे पहले देख लूँगा।",
                        "आज मेरी छुट्टी का दिन है, इसलिए मैं काम से जुड़े कॉल नहीं ले पा रहा हूँ। अगर आपातकालीन नहीं है तो कल ऑफिस समय में बात करेंगे।",
                        "आज छुट्टी पर हूँ, कॉल नहीं ले सकता। कल सुबह बात करेंगे।"
                    )
                    hasMoney -> Triple(
                        "उम्मीद है आप ठीक हैं। मुझे अभी ज़रूरी खर्चों के लिए पैसों की ज़रूरत है—कृपया बताएँ उधार दिए पैसे कब तक लौटा पाएँगे?",
                        "काफ़ी समय हो गया है और अब मुझे पैसों की सच में ज़रूरत है। कृपया एक पक्की तारीख़ बताएँ।",
                        "उधार दिए पैसों की ज़रूरत है। कृपया लौटाने की तारीख़ बताएँ।"
                    )
                    else -> Triple(
                        "इस बात को लेकर मैं थोड़ा परेशान हूँ। बहस की बजाय शांत होकर इसका सही हल निकालें तो अच्छा रहेगा।",
                        "इस मामले पर मुझे साफ आपत्ति है। आइए शांत होकर कोई ठोस समाधान तय करते हैं।",
                        "इस विषय पर मुझे आपत्ति है। शांत होकर हल निकालते हैं।"
                    )
                }
                val warn = if (heat >= 55) "ज़्यादा जोखिम: इससे बहस या नाराज़गी बढ़ सकती है।" else "लहज़ा थोड़ा नरम रखने से बात बेहतर बनेगी।"
                RewriteResult("hi", heat, safe, warn, s, f, sh)
            }
            else -> {
                val (s, f, sh) = when {
                    hasCall || hasHoliday -> Triple(
                        "I am on leave today and unavailable for calls. If it is urgent, please send a short text and I will handle it first thing tomorrow.",
                        "Since today is my scheduled day off, I am not taking work calls. Let us address this during work hours tomorrow.",
                        "I am off today and unavailable for calls. I will follow up tomorrow morning."
                    )
                    hasMoney -> Triple(
                        "Hope you are doing well. I have a few urgent expenses coming up — could you let me know when you can send back the amount I lent you?",
                        "It has been a while since we discussed repayment, and I really need the funds now. Please confirm a specific transfer date.",
                        "Checking in on the amount I lent you — please confirm a repayment date."
                    )
                    else -> Triple(
                        "This situation has been stressful for me, and I would really like us to find a fair way forward calmly.",
                        "I have a clear concern about how this is being handled. Let us agree on a concrete, respectful next step.",
                        "I am concerned about this. Let us discuss a clear solution calmly."
                    )
                }
                val warn = if (heat >= 55) "High risk: sending this draft may trigger an argument." else "Softening the wording will help your point land clearly."
                RewriteResult("en", heat, safe, warn, s, f, sh)
            }
        }
    }
}
