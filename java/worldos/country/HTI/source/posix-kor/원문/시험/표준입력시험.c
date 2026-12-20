#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **lis) {
    (void)개수; (void)lis;
    char 자료[6]; int longè = 0;
    puts("POSIX INPUT READY");
    while (longè < 6) {
        int rezilta = 파일자료읽기(0, 자료 + longè, 6 - longè);
        if (rezilta <= 0) return 1;
        longè += rezilta;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
