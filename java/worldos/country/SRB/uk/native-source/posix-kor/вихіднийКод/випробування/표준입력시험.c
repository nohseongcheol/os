#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **запис_список) {
    (void)개수; (void)запис_список;
    char дані[6]; int довжина_або_відстань = 0;
    puts("POSIX INPUT READY");
    while (довжина_або_відстань < 6) {
        int результат = 파일자료읽기(0, дані + довжина_або_відстань, 6 - довжина_або_відстань);
        if (результат <= 0) return 1;
        довжина_або_відстань += результат;
    }
    if (memcmp(дані, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
