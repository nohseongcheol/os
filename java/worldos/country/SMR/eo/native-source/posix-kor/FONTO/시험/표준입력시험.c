#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **listo) {
    (void)개수; (void)listo;
    char datumo[6]; int longo = 0;
    puts("POSIX INPUT READY");
    while (longo < 6) {
        int rezulto = 파일자료읽기(0, datumo + longo, 6 - longo);
        if (rezulto <= 0) return 1;
        longo += rezulto;
    }
    if (memcmp(datumo, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
