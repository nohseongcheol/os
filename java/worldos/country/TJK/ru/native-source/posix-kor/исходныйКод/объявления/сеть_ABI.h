#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Create_участник(int схемаАдресации, int сеть_Вид, int номерСоглашения);
int BIND_АДРЕС(int файл_дескриптор, const struct sockaddr *АДРЕС, socklen_t АДРЕС_длина);
ssize_t написать_датаграмма_данные(int файл_дескриптор, const void *данные, size_t байт_СЧЁТ, int Настройки,
               const struct sockaddr *АДРЕС, socklen_t АДРЕС_длина);
ssize_t получить_датаграмма_данные(int файл_дескриптор, void *данные, size_t байт_СЧЁТ, int Настройки,
                 struct sockaddr *АДРЕС, socklen_t *АДРЕС_длина);
int чтение_сокет_АДРЕС(int файл_дескриптор, struct sockaddr *АДРЕС, socklen_t *АДРЕС_длина);
int изменить_сеть_Настройки(int файл_дескриптор, int слой_ЗНАЧЕН, int Настройки_имя, const void *ЗНАЧЕН, socklen_t ЗНАЧЕН_длина);
int анализировать_идентификатор_сети(int схемаАдресации, const char *строка_ЗНАЧЕН, void *АДРЕС);
const char *формат_идентификатор_сети(int схемаАдресации, const void *АДРЕС, char *строка_ЗНАЧЕН, socklen_t емкость_ЗНАЧЕН);
uint16_t короткоеЦелоеВСетевомПорядке(uint16_t ЗНАЧЕН);
uint32_t сеть_целое_число(uint32_t ЗНАЧЕН);
uint16_t короткоеЦелоеВПорядкеУстройства(uint16_t ЗНАЧЕН);
uint32_t устройство_заказ_целое_число(uint32_t ЗНАЧЕН);
#ifdef __cplusplus
}
#endif
#endif
