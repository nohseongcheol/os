#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int ຜູກ_ມັດ_ອີເມວ(int 파일서술자, const struct sockaddr *ອີເມວ, socklen_t ອີເມວ_ຄວາມຍາວ);
ssize_t 자료전문보내기(int 파일서술자, const void *ຂໍ້ມູນ, size_t 바이트수, int ການຕັ້ງຄ່າ,
               const struct sockaddr *ອີເມວ, socklen_t ອີເມວ_ຄວາມຍາວ);
ssize_t 자료전문받기(int 파일서술자, void *ຂໍ້ມູນ, size_t 바이트수, int ການຕັ້ງຄ່າ,
                 struct sockaddr *ອີເມວ, socklen_t *ອີເມວ_ຄວາມຍາວ);
int 통신주소읽기(int 파일서술자, struct sockaddr *ອີເມວ, socklen_t *ອີເມວ_ຄວາມຍາວ);
int ປ່ຽນ_ແປງ_ເຄືອຂ່າຍ_ການຕັ້ງຄ່າ(int 파일서술자, int ຊັ້ນ_ຄ່າ, int ການຕັ້ງຄ່າ_ຊື່, const void *ຄ່າ, socklen_t ຄ່າ_ຄວາມຍາວ);
int ການແຈກຄໍາສັບ_ເຄືອຂ່າຍ_ອີເມວ(int 주소체계, const char *ສະຕຣິງ_ຄ່າ, void *ອີເມວ);
const char *ຮູບແບບ_ເຄືອຂ່າຍ_ອີເມວ(int 주소체계, const void *ອີເມວ, char *ສະຕຣິງ_ຄ່າ, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ຄ່າ);
uint32_t ເຄືອຂ່າຍ_ຕົວເລກຈໍານວນເຕັມ(uint32_t ຄ່າ);
uint16_t 장치차례짧은수(uint16_t ຄ່າ);
uint32_t ມືຖື_ລໍາດັບ_ຕົວເລກຈໍານວນເຕັມ(uint32_t ຄ່າ);
#ifdef __cplusplus
}
#endif
#endif
