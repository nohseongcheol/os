#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **κατάλογος) {
    (void)개수; (void)κατάλογος;
    char 자료[6]; int μῆκος = 0;
    puts("POSIX INPUT READY");
    while (μῆκος < 6) {
        int 결과 = 파일자료읽기(0, 자료 + μῆκος, 6 - μῆκος);
        if (결과 <= 0) return 1;
        μῆκος += 결과;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
