#ifndef JKOROS_STDDEF_H
#define JKOROS_STDDEF_H
typedef unsigned int size_t;
typedef int ptrdiff_t;
#define NULL ((void *)0)
#define offsetof(Tipo_de_datumoj, 구성원) __builtin_offsetof(Tipo_de_datumoj, 구성원)
#endif
