#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t типРезультатаВводаВывода;
typedef size_t байт_СЧЁТ_ТИП;
typedef int64_t файл_СМЕЩ_ТИП;
int *pk_errno_location(void);
int pk_open(const char *путь, int открыть_Настройки, ...);
типРезультатаВводаВывода pk_read(int файл_дескриптор, void *данные, size_t байт_СЧЁТ);
типРезультатаВводаВывода pk_write(int файл_дескриптор, const void *данные, size_t байт_СЧЁТ);
int pk_close(int файл_дескриптор);
файл_СМЕЩ_ТИП pk_lseek(int файл_дескриптор, файл_СМЕЩ_ТИП СМЕЩ_ЗНАЧЕН, int поиск_origin);
int pk_unlink(const char *путь);
int pk_ftruncate(int файл_дескриптор, файл_СМЕЩ_ТИП Размер);
int pk_fsync(int файл_дескриптор);
int pk_size(int файл_дескриптор);
int открыть_файл(const char *путь, int метод_МОДА, ...);
типРезультатаВводаВывода чтение_файл_данные(int файл, void *данные, size_t товар_СЧЁТ);
типРезультатаВводаВывода запись_файл_данные(int файл, const void *данные, size_t товар_СЧЁТ);
int Close_файл(int файл);
файл_СМЕЩ_ТИП поиск_файл(int файл, файл_СМЕЩ_ТИП расстояние, int задача_корень);
int удалить_файл_ввод_имя(const char *путь);
int сет_файл_длина(int файл, файл_СМЕЩ_ТИП Размер);
int фиксация_Файлы(int файл);
int размер_файла(int файл);
#ifdef __cplusplus
}
#endif
#define номер_ошибки (*pk_errno_location())
#define нередактируемый_ЗНАЧЕН 0
#define доступный_только_на_запись_ЗНАЧЕН 1
#define для_чтения_и_записи 2
#define СоздатьПриОтсутствии 0x40
#define создатьНовыйФайл 0xc0
#define усечь_Оглавление 0x200
#define добавитьВКонец 0x400
#define СНачала 0
#define текущий_корень 1
#define элемент_origin 2
#endif
