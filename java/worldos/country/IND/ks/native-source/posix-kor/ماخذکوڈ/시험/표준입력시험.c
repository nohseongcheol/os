#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **لسٹ) {
    (void)개수; (void)لسٹ;
    char 자료[6]; int زیچھَر = 0;
    puts("POSIX INPUT READY");
    while (زیچھَر < 6) {
        int نتیجئ = 파일자료읽기(0, 자료 + زیچھَر, 6 - زیچھَر);
        if (نتیجئ <= 0) return 1;
        زیچھَر += نتیجئ;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
