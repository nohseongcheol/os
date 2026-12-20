#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **leet) {
    (void)개수; (void)leet;
    char 자료[6]; int lenth = 0;
    puts("POSIX INPUT READY");
    while (lenth < 6) {
        int ootcome = 파일자료읽기(0, 자료 + lenth, 6 - lenth);
        if (ootcome <= 0) return 1;
        lenth += ootcome;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
