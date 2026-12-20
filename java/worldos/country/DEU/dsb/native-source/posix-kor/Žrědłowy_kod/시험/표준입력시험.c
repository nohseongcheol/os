#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **Lisćina) {
    (void)개수; (void)Lisćina;
    char 자료[6]; int dłujkosć = 0;
    puts("POSIX INPUT READY");
    while (dłujkosć < 6) {
        int wuslědk = 파일자료읽기(0, 자료 + dłujkosć, 6 - dłujkosć);
        if (wuslědk <= 0) return 1;
        dłujkosć += wuslědk;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
