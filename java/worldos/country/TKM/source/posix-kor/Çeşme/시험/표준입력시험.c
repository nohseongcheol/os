#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **girizmeklik_Sanaw) {
    (void)개수; (void)girizmeklik_Sanaw;
    char maglumat[6]; int dowamlylyk_baha = 0;
    puts("POSIX INPUT READY");
    while (dowamlylyk_baha < 6) {
        int netije = 파일자료읽기(0, maglumat + dowamlylyk_baha, 6 - dowamlylyk_baha);
        if (netije <= 0) return 1;
        dowamlylyk_baha += netije;
    }
    if (memcmp(maglumat, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
