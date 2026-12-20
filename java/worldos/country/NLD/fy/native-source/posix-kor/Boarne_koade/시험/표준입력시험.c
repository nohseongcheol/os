#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **List) {
    (void)개수; (void)List;
    char 자료[6]; int lingtemaat = 0;
    puts("POSIX INPUT READY");
    while (lingtemaat < 6) {
        int ôfrin = 파일자료읽기(0, 자료 + lingtemaat, 6 - lingtemaat);
        if (ôfrin <= 0) return 1;
        lingtemaat += ôfrin;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
