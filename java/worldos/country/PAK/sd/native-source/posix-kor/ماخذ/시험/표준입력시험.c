#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **داخلا_فهرست) {
    (void)개수; (void)داخلا_فهرست;
    char ڪوائف[6]; int لمبائي_قدر = 0;
    puts("POSIX INPUT READY");
    while (لمبائي_قدر < 6) {
        int نتيجو = 파일자료읽기(0, ڪوائف + لمبائي_قدر, 6 - لمبائي_قدر);
        if (نتيجو <= 0) return 1;
        لمبائي_قدر += نتيجو;
    }
    if (memcmp(ڪوائف, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
