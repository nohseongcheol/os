#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ဖိုင်ဖွင့်(const char *ဖိုင်အချက်အမည်, int ဖွင့်ရန်သတ်မှတ်ချက်, ...);
int ဖိုင်ဖန်တီး(const char *ဖိုင်အချက်အမည်, mode_t ခွင့်ပြုပေး);
ssize_t ဖိုင်ဒေတာဖတ်(int ဖိုင်အညွှန်း, void *ဒေတာ, size_t ဘိုက်အရေအတွက်);
ssize_t ဖိုင်ဒေတာရေး(int ဖိုင်အညွှန်း, const void *ဒေတာ, size_t ဘိုက်အရေအတွက်);
int ဖိုင်ပိတ်(int ဖိုင်အညွှန်း);
off_t ဖိုင်နေရာရွှေ့(int ဖိုင်အညွှန်း, off_t အရွေ့တန်ဖိုး, int စီမံကိန်းအမြစ်);
int မိတ္တူဖိုင်အညွှန်း(int ဖိုင်အညွှန်း);
int 파일서술자지정복제(int ဖိုင်အညွှန်း, int အသစ်အညွှန်း);
int ဖိုင်အချက်အမည်ဖယ်ရှား(const char *ဖိုင်အချက်အမည်);
int ဖိုင်အလျားသတ်မှတ်(int ဖိုင်အညွှန်း, off_t ဘိုက်အရေအတွက်);
int ဖိုင်သိုလှောင်အတည်ပြု(int ဖိုင်အညွှန်း);
int ဖိုင်လက်ရှိအခြေအနေဖတ်(int ဖိုင်အညွှန်း, struct stat *အခြေအနေတန်ဖိုး);
int ထိန်းချုပ်ဖိုင်အညွှန်း(int ဖိုင်အညွှန်း, int အမိန့်, ...);
#ifdef __cplusplus
}
#endif
#define သာတန်ဖိုးဖတ် O_RDONLY
#define သာတန်ဖိုးရေး O_WRONLY
#define ဖတ်ရေး O_RDWR
#define 없으면만들기 O_CREAT
#define အသစ်ဖိုင်ဖန်တီး (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define မစောင့်ဘဲလုပ် O_NONBLOCK
#define 처음기준 SEEK_SET
#define လက်ရှိအမြစ် SEEK_CUR
#define 끝기준 SEEK_END
#define ဖိုင်အခြေအနေ stat
typedef size_t ဘိုက်အရေအတွက်အမျိုးပုံစံ;
typedef ssize_t အဝင်အထွက်ရလဒ်အမျိုးပုံစံ;
typedef off_t ဖိုင်အရွေ့အမျိုးပုံစံ;
#endif
