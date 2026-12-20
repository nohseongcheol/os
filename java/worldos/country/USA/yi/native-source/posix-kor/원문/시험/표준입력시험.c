#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **רשימה) {
    (void)개수; (void)רשימה;
    char דאַטן[6]; int לענג = 0;
    puts("POSIX INPUT READY");
    while (לענג < 6) {
        int רעזולטאַט = 파일자료읽기(0, דאַטן + לענג, 6 - לענג);
        if (רעזולטאַט <= 0) return 1;
        לענג += רעזולטאַט;
    }
    if (memcmp(דאַטן, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
