#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int ανοίγω_τελικό_σημείο(int 주소체계, int 통신종류, int 규약번호);
int συνδέω_διεύθυνση(int 파일서술자, const struct sockaddr *διεύθυνση, socklen_t διεύθυνση_διάρκεια);
ssize_t στέλνω_αυτοδύναμο_πακέτο_δεδομένα(int 파일서술자, const void *δεδομένα, size_t 바이트수, int Ρυθμίσεις,
               const struct sockaddr *διεύθυνση, socklen_t διεύθυνση_διάρκεια);
ssize_t λαμβάνω_αυτοδύναμο_πακέτο_δεδομένα(int 파일서술자, void *δεδομένα, size_t 바이트수, int Ρυθμίσεις,
                 struct sockaddr *διεύθυνση, socklen_t *διεύθυνση_διάρκεια);
int 통신주소읽기(int 파일서술자, struct sockaddr *διεύθυνση, socklen_t *διεύθυνση_διάρκεια);
int αλλάζω_δίκτυο_Ρυθμίσεις(int 파일서술자, int επίπεδο_τιμή, int Ρυθμίσεις_όνομα, const void *τιμή, socklen_t τιμή_διάρκεια);
int ανάλυση_αναγνωριστικό_δικτύου(int 주소체계, const char *συμβολοσειρά_τιμή, void *διεύθυνση);
const char *μορφή_αναγνωριστικό_δικτύου(int 주소체계, const void *διεύθυνση, char *συμβολοσειρά_τιμή, socklen_t Δυνατότητα_τιμή);
uint16_t 망차례짧은수(uint16_t τιμή);
uint32_t δίκτυο_ακέραιος(uint32_t τιμή);
uint16_t 장치차례짧은수(uint16_t τιμή);
uint32_t συσκευή_σειρά_ακέραιος(uint32_t τιμή);
#ifdef __cplusplus
}
#endif
#endif
