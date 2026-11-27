#!/bin/bash
# سكريبت بناء تطبيق NOVA AI ASSISTANT
# يدعم البناء والتشغيل والتحقق من البيئة

set -e

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$PROJECT_DIR"

echo "========================================"
echo "  NOVA AI ASSISTANT - Build Script"
echo "========================================"
echo ""

# دالة للتحقق من البيئة
check_env() {
    echo "🔍 فحص بيئة البناء..."
    echo ""

    # التحقق من نظام التشغيل
    echo "📋 نظام التشغيل: $(uname -a)"
    echo ""

    # التحقق من Java
    if command -v java &> /dev/null; then
        JAVA_VERSION=$(java -version 2>&1 | head -1 | cut -d'"' -f2 | cut -d'.' -f1)
        echo "✅ Java موجود: الإصدار $JAVA_VERSION"
        if [ "$JAVA_VERSION" -lt 21 ]; then
            echo "⚠️  تحذير: يوصى باستخدام Java 21 أو أحدث"
        fi
    else
        echo "❌ Java غير موجود. يرجى تثبيت Java 21"
    fi

    # التحقق من Gradle Wrapper
    if [ -f gradlew ]; then
        echo "✅ Gradle Wrapper موجود"
    else
        echo "❌ Gradle Wrapper غير موجود - سيتم إنشاؤه تلقائياً"
    fi

    # التحقق من Android SDK
    if [ -n "$ANDROID_HOME" ] || [ -f local.properties ]; then
        echo "✅ Android SDK مضبوط"
    else
        echo "⚠️  Android SDK غير مضبط. يرجى تعيين ANDROID_HOME أو إنشاء ملف local.properties"
    fi

    # التحقق من الذاكرة
    MEMORY_KB=$(free -m 2>/dev/null | awk '/Mem:/ {print $2}' || echo "0")
    if [ "$MEMORY_KB" -gt 0 ]; then
        echo "💾 الذاكرة المتاحة: ${MEMORY_KB} MB"
        if [ "$MEMORY_KB" -lt 2048 ]; then
            echo "⚠️  تحذير: الذاكرة أقل من 2 جيجابايت قد يسبب بطء في البناء"
        fi
    fi

    # التحقق من المعالج
    ARCH=$(uname -m)
    echo "🖥️  المعمارية: $ARCH"

    echo ""
    echo "========================================"
}

# دالة لإنشاء Gradle Wrapper إذا لم يكن موجوداً
ensure_gradle_wrapper() {
    if [ ! -f gradlew ]; then
        echo "📥 إنشاء Gradle Wrapper..."
        if command -v gradle &> /dev/null; then
            gradle wrapper --gradle-version 8.2
        else
            echo "⚠️  Gradle غير مثبت. يرجى تثبيته أو استخدام AIDE للبناء على الهاتف"
        fi
    fi
}

# دالة للبناء
build_app() {
    echo "🔨 بدء بناء التطبيق NOVA AI ASSISTANT..."
    echo ""

    # منح صلاحية تنفيذ للسكريبت
    chmod +x gradlew 2>/dev/null || true

    # مسح البناء السابق
    echo "🧹 مسح ملفات البناء السابقة..."
    ./gradlew clean --no-daemon 2>/dev/null || {
        echo "⚠️  فشل التنظيف عبر gradlew، محاولة البناء المباشر..."
    }

    # بناء APK
    echo "📦 بناء ملف APK (Debug)..."
    ./gradlew assembleDebug \
        --no-daemon \
        -Dorg.gradle.parallel=false \
        -Dorg.gradle.workers.max=2 \
        -Dorg.gradle.jvmargs="-Xmx2048m" 2>&1

    if [ $? -eq 0 ]; then
        echo ""
        echo "✅ تم البناء بنجاح!"
        echo "📍 مسار ملف APK: app/build/outputs/apk/debug/app-debug.apk"
        echo ""
        return 0
    else
        echo ""
        echo "❌ فشل البناء. يرجى مراجعة الأخطاء أعلاه"
        echo ""
        echo "💡 نصيحة: إذا كنت على الهاتف، ثبت AIDE من متجر جوجل بلاي وافتح المشروع من:"
        echo "   /storage/emulated/0/Zone"
        echo ""
        return 1
    fi
}

# دالة للتثبيت على الجهاز
install_app() {
    APK_PATH="app/build/outputs/apk/debug/app-debug.apk"

    if [ ! -f "$APK_PATH" ]; then
        echo "❌ ملف APK غير موجود. يرجى بناء المشروع أولاً"
        return 1
    fi

    echo "📲 جاري تثبيت التطبيق على الجهاز..."
    if command -v adb &> /dev/null; then
        adb install -r "$APK_PATH"
        if [ $? -eq 0 ]; then
            echo "✅ تم التثبيت بنجاح!"
            echo "🚀 جاري تشغيل التطبيق..."
            adb shell am start -n com.nova.assistant/.ui.SplashActivity
        else
            echo "❌ فشل التثبيت"
            return 1
        fi
    else
        echo "❌ adb غير موجود. يرجى تثبيت Android Platform Tools"
        return 1
    fi
}

# دالة للتنظيف
clean_project() {
    echo "🧹 جاري تنظيف المشروع..."
    if [ -f gradlew ]; then
        ./gradlew clean --no-daemon
        echo "✅ تم التنظيف بنجاح"
    else
        echo "❌ gradlew غير موجود"
    fi
}

# معالجة الوسائط
case "${1:-}" in
    --check|-c)
        check_env
        ;;
    build|-b)
        check_env
        ensure_gradle_wrapper
        build_app
        ;;
    install|-i)
        build_app
        install_app
        ;;
    clean)
        clean_project
        ;;
    *)
        echo "الاستخدام: $0 {--check|build|install|clean}"
        echo ""
        echo "الخيارات:"
        echo "  --check, -c   فحص بيئة البناء فقط"
        echo "  build, -b     بناء التطبيق (Debug APK)"
        echo "  install, -i   بناء وتثبيت التطبيق على الجهاز"
        echo "  clean         تنظيف ملفات البناء"
        echo ""
        echo "مثال: $0 build"
        ;;
esac
