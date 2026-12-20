#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int സൃഷ്_ടിക്കുക_അവസാനബിന്ദു(int 주소체계, int 통신종류, int 규약번호);
int బైండ్_చేయి_ഇമെയിൽ(int 파일서술자, const struct sockaddr *ഇമെയിൽ, socklen_t ഇമെയിൽ_ദൈര്_ഘ്യം);
ssize_t 자료전문보내기(int 파일서술자, const void *ഡാറ്റാ, size_t 바이트수, int സജ്ജീകരണം,
               const struct sockaddr *ഇമെയിൽ, socklen_t ഇമെയിൽ_ദൈര്_ഘ്യം);
ssize_t 자료전문받기(int 파일서술자, void *ഡാറ്റാ, size_t 바이트수, int സജ്ജീകരണം,
                 struct sockaddr *ഇമെയിൽ, socklen_t *ഇമെയിൽ_ദൈര്_ഘ്യം);
int 통신주소읽기(int 파일서술자, struct sockaddr *ഇമെയിൽ, socklen_t *ഇമെയിൽ_ദൈര്_ഘ്യം);
int മാറ്റികൊടുക്കുക_നെറ്റ്_വർക്ക്_ക്രമീകരണം(int 파일서술자, int ലെയര്_മൂല്യം, int ക്രമീകരണം_നാ_മം, const void *മൂല്യം, socklen_t മൂല്യം_ദൈര്_ഘ്യം);
int പാര്_സ്_ചെയ്യുക_നെറ്റ്_വർക്ക്_ഇമെയിൽ(int 주소체계, const char *സ്ട്രിംഗ്_മൂല്യം, void *ഇമെയിൽ);
const char *ఫార్మాట్_നെറ്റ്_വർക്ക്_ഇമെയിൽ(int 주소체계, const void *ഇമെയിൽ, char *സ്ട്രിംഗ്_മൂല്യം, socklen_t 용량);
uint16_t 망차례짧은수(uint16_t മൂല്യം);
uint32_t നെറ്റ്_വർക്ക്_പൂര്_ണ്ണസംഖ്യ(uint32_t മൂല്യം);
uint16_t 장치차례짧은수(uint16_t മൂല്യം);
uint32_t മൊബൈൽ_ക്രമം_പൂര്_ണ്ണസംഖ്യ(uint32_t മൂല്യം);
#ifdef __cplusplus
}
#endif
#endif
