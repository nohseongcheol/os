#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **запис_Списък) {
    (void)개수; (void)запис_Списък;
    char данни[6]; int дължина = 0;
    puts("POSIX INPUT READY");
    while (дължина < 6) {
        int РЕЗУЛТАТ = 파일자료읽기(0, данни + дължина, 6 - дължина);
        if (РЕЗУЛТАТ <= 0) return 1;
        дължина += РЕЗУЛТАТ;
    }
    if (memcmp(данни, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
