#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int açmak_uç_nokta(int adreslemeDüzeni, int ağ_Tip, int sözleşmeNumarası);
int BIND_ADRES(int Dosya_tanımlayıcı, const struct sockaddr *ADRES, socklen_t ADRES_süre);
ssize_t göndermek_veri_birimi_veri(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY, int Ayarlar,
               const struct sockaddr *ADRES, socklen_t ADRES_süre);
ssize_t almak_veri_birimi_veri(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY, int Ayarlar,
                 struct sockaddr *ADRES, socklen_t *ADRES_süre);
int soketAdresiniOku(int Dosya_tanımlayıcı, struct sockaddr *ADRES, socklen_t *ADRES_süre);
int değiştirmek_ağ_Ayarlar(int Dosya_tanımlayıcı, int katman_değer_e65604ef, int Ayarlar_ad, const void *değer, socklen_t değer_süre);
int ayrıştırmak_ağ_kimliği(int adreslemeDüzeni, const char *dize_değer, void *ADRES);
const char *biçim_ağ_kimliği(int adreslemeDüzeni, const void *ADRES, char *dize_değer, socklen_t kapasite_değer);
uint16_t ağSıralıKısaTamsayı(uint16_t değer);
uint32_t ağ_bilgi(uint32_t değer);
uint16_t aygıtBaytSıralıKısaTamsayı(uint16_t değer);
uint32_t cihaz_düzen_bilgi(uint32_t değer);
#ifdef __cplusplus
}
#endif
#endif
