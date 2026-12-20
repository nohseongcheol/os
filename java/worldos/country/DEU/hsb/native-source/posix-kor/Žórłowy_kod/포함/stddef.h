#ifndef JKOROS_STDDEF_H
#define JKOROS_STDDEF_H
typedef unsigned int size_t;
typedef int ptrdiff_t;
#define NULL ((void *)0)
#define offsetof(Datowy_typ, 구성원) __builtin_offsetof(Datowy_typ, 구성원)
#endif
