#include "파일규약.h"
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

static int result(int значення) {
    if (значення < 0) { номер_помилки = -значення; return -1; }
    return значення;
}
static int передатиШляхЯдру(const char *шлях) {
    if (!шлях) return result(-14);
    size_t length = 0;
    while (length < 64 && шлях[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t підрядковий_символ_значення = 0; підрядковий_символ_значення < length; підрядковий_символ_значення++)
        if (result(jfs_path_byte(підрядковий_символ_значення, (unsigned char)шлях[підрядковий_символ_значення])) < 0) return -1;
    return 0;
}
int відкрито_Файл(const char *шлях, int відкрито_Настройки, ...) {
    // чинний_елемент 파일에는 дозволи 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (передатиШляхЯдру(шлях) < 0) return -1;
    return result(jfs_open(відкрито_Настройки));
}
입출력결과형 파일자료읽기(int fd, void *дані, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!дані && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *дані_посада = дані;
    size_t done = 0;
    while (done < count) {
        int значення = jfs_read(fd);
        if (значення < 0) return done ? (입출력결과형)done : result(значення);
        if (значення == 256) break;
        дані_посада[done++] = значення;
    }
    return done;
}
입출력결과형 записування_Файл_дані(int fd, const void *дані, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!дані && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *дані_посада = дані;
    size_t done = 0;
    while (done < count) {
        int значення = jfs_write(fd, дані_посада[done]);
        if (значення < 0) return done ? (입출력결과형)done : result(значення);
        done++;
    }
    return done;
}
int Закрити_Файл(int fd) { return result(jfs_close(fd)); }
Файл_Зміщена_копія_Тип шукати_Файл(int fd, Файл_Зміщена_копія_Тип Зміщена_копія_значення, int origin) {
    if (Зміщена_копія_значення < -16384 || Зміщена_копія_значення > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Зміщена_копія_значення, origin));
}
int вилучати_Файл_запис_ім_я(const char *шлях) { return передатиШляхЯдру(шлях) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Файл_Зміщена_копія_Тип Розмір) {
    if (Розмір < 0 || Розмір > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Розмір));
}
int затвердження_файлове_сховище(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Хиба 응답하지 않는다.
}
int розмір_файлу(int fd) { return result(jfs_size(fd)); }

/* файл 함수도 독립된 українська функція_значення 심볼로 제공한다. */
int pk_open(const char *шлях,int метод_режим,...) { return відкрито_Файл(шлях,метод_режим); }
입출력결과형 pk_read(int файл,void *дані,size_t 개수) { return 파일자료읽기(файл,дані,개수); }
입출력결과형 pk_write(int файл,const void *дані,size_t 개수) { return записування_Файл_дані(файл,дані,개수); }
int pk_close(int файл) { return Закрити_Файл(файл); }
Файл_Зміщена_копія_Тип pk_lseek(int файл,Файл_Зміщена_копія_Тип дистанція,int Дії_корінь) { return шукати_Файл(файл,дистанція,Дії_корінь); }
int pk_unlink(const char *шлях) { return вилучати_Файл_запис_ім_я(шлях); }
int pk_ftruncate(int файл,Файл_Зміщена_копія_Тип Розмір) { return 파일길이정하기(файл,Розмір); }
int pk_fsync(int файл) { return затвердження_файлове_сховище(файл); }
int pk_size(int файл) { return розмір_файлу(файл); }
