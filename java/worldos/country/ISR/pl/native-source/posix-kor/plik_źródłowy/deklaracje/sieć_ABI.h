#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Twórca_uczestnik(int 주소체계, int sieć_Rodzaj, int sprawa_identyfikator);
int BIND_ADRES(int Plik_deskryptor, const struct sockaddr *Adres, socklen_t ADRES_długość);
ssize_t wysłać_datagram_dane(int Plik_deskryptor, const void *dane, size_t bajt_ILE_LICZB, int Ustawienia,
               const struct sockaddr *Adres, socklen_t ADRES_długość);
ssize_t odbierać_datagram_dane(int Plik_deskryptor, void *dane, size_t bajt_ILE_LICZB, int Ustawienia,
                 struct sockaddr *Adres, socklen_t *ADRES_długość);
int 통신주소읽기(int Plik_deskryptor, struct sockaddr *Adres, socklen_t *ADRES_długość);
int zmienić_sieć_Ustawienia(int Plik_deskryptor, int warstwa_WARTOŚĆ, int Ustawienia_nazwa, const void *WARTOŚĆ, socklen_t WARTOŚĆ_długość);
int analizować_identyfikator_sieciowy(int 주소체계, const char *ciąg_WARTOŚĆ, void *Adres);
const char *format_identyfikator_sieciowy(int 주소체계, const void *Adres, char *ciąg_WARTOŚĆ, socklen_t pojemność_WARTOŚĆ);
uint16_t 망차례짧은수(uint16_t WARTOŚĆ);
uint32_t sieć_liczba_całkowita(uint32_t WARTOŚĆ);
uint16_t 장치차례짧은수(uint16_t WARTOŚĆ);
uint32_t urządzenie_zamówić_liczba_całkowita(uint32_t WARTOŚĆ);
#ifdef __cplusplus
}
#endif
#endif
