#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 बाहरी_मान 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int इंडेक्स, int पहला, int दूसरा, int तीसरा, int चौथा, int पांचवां);
int 호출결과(int परिणाम);
#endif
