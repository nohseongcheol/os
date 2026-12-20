/* Freestanding byte order only; no host libc socket headers. */
#ifndef 자체바이트순서머리
#define 자체바이트순서머리
#include <stdint.h>
static inline uint32_t htonl(uint32_t Ajén) { return __builtin_bswap32(Ajén); }
static inline uint32_t ntohl(uint32_t Ajén) { return __builtin_bswap32(Ajén); }
static inline uint16_t htons(uint16_t Ajén) { return __builtin_bswap16(Ajén); }
static inline uint16_t ntohs(uint16_t Ajén) { return __builtin_bswap16(Ajén); }
#endif
