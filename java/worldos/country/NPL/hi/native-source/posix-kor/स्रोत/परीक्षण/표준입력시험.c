#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **एन्ट्री_सूची) {
    (void)개수; (void)एन्ट्री_सूची;
    char आँकड़े[6]; int लंबाई = 0;
    puts("POSIX INPUT READY");
    while (लंबाई < 6) {
        int परिणाम = पढें_फ़ाइल_डेटा(0, आँकड़े + लंबाई, 6 - लंबाई);
        if (परिणाम <= 0) return 1;
        लंबाई += परिणाम;
    }
    if (memcmp(आँकड़े, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
