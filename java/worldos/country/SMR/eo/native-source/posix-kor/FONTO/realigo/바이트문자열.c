#include <string.h>
#include <stdio.h>
#include <unistd.h>
size_t strlen(const char *signoĉeno) { size_t longo = 0; while (signoĉeno[longo]) longo++; return longo; }
int strcmp(const char *앞, const char *뒤) {
    while (*앞 && *앞 == *뒤) { 앞++; 뒤++; }
    return (unsigned char)*앞 - (unsigned char)*뒤;
}
int memcmp(const void *앞, const void *뒤, size_t 바이트수) {
    const unsigned char *가 = 앞, *나 = 뒤;
    for (size_t 칸 = 0; 칸 < 바이트수; 칸++) if (가[칸] != 나[칸]) return 가[칸] - 나[칸];
    return 0;
}
void *memcpy(void *목적, const void *원본, size_t 바이트수) {
    unsigned char *가 = 목적; const unsigned char *나 = 원본;
    for (size_t 칸 = 0; 칸 < 바이트수; 칸++) 가[칸] = 나[칸];
    return 목적;
}
void *memset(void *목적, int Valoro, size_t 바이트수) {
    unsigned char *datumo = 목적;
    for (size_t 칸 = 0; 칸 < 바이트수; 칸++) datumo[칸] = Valoro;
    return 목적;
}
int putchar(int 문자) { unsigned char Valoro = 문자; return write(1, &Valoro, 1) == 1 ? Valoro : EOF; }
int puts(const char *signoĉeno) {
    size_t longo = strlen(signoĉeno), pozicio = 0;
    while (pozicio < longo) { ssize_t rezulto = write(1, signoĉeno + pozicio, longo - pozicio); if (rezulto <= 0) return EOF; pozicio += rezulto; }
    return putchar('\n') == EOF ? EOF : 0;
}
