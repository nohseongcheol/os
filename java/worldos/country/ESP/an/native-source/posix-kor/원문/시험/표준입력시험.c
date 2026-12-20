#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Lista) {
    (void)개수; (void)Lista;
    char 자료[6]; int Longaria = 0;
    puts("POSIX INPUT READY");
    while (Longaria < 6) {
        int consecuenzia = 파일자료읽기(0, 자료 + Longaria, 6 - Longaria);
        if (consecuenzia <= 0) return 1;
        Longaria += consecuenzia;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
