#include "ဖိုင်ဒွိစုံကြားခံစံ.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int တန်ဖိုး) {
    if (တန်ဖိုး < 0) { အမှားကိန်း = -တန်ဖိုး; return -1; }
    return တန်ဖိုး;
}
static int path_set(const char *လမ်း) {
    if (!လမ်း) return result(-14);
    size_t အလျား = 0;
    while (အလျား < 64 && လမ်း[အလျား]) အလျား++;
    if (result(jfs_path_start((int32_t)အလျား)) < 0) return -1;
    for (size_t အောက်ညွှန်း = 0; အောက်ညွှန်း < အလျား; အောက်ညွှန်း++)
        if (result(jfs_path_byte(အောက်ညွှန်း, (unsigned char)လမ်း[အောက်ညွှန်း])) < 0) return -1;
    return 0;
}
int ဖိုင်ဖွင့်(const char *လမ်း, int ဖွင့်ရန်သတ်မှတ်ချက်, ...) {
    // လက်ရှိအချက်အလက်တစ်ခု 파일에는 접근권한 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(လမ်း) < 0) return -1;
    return result(jfs_open(ဖွင့်ရန်သတ်မှတ်ချက်));
}
အဝင်အထွက်ရလဒ်အမျိုးပုံစံ ဖိုင်ဒေတာဖတ်(int ဖိုင်အညွှန်း, void *ဒေတာ, size_t ဘိုက်အရေအတွက်) {
    if (ဘိုက်အရေအတွက် > INTPTR_MAX) return result(-22);
    if (!ဒေတာ && ဘိုက်အရေအတွက်) return result(-14);
    if (!ဘိုက်အရေအတွက်) return result(jfs_seek(ဖိုင်အညွှန်း, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ဒေတာနေရာ = ဒေတာ;
    size_t ပြီးစီးအရေအတွက် = 0;
    while (ပြီးစီးအရေအတွက် < ဘိုက်အရေအတွက်) {
        int တန်ဖိုး = jfs_read(ဖိုင်အညွှန်း);
        if (တန်ဖိုး < 0) return ပြီးစီးအရေအတွက် ? (အဝင်အထွက်ရလဒ်အမျိုးပုံစံ)ပြီးစီးအရေအတွက် : result(တန်ဖိုး);
        if (တန်ဖိုး == 256) break;
        ဒေတာနေရာ[ပြီးစီးအရေအတွက်++] = တန်ဖိုး;
    }
    return ပြီးစီးအရေအတွက်;
}
အဝင်အထွက်ရလဒ်အမျိုးပုံစံ ဖိုင်ဒေတာရေး(int ဖိုင်အညွှန်း, const void *ဒေတာ, size_t ဘိုက်အရေအတွက်) {
    if (ဘိုက်အရေအတွက် > INTPTR_MAX) return result(-22);
    if (!ဒေတာ && ဘိုက်အရေအတွက်) return result(-14);
    if (!ဘိုက်အရေအတွက်) return result(jfs_seek(ဖိုင်အညွှန်း, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ဒေတာနေရာ = ဒေတာ;
    size_t ပြီးစီးအရေအတွက် = 0;
    while (ပြီးစီးအရေအတွက် < ဘိုက်အရေအတွက်) {
        int တန်ဖိုး = jfs_write(ဖိုင်အညွှန်း, ဒေတာနေရာ[ပြီးစီးအရေအတွက်]);
        if (တန်ဖိုး < 0) return ပြီးစီးအရေအတွက် ? (အဝင်အထွက်ရလဒ်အမျိုးပုံစံ)ပြီးစီးအရေအတွက် : result(တန်ဖိုး);
        ပြီးစီးအရေအတွက်++;
    }
    return ပြီးစီးအရေအတွက်;
}
int ဖိုင်ပိတ်(int ဖိုင်အညွှန်း) { return result(jfs_close(ဖိုင်အညွှန်း)); }
ဖိုင်အရွေ့အမျိုးပုံစံ ဖိုင်နေရာရွှေ့(int ဖိုင်အညွှန်း, ဖိုင်အရွေ့အမျိုးပုံစံ အရွေ့တန်ဖိုး, int origin) {
    if (အရွေ့တန်ဖိုး < -16384 || အရွေ့တန်ဖိုး > 16384) return result(-22);
    return result(jfs_seek(ဖိုင်အညွှန်း, (int32_t)အရွေ့တန်ဖိုး, origin));
}
int ဖိုင်အချက်အမည်ဖယ်ရှား(const char *လမ်း) { return path_set(လမ်း) < 0 ? -1 : result(jfs_unlink()); }
int ဖိုင်အလျားသတ်မှတ်(int ဖိုင်အညွှန်း, ဖိုင်အရွေ့အမျိုးပုံစံ အရွယ်) {
    if (အရွယ် < 0 || အရွယ် > 16384) return result(-22);
    return result(jfs_truncate(ဖိုင်အညွှန်း, (int32_t)အရွယ်));
}
int ဖိုင်သိုလှောင်အတည်ပြု(int ဖိုင်အညွှန်း) {
    if (result(jfs_size(ဖိုင်အညွှန်း)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 မှားတန်ဖိုး 응답하지 않는다.
}
int ဖိုင်အရွယ်(int ဖိုင်အညွှန်း) { return result(jfs_size(ဖိုင်အညွှန်း)); }

/* ဖိုင် 함수도 독립된 မြန်မာ လုပ်ဆောင်ချက် 심볼로 제공한다. */
int pk_open(const char *လမ်း,int နည်းလမ်းနည်းစနစ်,...) { return ဖိုင်ဖွင့်(လမ်း,နည်းလမ်းနည်းစနစ်); }
အဝင်အထွက်ရလဒ်အမျိုးပုံစံ pk_read(int ဖိုင်,void *ဒေတာ,size_t အရေအတွက်) { return ဖိုင်ဒေတာဖတ်(ဖိုင်,ဒေတာ,အရေအတွက်); }
အဝင်အထွက်ရလဒ်အမျိုးပုံစံ pk_write(int ဖိုင်,const void *ဒေတာ,size_t အရေအတွက်) { return ဖိုင်ဒေတာရေး(ဖိုင်,ဒေတာ,အရေအတွက်); }
int pk_close(int ဖိုင်) { return ဖိုင်ပိတ်(ဖိုင်); }
ဖိုင်အရွေ့အမျိုးပုံစံ pk_lseek(int ဖိုင်,ဖိုင်အရွေ့အမျိုးပုံစံ အကွာအဝေး,int စီမံကိန်းအမြစ်) { return ဖိုင်နေရာရွှေ့(ဖိုင်,အကွာအဝေး,စီမံကိန်းအမြစ်); }
int pk_unlink(const char *လမ်း) { return ဖိုင်အချက်အမည်ဖယ်ရှား(လမ်း); }
int pk_ftruncate(int ဖိုင်,ဖိုင်အရွေ့အမျိုးပုံစံ အရွယ်) { return ဖိုင်အလျားသတ်မှတ်(ဖိုင်,အရွယ်); }
int pk_fsync(int ဖိုင်) { return ဖိုင်သိုလှောင်အတည်ပြု(ဖိုင်); }
int pk_size(int ဖိုင်) { return ဖိုင်အရွယ်(ဖိုင်); }
