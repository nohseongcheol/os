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

static int result(int стойност) {
    if (стойност < 0) { Номер_на_грешка = -стойност; return -1; }
    return стойност;
}
static int предайПътяНаЯдрото(const char *ПЪТ) {
    if (!ПЪТ) return result(-14);
    size_t length = 0;
    while (length < 64 && ПЪТ[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t долен_индекс_стойност = 0; долен_индекс_стойност < length; долен_индекс_стойност++)
        if (result(jfs_path_byte(долен_индекс_стойност, (unsigned char)ПЪТ[долен_индекс_стойност])) < 0) return -1;
    return 0;
}
int отварям_Файл(const char *ПЪТ, int отварям_Настройки, ...) {
    // в_срок_артикул 파일에는 разрешения 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (предайПътяНаЯдрото(ПЪТ) < 0) return -1;
    return result(jfs_open(отварям_Настройки));
}
입출력결과형 파일자료읽기(int fd, void *данни, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!данни && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *данни_позиция = данни;
    size_t done = 0;
    while (done < count) {
        int стойност = jfs_read(fd);
        if (стойност < 0) return done ? (입출력결과형)done : result(стойност);
        if (стойност == 256) break;
        данни_позиция[done++] = стойност;
    }
    return done;
}
입출력결과형 записване_Файл_данни(int fd, const void *данни, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!данни && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *данни_позиция = данни;
    size_t done = 0;
    while (done < count) {
        int стойност = jfs_write(fd, данни_позиция[done]);
        if (стойност < 0) return done ? (입출력결과형)done : result(стойност);
        done++;
    }
    return done;
}
int затварям_Файл(int fd) { return result(jfs_close(fd)); }
Файл_Изместване_Тип търся_Файл(int fd, Файл_Изместване_Тип Изместване_стойност, int origin) {
    if (Изместване_стойност < -16384 || Изместване_стойност > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Изместване_стойност, origin));
}
int премахвам_Файл_запис_препратка_към_клетка(const char *ПЪТ) { return предайПътяНаЯдрото(ПЪТ) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, Файл_Изместване_Тип Размер) {
    if (Размер < 0 || Размер > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Размер));
}
int фиксиране_място_за_съхранение_на_файлове(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 Невярно 응답하지 않는다.
}
int размер_на_файл(int fd) { return result(jfs_size(fd)); }

/* Файл 함수도 독립된 Български функция_стойност 심볼로 제공한다. */
int pk_open(const char *ПЪТ,int метод_режим,...) { return отварям_Файл(ПЪТ,метод_режим); }
입출력결과형 pk_read(int Файл,void *данни,size_t 개수) { return 파일자료읽기(Файл,данни,개수); }
입출력결과형 pk_write(int Файл,const void *данни,size_t 개수) { return записване_Файл_данни(Файл,данни,개수); }
int pk_close(int Файл) { return затварям_Файл(Файл); }
Файл_Изместване_Тип pk_lseek(int Файл,Файл_Изместване_Тип разстояние,int проект_корен) { return търся_Файл(Файл,разстояние,проект_корен); }
int pk_unlink(const char *ПЪТ) { return премахвам_Файл_запис_препратка_към_клетка(ПЪТ); }
int pk_ftruncate(int Файл,Файл_Изместване_Тип Размер) { return 파일길이정하기(Файл,Размер); }
int pk_fsync(int Файл) { return фиксиране_място_за_съхранение_на_файлове(Файл); }
int pk_size(int Файл) { return размер_на_файл(Файл); }
