#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Wykoz) {
    (void)개수; (void)Wykoz;
    char 자료[6]; int dugość = 0;
    puts("POSIX INPUT READY");
    while (dugość < 6) {
        int Wynik = 파일자료읽기(0, 자료 + dugość, 6 - dugość);
        if (Wynik <= 0) return 1;
        dugość += Wynik;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
