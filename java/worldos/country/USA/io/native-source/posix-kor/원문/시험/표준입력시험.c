#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **listo) {
    (void)개수; (void)listo;
    char datumi[6]; int longeso = 0;
    puts("POSIX INPUT READY");
    while (longeso < 6) {
        int rezultajo = 파일자료읽기(0, datumi + longeso, 6 - longeso);
        if (rezultajo <= 0) return 1;
        longeso += rezultajo;
    }
    if (memcmp(datumi, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
