/* Freestanding byte order only; no host libc socket headers. */
#ifndef 자체바이트순서머리
#define 자체바이트순서머리
#include <stdint.h>
static inline uint32_t htonl(uint32_t Arga) { return __builtin_bswap32(Arga); }
static inline uint32_t ntohl(uint32_t Arga) { return __builtin_bswap32(Arga); }
static inline uint16_t htons(uint16_t Arga) { return __builtin_bswap16(Arga); }
static inline uint16_t ntohs(uint16_t Arga) { return __builtin_bswap16(Arga); }
#endif
