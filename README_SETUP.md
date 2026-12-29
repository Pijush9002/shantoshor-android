# শান্ত স্বর (ShantoShor) — Android Select-Menu Plugin (`ACTION_PROCESS_TEXT`)
**Owner / Creator:** Pijush Chakraborty

## এটা কীভাবে কাজ করে?
এই ছোট Android অ্যাপটি ফোনে ইনস্টল থাকলে **WhatsApp, Telegram, Messenger, SMS, Gmail বা Notes**—যেখানেই আপনি কোনো লেখা লিখে **Select All** করবেন, *Copy / Paste*-এর পাশেই **"শান্ত স্বর"** অপশন চলে আসবে।
- কোনো **Accessibility পারমিশন** লাগে না (Play Store-এর জন্য ১০০% নিরাপদ)
- কোনো **Internet পারমিশন** লাগে না (১০০% অফলাইন, কোনো ডাটা ফোনের বাইরে যায় না)
- **বাংলা, ইংরেজি ও হিন্দি**—তিনটি ভাষাই সাপোর্ট করে!

## ফ্রিতে APK বানানোর ধাপ (₹০ খরচ)
1. এই ফোল্ডারটি unzip করুন।
2. কম্পিউটারে ফ্রি **Android Studio** খুলে `Open` চেপে `shantoshor-android` ফোল্ডারটি সিলেক্ট করুন।
3. Gradle sync শেষ হলে উপরের মেনু থেকে **Build → Build Bundle(s) / APK(s) → Build APK(s)** ক্লিক করুন।
4. তৈরি হওয়া `app-debug.apk` ফাইলটি নিজের Android ফোনে ইনস্টল করুন।
5. এবার WhatsApp খুলে মেসেজ লিখে **Select All → শান্ত স্বর** ট্যাপ করে ম্যাজিক দেখুন!

## ফোল্ডার পরিচিতি
- `app/src/main/AndroidManifest.xml` — `ACTION_PROCESS_TEXT` রেজিস্ট্রেশন (শূন্য ঝুঁকিপূর্ণ পারমিশন)
- `app/src/main/java/com/pijush/shantoshor/ProcessTextActivity.kt` — WhatsApp-এর উপরে ভেসে ওঠা পপ-আপ ও টেক্সট রিপ্লেসমেন্ট
- `app/src/main/java/com/pijush/shantoshor/ShantoShorEngine.kt` — বাংলা, ইংরেজি ও হিন্দি অফলাইন ইঞ্জিন
- `app/src/main/java/com/pijush/shantoshor/MainActivity.kt` — ব্যবহারের সহজ গাইড ও ইন-অ্যাপ টেস্টার
