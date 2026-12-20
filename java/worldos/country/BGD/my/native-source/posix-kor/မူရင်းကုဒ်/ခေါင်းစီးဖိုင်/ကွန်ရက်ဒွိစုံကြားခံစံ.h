#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int အဆုံးမှတ်ဖန်တီး(int လိပ်စာအစီအစဉ်, int ကွန်ရက်အမျိုးအစား, int သဘောတူစည်းမျဉ်းကိန်း);
int လိပ်စာချည်နှောင်(int ဖိုင်အညွှန်း, const struct sockaddr *လိပ်စာ, socklen_t လိပ်စာအလျား);
ssize_t ဒေတာစာဒေတာပို့(int ဖိုင်အညွှန်း, const void *ဒေတာ, size_t ဘိုက်အရေအတွက်, int သတ်မှတ်ချက်,
               const struct sockaddr *လိပ်စာ, socklen_t လိပ်စာအလျား);
ssize_t ဒေတာစာဒေတာလက်ခံရယူ(int ဖိုင်အညွှန်း, void *ဒေတာ, size_t ဘိုက်အရေအတွက်, int သတ်မှတ်ချက်,
                 struct sockaddr *လိပ်စာ, socklen_t *လိပ်စာအလျား);
int ကွန်ရက်ပေါက်လိပ်စာဖတ်(int ဖိုင်အညွှန်း, struct sockaddr *လိပ်စာ, socklen_t *လိပ်စာအလျား);
int ကွန်ရက်သတ်မှတ်ချက်ပြောင်း(int ဖိုင်အညွှန်း, int အလွှာတန်ဖိုး, int သတ်မှတ်ချက်အမည်, const void *တန်ဖိုး, socklen_t တန်ဖိုးအလျား);
int ကွန်ရက်လိပ်စာသဒ္ဒါခွဲခြမ်း(int လိပ်စာအစီအစဉ်, const char *အက္ခရာစဉ်, void *လိပ်စာ);
const char *ပုံစံကွန်ရက်လိပ်စာ(int လိပ်စာအစီအစဉ်, const void *လိပ်စာ, char *အက္ခရာစဉ်, socklen_t ဆံ့ပမာဏ);
uint16_t ကွန်ရက်တို(uint16_t တန်ဖိုး);
uint32_t ကွန်ရက်ကိန်းပြည့်(uint32_t တန်ဖိုး);
uint16_t ကိရိယာအစဉ်တို(uint16_t တန်ဖိုး);
uint32_t ကိရိယာအစဉ်ကိန်းပြည့်(uint32_t တန်ဖိုး);
#ifdef __cplusplus
}
#endif
#endif
