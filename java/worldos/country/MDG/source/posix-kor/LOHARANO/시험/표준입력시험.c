#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char 자료[6]; int halavana = 0;
    puts("POSIX INPUT READY");
    while (halavana < 6) {
        int vokatra = 파일자료읽기(0, 자료 + halavana, 6 - halavana);
        if (vokatra <= 0) return 1;
        halavana += vokatra;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
