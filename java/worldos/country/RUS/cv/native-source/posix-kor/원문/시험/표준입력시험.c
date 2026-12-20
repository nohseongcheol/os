#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    char панӑлӑхсем[6]; int тӑршшӗ = 0;
    puts("POSIX INPUT READY");
    while (тӑршшӗ < 6) {
        int 결과 = 파일자료읽기(0, панӑлӑхсем + тӑршшӗ, 6 - тӑршшӗ);
        if (결과 <= 0) return 1;
        тӑршшӗ += 결과;
    }
    if (memcmp(панӑлӑхсем, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
