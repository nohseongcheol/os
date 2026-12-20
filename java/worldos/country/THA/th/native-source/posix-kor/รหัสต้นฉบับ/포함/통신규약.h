#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int เปิด_ปลายทาง(int 주소체계, int 통신종류, int กรณี_หมายเลข);
int ผูก_อีเมล(int 파일서술자, const struct sockaddr *อีเมล, socklen_t 주소길이);
ssize_t ส่ง_เดตาแกรม_ข้อมูล(int 파일서술자, const void *ข้อมูล, size_t 바이트수, int ตั้งค่า,
               const struct sockaddr *อีเมล, socklen_t 주소길이);
ssize_t รับ_เดตาแกรม_ข้อมูล(int 파일서술자, void *ข้อมูล, size_t 바이트수, int ตั้งค่า,
                 struct sockaddr *อีเมล, socklen_t *주소길이);
int 통신주소읽기(int 파일서술자, struct sockaddr *อีเมล, socklen_t *주소길이);
int เปลี่ยนแปลง_เครือข่าย_การตั้งค่า(int 파일서술자, int เลเยอร์_ค่า, int การตั้งค่า_ชื่อ, const void *ค่า, socklen_t 값길이);
int แยกวิเคราะห์_รหัสเครือข่าย(int 주소체계, const char *สตริง_ค่า, void *อีเมล);
const char *รูปแบบ_รหัสเครือข่าย(int 주소체계, const void *อีเมล, char *สตริง_ค่า, socklen_t ความจุ_ค่า);
uint16_t 망차례짧은수(uint16_t ค่า);
uint32_t เครือข่าย_จํานวนเต็ม(uint32_t ค่า);
uint16_t 장치차례짧은수(uint16_t ค่า);
uint32_t อุปกรณ์_ลําดับ_จํานวนเต็ม(uint32_t ค่า);
#ifdef __cplusplus
}
#endif
#endif
