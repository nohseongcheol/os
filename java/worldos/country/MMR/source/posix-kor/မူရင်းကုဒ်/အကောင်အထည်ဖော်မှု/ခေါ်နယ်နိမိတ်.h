#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 ပြင်ပတန်ဖိုး 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int နံပါတ်, int ပထမအစဉ်, int ဒုတိယအစဉ်, int တတိယ, int စတုတ္ထ, int ပဉ္စမ);
int 호출결과(int ရလဒ်);
#endif
