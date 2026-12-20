#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char dáta[6]; int longd = 0;
    puts("POSIX INPUT READY");
    while (longd < 6) {
        int úrslit = 파일자료읽기(0, dáta + longd, 6 - longd);
        if (úrslit <= 0) return 1;
        longd += úrslit;
    }
    if (memcmp(dáta, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
