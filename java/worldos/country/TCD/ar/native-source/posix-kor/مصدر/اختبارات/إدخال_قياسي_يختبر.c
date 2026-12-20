#include <واجهة_الملفات_الثنائية.h>
#include <stdio.h>
#include <string.h>
int main(int عدد_العناصر, char **إدخال_قائمة_f07b3200) {
    (void)عدد_العناصر; (void)إدخال_قائمة_f07b3200;
    char بيانات[6]; int الطُّول = 0;
    puts("POSIX INPUT READY");
    while (الطُّول < 6) {
        int نتيجة = يقرأ_ملف_بيانات(0, بيانات + الطُّول, 6 - الطُّول);
        if (نتيجة <= 0) return 1;
        الطُّول += نتيجة;
    }
    if (memcmp(بيانات, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
