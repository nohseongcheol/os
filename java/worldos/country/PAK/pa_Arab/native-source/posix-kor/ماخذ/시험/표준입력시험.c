#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **داخلہ_فرست) {
    (void)개수; (void)داخلہ_فرست;
    char کوائف[6]; int لمبائی_قدر = 0;
    puts("POSIX INPUT READY");
    while (لمبائی_قدر < 6) {
        int نَتِیجَہ = 파일자료읽기(0, کوائف + لمبائی_قدر, 6 - لمبائی_قدر);
        if (نَتِیجَہ <= 0) return 1;
        لمبائی_قدر += نَتِیجَہ;
    }
    if (memcmp(کوائف, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
