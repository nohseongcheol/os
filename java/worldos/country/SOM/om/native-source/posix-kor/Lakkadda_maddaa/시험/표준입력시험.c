#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Tarree) {
    (void)개수; (void)Tarree;
    char 자료[6]; int dheerina = 0;
    puts("POSIX INPUT READY");
    while (dheerina < 6) {
        int Bu_aa = 파일자료읽기(0, 자료 + dheerina, 6 - dheerina);
        if (Bu_aa <= 0) return 1;
        dheerina += Bu_aa;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
