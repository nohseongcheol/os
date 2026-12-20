#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Асиа) {
    (void)개수; (void)Асиа;
    char 자료[6]; int Аура = 0;
    puts("POSIX INPUT READY");
    while (Аура < 6) {
        int Алҵшәа = 파일자료읽기(0, 자료 + Аура, 6 - Аура);
        if (Алҵшәа <= 0) return 1;
        Аура += Алҵшәа;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
