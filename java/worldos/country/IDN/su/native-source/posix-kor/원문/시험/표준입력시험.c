#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char data[6]; int Panjangna = 0;
    puts("POSIX INPUT READY");
    while (Panjangna < 6) {
        int 결과 = 파일자료읽기(0, data + Panjangna, 6 - Panjangna);
        if (결과 <= 0) return 1;
        Panjangna += 결과;
    }
    if (memcmp(data, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
