#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int ליצור_משתתף(int 주소체계, int 통신종류, int 규약번호);
int לאגד_למען(int 파일서술자, const struct sockaddr *למען, socklen_t 주소길이);
ssize_t שלח_יחידת_נתונים_נתונים(int 파일서술자, const void *נתונים, size_t 바이트수, int הגדרות,
               const struct sockaddr *למען, socklen_t 주소길이);
ssize_t לקבל_יחידת_נתונים_נתונים(int 파일서술자, void *נתונים, size_t 바이트수, int הגדרות,
                 struct sockaddr *למען, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *למען, socklen_t *주소길이);
int שנה_רשת_הגדרות(int 파일서술자, int שכבה_ערך, int הגדרות_שם, const void *ערך, socklen_t 값길이);
int ניתוח_מבנה_טקסט_מזהה_רשת(int 주소체계, const char *מחרוזת_ערך, void *למען);
const char *לעצב_מזהה_רשת(int 주소체계, const void *למען, char *מחרוזת_ערך, socklen_t קיבולת_ערך);
uint16_t 망차례짧은수(uint16_t ערך);
uint32_t רשת_מספר_שלם(uint32_t ערך);
uint16_t 장치차례짧은수(uint16_t ערך);
uint32_t התקן_סדר_מספר_שלם(uint32_t ערך);
#ifdef __cplusplus
}
#endif
#endif
