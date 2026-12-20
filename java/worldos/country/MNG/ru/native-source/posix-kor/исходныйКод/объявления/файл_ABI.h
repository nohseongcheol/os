#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int открыть_файл(const char *файл_ввод_имя, int открыть_Настройки, ...);
int Create_файл(const char *файл_ввод_имя, mode_t предоставление_разрешения_Полномочие);
ssize_t чтение_файл_данные(int файл_дескриптор, void *данные, size_t байт_СЧЁТ);
ssize_t запись_файл_данные(int файл_дескриптор, const void *данные, size_t байт_СЧЁТ);
int Close_файл(int файл_дескриптор);
off_t поиск_файл(int файл_дескриптор, off_t СМЕЩ_ЗНАЧЕН, int задача_корень);
int дубликат_файл_дескриптор(int файл_дескриптор);
int дублироватьДескрипторФайлаВПозиции(int файл_дескриптор, int новыйДескриптор);
int удалить_файл_ввод_имя(const char *файл_ввод_имя);
int сет_файл_длина(int файл_дескриптор, off_t байт_СЧЁТ);
int фиксация_Файлы(int файл_дескриптор);
int чтение_файл_статус(int файл_дескриптор, struct stat *Состояние_ЗНАЧЕН);
int управление_файл_дескриптор(int файл_дескриптор, int команда, ...);
#ifdef __cplusplus
}
#endif
#define нередактируемый_ЗНАЧЕН O_RDONLY
#define доступный_только_на_запись_ЗНАЧЕН O_WRONLY
#define для_чтения_и_записи O_RDWR
#define СоздатьПриОтсутствии O_CREAT
#define создатьНовыйФайл (O_CREAT | O_EXCL)
#define усечь_Оглавление O_TRUNC
#define добавитьВКонец O_APPEND
#define обойтисьБезОжидания O_NONBLOCK
#define СНачала SEEK_SET
#define текущий_корень SEEK_CUR
#define элемент_origin SEEK_END
#define состояние_файла stat
typedef size_t байт_СЧЁТ_ТИП;
typedef ssize_t типРезультатаВводаВывода;
typedef off_t файл_СМЕЩ_ТИП;
#endif
