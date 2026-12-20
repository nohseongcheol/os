#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 통신종단점만들기(int 주소체계, int 통신종류, int 규약번호);
int BOPHELELA_idilesi(int 파일서술자, const struct sockaddr *idilesi, socklen_t idilesi_ubude);
ssize_t 자료전문보내기(int 파일서술자, const void *iingcombolo, size_t 바이트수, int Imimiselo,
               const struct sockaddr *idilesi, socklen_t idilesi_ubude);
ssize_t 자료전문받기(int 파일서술자, void *iingcombolo, size_t 바이트수, int Imimiselo,
                 struct sockaddr *idilesi, socklen_t *idilesi_ubude);
int 통신주소읽기(int 파일서술자, struct sockaddr *idilesi, socklen_t *idilesi_ubude);
int tshintsha_Inethiwekhi_Iisetingi(int 파일서술자, int ileya_ixabiso, int Iisetingi_igama, const void *ixabiso, socklen_t ixabiso_ubude);
int ingcaciso_yegama_Inethiwekhi_idilesi(int 주소체계, const char *uluhlu_lweekharektha_ixabiso, void *idilesi);
const char *fomatha_Inethiwekhi_idilesi(int 주소체계, const void *idilesi, char *uluhlu_lweekharektha_ixabiso, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t ixabiso);
uint32_t Inethiwekhi_inani_elipheleleyo(uint32_t ixabiso);
uint16_t 장치차례짧은수(uint16_t ixabiso);
uint32_t isixhobo_ulandelelwano_inani_elipheleleyo(uint32_t ixabiso);
#ifdef __cplusplus
}
#endif
#endif
