#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Mutevhe) {
    (void)개수; (void)Mutevhe;
    char 자료[6]; int Vhulapfu = 0;
    puts("POSIX INPUT READY");
    while (Vhulapfu < 6) {
        int 결과 = 파일자료읽기(0, 자료 + Vhulapfu, 6 - Vhulapfu);
        if (결과 <= 0) return 1;
        Vhulapfu += 결과;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
