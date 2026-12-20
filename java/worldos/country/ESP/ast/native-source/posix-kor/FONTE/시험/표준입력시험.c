#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **llista) {
    (void)개수; (void)llista;
    char 자료[6]; int llonxitú = 0;
    puts("POSIX INPUT READY");
    while (llonxitú < 6) {
        int resultáu = 파일자료읽기(0, 자료 + llonxitú, 6 - llonxitú);
        if (resultáu <= 0) return 1;
        llonxitú += resultáu;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
