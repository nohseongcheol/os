#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char 자료[6]; int largura = 0;
    puts("POSIX INPUT READY");
    while (largura < 6) {
        int resultado = 파일자료읽기(0, 자료 + largura, 6 - largura);
        if (resultado <= 0) return 1;
        largura += resultado;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
