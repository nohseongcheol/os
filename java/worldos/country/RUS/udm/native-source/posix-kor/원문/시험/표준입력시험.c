#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char тодэт[6]; int кузьдалаез = 0;
    puts("POSIX INPUT READY");
    while (кузьдалаез < 6) {
        int 결과 = 파일자료읽기(0, тодэт + кузьдалаез, 6 - кузьдалаез);
        if (결과 <= 0) return 1;
        кузьдалаез += 결과;
    }
    if (memcmp(тодэт, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
