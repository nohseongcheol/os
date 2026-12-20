#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char 자료[6]; int Lengi = 0;
    puts("POSIX INPUT READY");
    while (Lengi < 6) {
        int Ergebnis = 파일자료읽기(0, 자료 + Lengi, 6 - Lengi);
        if (Ergebnis <= 0) return 1;
        Lengi += Ergebnis;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
