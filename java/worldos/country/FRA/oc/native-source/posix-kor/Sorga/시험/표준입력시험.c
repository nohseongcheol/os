#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Lista) {
    (void)개수; (void)Lista;
    char 자료[6]; int longor = 0;
    puts("POSIX INPUT READY");
    while (longor < 6) {
        int resultat = 파일자료읽기(0, 자료 + longor, 6 - longor);
        if (resultat <= 0) return 1;
        longor += resultat;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
