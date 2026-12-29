# شحن الأردن - نموذج تجريبي

تطبيق Android تجريبي باللغة العربية يعرض خطوات طلب شحن Free Fire وPUBG Mobile وخطوط Orange وUmniah وتحويل المحفظة.

**تنبيه:** لا يتصل هذا النموذج بمزود خدمة، ولا ينفذ شحناً أو تحويلاً مالياً. المدخلات لا تُرسل إلى أي جهة. لا تستخدمه لإدخال معلومات حساسة.

## بناء التطبيق

يتطلب JDK 17 وAndroid SDK مع Android 35. شغّل:

```sh
gradle assembleDebug
```

ينتج ملف APK في `app/build/outputs/apk/debug/app-debug.apk`. كما يبني GitHub Actions الملف ويرفعه كـ artifact باسم `jordan-demo-apk` عند تشغيل workflow أو دفع تغييرات إلى فرع.
