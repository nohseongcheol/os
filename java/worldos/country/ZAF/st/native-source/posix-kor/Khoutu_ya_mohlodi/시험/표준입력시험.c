#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Lethathamo) {
    (void)개수; (void)Lethathamo;
    char 자료[6]; int Botelele = 0;
    puts("POSIX INPUT READY");
    while (Botelele < 6) {
        int 결과 = 파일자료읽기(0, 자료 + Botelele, 6 - Botelele);
        if (결과 <= 0) return 1;
        Botelele += 결과;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
