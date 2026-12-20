#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **পরিং) {
    (void)개수; (void)পরিং;
    char 자료[6]; int অশাংবা = 0;
    puts("POSIX INPUT READY");
    while (অশাংবা < 6) {
        int 결과 = 파일자료읽기(0, 자료 + অশাংবা, 6 - অশাংবা);
        if (결과 <= 0) return 1;
        অশাংবা += 결과;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
