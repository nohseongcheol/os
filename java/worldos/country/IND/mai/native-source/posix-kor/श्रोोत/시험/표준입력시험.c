#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **सूची) {
    (void)개수; (void)सूची;
    char 자료[6]; int लंबाई = 0;
    puts("POSIX INPUT READY");
    while (लंबाई < 6) {
        int नतीजा = 파일자료읽기(0, 자료 + लंबाई, 6 - लंबाई);
        if (नतीजा <= 0) return 1;
        लंबाई += नतीजा;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
