#include "файл_ABI.h"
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

static int result(int ЗНАЧЕН) {
    if (ЗНАЧЕН < 0) { номер_ошибки = -ЗНАЧЕН; return -1; }
    return ЗНАЧЕН;
}
static int передатьПутьЯдру(const char *путь) {
    if (!путь) return result(-14);
    size_t длина_ЗНАЧЕН = 0;
    while (длина_ЗНАЧЕН < 64 && путь[длина_ЗНАЧЕН]) длина_ЗНАЧЕН++;
    if (result(jfs_path_start((int32_t)длина_ЗНАЧЕН)) < 0) return -1;
    for (size_t подстрочный_ЗНАЧЕН = 0; подстрочный_ЗНАЧЕН < длина_ЗНАЧЕН; подстрочный_ЗНАЧЕН++)
        if (result(jfs_path_byte(подстрочный_ЗНАЧЕН, (unsigned char)путь[подстрочный_ЗНАЧЕН])) < 0) return -1;
    return 0;
}
int открыть_файл(const char *путь, int открыть_Настройки, ...) {
    // текущий_товар 파일에는 разрешения 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (передатьПутьЯдру(путь) < 0) return -1;
    return result(jfs_open(открыть_Настройки));
}
типРезультатаВводаВывода чтение_файл_данные(int файл_дескриптор, void *данные, size_t байт_СЧЁТ) {
    if (байт_СЧЁТ > INTPTR_MAX) return result(-22);
    if (!данные && байт_СЧЁТ) return result(-14);
    if (!байт_СЧЁТ) return result(jfs_seek(файл_дескриптор, 0, 1)) < 0 ? -1 : 0;
    unsigned char *данные_позиция = данные;
    size_t завершено_СЧЁТ = 0;
    while (завершено_СЧЁТ < байт_СЧЁТ) {
        int ЗНАЧЕН = jfs_read(файл_дескриптор);
        if (ЗНАЧЕН < 0) return завершено_СЧЁТ ? (типРезультатаВводаВывода)завершено_СЧЁТ : result(ЗНАЧЕН);
        if (ЗНАЧЕН == 256) break;
        данные_позиция[завершено_СЧЁТ++] = ЗНАЧЕН;
    }
    return завершено_СЧЁТ;
}
типРезультатаВводаВывода запись_файл_данные(int файл_дескриптор, const void *данные, size_t байт_СЧЁТ) {
    if (байт_СЧЁТ > INTPTR_MAX) return result(-22);
    if (!данные && байт_СЧЁТ) return result(-14);
    if (!байт_СЧЁТ) return result(jfs_seek(файл_дескриптор, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *данные_позиция = данные;
    size_t завершено_СЧЁТ = 0;
    while (завершено_СЧЁТ < байт_СЧЁТ) {
        int ЗНАЧЕН = jfs_write(файл_дескриптор, данные_позиция[завершено_СЧЁТ]);
        if (ЗНАЧЕН < 0) return завершено_СЧЁТ ? (типРезультатаВводаВывода)завершено_СЧЁТ : result(ЗНАЧЕН);
        завершено_СЧЁТ++;
    }
    return завершено_СЧЁТ;
}
int Close_файл(int файл_дескриптор) { return result(jfs_close(файл_дескриптор)); }
файл_СМЕЩ_ТИП поиск_файл(int файл_дескриптор, файл_СМЕЩ_ТИП СМЕЩ_ЗНАЧЕН, int поиск_origin) {
    if (СМЕЩ_ЗНАЧЕН < -16384 || СМЕЩ_ЗНАЧЕН > 16384) return result(-22);
    return result(jfs_seek(файл_дескриптор, (int32_t)СМЕЩ_ЗНАЧЕН, поиск_origin));
}
int удалить_файл_ввод_имя(const char *путь) { return передатьПутьЯдру(путь) < 0 ? -1 : result(jfs_unlink()); }
int сет_файл_длина(int файл_дескриптор, файл_СМЕЩ_ТИП Размер) {
    if (Размер < 0 || Размер > 16384) return result(-22);
    return result(jfs_truncate(файл_дескриптор, (int32_t)Размер));
}
int фиксация_Файлы(int файл_дескриптор) {
    if (result(jfs_size(файл_дескриптор)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ЛОЖЬ_ЗНАЧЕН 응답하지 않는다.
}
int размер_файла(int файл_дескриптор) { return result(jfs_size(файл_дескриптор)); }

/* файл 함수도 독립된 русский ФУНКЦИЯ_ЗНАЧЕН 심볼로 제공한다. */
int pk_open(const char *путь,int метод_МОДА,...) { return открыть_файл(путь,метод_МОДА); }
типРезультатаВводаВывода pk_read(int файл,void *данные,size_t товар_СЧЁТ) { return чтение_файл_данные(файл,данные,товар_СЧЁТ); }
типРезультатаВводаВывода pk_write(int файл,const void *данные,size_t товар_СЧЁТ) { return запись_файл_данные(файл,данные,товар_СЧЁТ); }
int pk_close(int файл) { return Close_файл(файл); }
файл_СМЕЩ_ТИП pk_lseek(int файл,файл_СМЕЩ_ТИП расстояние,int задача_корень) { return поиск_файл(файл,расстояние,задача_корень); }
int pk_unlink(const char *путь) { return удалить_файл_ввод_имя(путь); }
int pk_ftruncate(int файл,файл_СМЕЩ_ТИП Размер) { return сет_файл_длина(файл,Размер); }
int pk_fsync(int файл) { return фиксация_Файлы(файл); }
int pk_size(int файл) { return размер_файла(файл); }
