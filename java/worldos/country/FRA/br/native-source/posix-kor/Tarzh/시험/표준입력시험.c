#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Roll) {
    (void)개수; (void)Roll;
    char 자료[6]; int hed = 0;
    puts("POSIX INPUT READY");
    while (hed < 6) {
        int disoc_h = 파일자료읽기(0, 자료 + hed, 6 - hed);
        if (disoc_h <= 0) return 1;
        hed += disoc_h;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
