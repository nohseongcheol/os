#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char 자료[6]; int hys = 0;
    puts("POSIX INPUT READY");
    while (hys < 6) {
        int holyans = 파일자료읽기(0, 자료 + hys, 6 - hys);
        if (holyans <= 0) return 1;
        hys += holyans;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
