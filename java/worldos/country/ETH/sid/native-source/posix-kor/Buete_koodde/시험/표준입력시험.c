#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Dirto) {
    (void)개수; (void)Dirto;
    char 자료[6]; int Seendille = 0;
    puts("POSIX INPUT READY");
    while (Seendille < 6) {
        int Guma = 파일자료읽기(0, 자료 + Seendille, 6 - Seendille);
        if (Guma <= 0) return 1;
        Seendille += Guma;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
