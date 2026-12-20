#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **repertorium) {
    (void)개수; (void)repertorium;
    char 자료[6]; int longitūdō = 0;
    puts("POSIX INPUT READY");
    while (longitūdō < 6) {
        int frūctus = 파일자료읽기(0, 자료 + longitūdō, 6 - longitūdō);
        if (frūctus <= 0) return 1;
        longitūdō += frūctus;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
