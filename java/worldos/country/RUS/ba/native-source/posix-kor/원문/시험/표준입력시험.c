#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **исемлек) {
    (void)개수; (void)исемлек;
    char мәғлүмәт[6]; int оҙонлоҡ = 0;
    puts("POSIX INPUT READY");
    while (оҙонлоҡ < 6) {
        int һөҙөмтә = 파일자료읽기(0, мәғлүмәт + оҙонлоҡ, 6 - оҙонлоҡ);
        if (һөҙөмтә <= 0) return 1;
        оҙонлоҡ += һөҙөмтә;
    }
    if (memcmp(мәғлүмәт, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
