#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **lies) {
    (void)개수; (void)lies;
    char 자료[6]; int 길이 = 0;
    puts("POSIX INPUT READY");
    while (길이 < 6) {
        int autkoms = 파일자료읽기(0, 자료 + 길이, 6 - 길이);
        if (autkoms <= 0) return 1;
        길이 += autkoms;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
