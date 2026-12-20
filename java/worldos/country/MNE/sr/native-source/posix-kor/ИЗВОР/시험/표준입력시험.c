#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char податак[6]; int дужина = 0;
    puts("POSIX INPUT READY");
    while (дужина < 6) {
        int ИСХОД = 파일자료읽기(0, податак + дужина, 6 - дужина);
        if (ИСХОД <= 0) return 1;
        дужина += ИСХОД;
    }
    if (memcmp(податак, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
