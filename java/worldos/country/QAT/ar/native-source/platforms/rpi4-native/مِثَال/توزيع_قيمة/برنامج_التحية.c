#include <واجهة_الملفات_الثنائية.h>
#if defined(__linux__) || !defined(__JKOROS__) || __STDC_HOSTED__
#error This sample must be compiled with the native guest cc command.
#endif

int main(int عدد_الوسائط, char **وسيطة_قائمة) {
    if (عدد_الوسائط < 1 || !وسيطة_قائمة[0]) return 2;
    const char نص_التحية[] = "ذاتي 커널의 C와 العربية POSIX\n";
    int التوثيق = فتح_ملف("برنامج_التحية.txt", مقروء_مكتوب | إنشاء_عند_الغياب | يقتطع_المحتويات, 0600);
    if (التوثيق < 0) return 1;
    نوع_نتيجة_الدخل_والخرج الطُّول = كتابة_ملف_بيانات(التوثيق, نص_التحية, sizeof(نص_التحية) - 1);
    يغلق_ملف(التوثيق);
    كتابة_ملف_بيانات(1, نص_التحية, sizeof(نص_التحية) - 1);
    return الطُّول == sizeof(نص_التحية) - 1 ? 0 : 3;
}
