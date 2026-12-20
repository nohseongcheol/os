#ifndef 자체사용자호출머리
#define 자체사용자호출머리
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=호출 indeks, x0..x5=인수, x0=netije/음수 Hata. Linux ABI 아님.
static inline intptr_t 사용자호출(uintptr_t indeks, uintptr_t 가, uintptr_t 나, uintptr_t 다,
                                uintptr_t 라, uintptr_t 마, uintptr_t 바) {
    register uintptr_t 저장기영 __asm__("x0") = 가;
    register uintptr_t 저장기일 __asm__("x1") = 나;
    register uintptr_t 저장기이 __asm__("x2") = 다;
    register uintptr_t 저장기삼 __asm__("x3") = 라;
    register uintptr_t 저장기사 __asm__("x4") = 마;
    register uintptr_t 저장기오 __asm__("x5") = 바;
    register uintptr_t 저장기팔 __asm__("x8") = indeks;
    __asm__ volatile("svc #0" : "+r"(저장기영) : "r"(저장기일), "r"(저장기이), "r"(저장기삼), "r"(저장기사), "r"(저장기오), "r"(저장기팔) : "memory", "cc");
    return (intptr_t)저장기영;
}
static inline intptr_t 화면사각형(unsigned x_koordinatasy, unsigned 세로좌표, unsigned 너비값, unsigned 높이값, unsigned 빛삼원색) {
    return 사용자호출(13, x_koordinatasy, 세로좌표, 빛삼원색, 너비값, 높이값, 0);
}
static inline intptr_t ulanyjy_ýat_tamamla(uintptr_t 끝) { return 사용자호출(8, 끝, 0, 0, 0, 0, 0); }
static inline intptr_t 화면너비읽기(void) { return 사용자호출(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t 화면높이읽기(void) { return 사용자호출(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t 화면키기다리기(void) {
    intptr_t netije = 사용자호출(16, 0, 0, 0, 0, 0, 0);
    if (netije < 0) return netije;
    do { netije = 사용자호출(16, 1, 0, 0, 0, 0, 0); } while (netije == -11);
    사용자호출(16, 2, 0, 0, 0, 0, 0);
    return netije;
}
static inline intptr_t 사용자인수개수(void) { return 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t ulanyjy_argument(unsigned indeks, char *Mazmun_baha, size_t Ululyk) {
    return 사용자호출(15, indeks, (uintptr_t)Mazmun_baha, Ululyk, 0, 0, 0);
}
#endif
