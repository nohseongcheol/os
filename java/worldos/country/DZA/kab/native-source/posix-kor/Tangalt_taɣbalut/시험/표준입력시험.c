#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Tabdart) {
    (void)개수; (void)Tabdart;
    char 자료[6]; int Tanzagt = 0;
    puts("POSIX INPUT READY");
    while (Tanzagt < 6) {
        int Agmuḍ = 파일자료읽기(0, 자료 + Tanzagt, 6 - Tanzagt);
        if (Agmuḍ <= 0) return 1;
        Tanzagt += Agmuḍ;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
