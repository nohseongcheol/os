#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char 자료[6]; int Longària = 0;
    puts("POSIX INPUT READY");
    while (Longària < 6) {
        int efetu = 파일자료읽기(0, 자료 + Longària, 6 - Longària);
        if (efetu <= 0) return 1;
        Longària += efetu;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
