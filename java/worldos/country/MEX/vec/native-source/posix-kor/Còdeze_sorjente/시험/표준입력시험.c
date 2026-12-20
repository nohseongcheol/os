#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Łista) {
    (void)개수; (void)Łista;
    char 자료[6]; int longhesa = 0;
    puts("POSIX INPUT READY");
    while (longhesa < 6) {
        int rexultà = 파일자료읽기(0, 자료 + longhesa, 6 - longhesa);
        if (rexultà <= 0) return 1;
        longhesa += rexultà;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
