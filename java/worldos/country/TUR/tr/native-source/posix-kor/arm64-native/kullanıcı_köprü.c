// 동일 Türkçe 헤더를 사용하는 별도 EL0 kitaplık. çekirdek_değer 직접 호출판과 혼합 yasakDeğer.
#include "Dosya_ABI.h"
#include "çağrıYap.h"
#include "ağ_ABI.h"
static int hata_kodu;
int *pk_errno_location(void) { return &hata_kodu; }
static intptr_t denetlendi(intptr_t sonuç) { if (sonuç < 0) { hata_kodu = -sonuç; return -1; } return sonuç; }
int pk_open(const char *yol, int açık_Ayarlar, ...) { return denetlendi(kullanıcıÇağrısı(3, (uintptr_t)yol, açık_Ayarlar, 0, 0, 0, 0)); }
girdiÇıktıSonuçTürü pk_read(int Dosya_tanımlayıcı, void *veri_konum, size_t n) { return denetlendi(kullanıcıÇağrısı(2, Dosya_tanımlayıcı, (uintptr_t)veri_konum, n, 0, 0, 0)); }
girdiÇıktıSonuçTürü pk_write(int Dosya_tanımlayıcı, const void *veri_konum, size_t n) { return denetlendi(kullanıcıÇağrısı(1, Dosya_tanımlayıcı, (uintptr_t)veri_konum, n, 0, 0, 0)); }
int pk_close(int Dosya_tanımlayıcı) { return denetlendi(kullanıcıÇağrısı(4, Dosya_tanımlayıcı, 0, 0, 0, 0, 0)); }
Dosya_Ofset_TÜR pk_lseek(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Ofset_değer, int arama_origin) { return denetlendi(kullanıcıÇağrısı(5, Dosya_tanımlayıcı, Ofset_değer, arama_origin, 0, 0, 0)); }
int pk_unlink(const char *yol) { return denetlendi(kullanıcıÇağrısı(11, (uintptr_t)yol, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Boyut) { return denetlendi(kullanıcıÇağrısı(10, Dosya_tanımlayıcı, Boyut, 0, 0, 0, 0)); }
int pk_fsync(int Dosya_tanımlayıcı) { return denetlendi(kullanıcıÇağrısı(12, Dosya_tanımlayıcı, 0, 0, 0, 0, 0)); }
int pk_size(int Dosya_tanımlayıcı) { return denetlendi(kullanıcıÇağrısı(9, Dosya_tanımlayıcı, 0, 0, 0, 0, 0)); }
int pk_socket(int ADRES_Aile, int iletişim_mod, int devir_protokol) { return denetlendi(kullanıcıÇağrısı(32, ADRES_Aile, iletişim_mod, devir_protokol, 0, 0, 0)); }
int pk_bind(int Dosya_tanımlayıcı, const struct pk_sockaddr *ADRES, pk_socklen_t süre_değer) {
    return denetlendi(kullanıcıÇağrısı(33, Dosya_tanımlayıcı, (uintptr_t)ADRES, süre_değer, 0, 0, 0));
}
intptr_t pk_sendto(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY, int Ayarlar, const struct pk_sockaddr *ADRES, pk_socklen_t süre_değer) {
    return denetlendi(kullanıcıÇağrısı(34, Dosya_tanımlayıcı, (uintptr_t)veri, bayt_BAĞ_DEĞ_SAY, Ayarlar, (uintptr_t)ADRES, süre_değer));
}
intptr_t pk_recvfrom(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY, int Ayarlar, struct pk_sockaddr *ADRES, pk_socklen_t *süre_değer) {
    return denetlendi(kullanıcıÇağrısı(35, Dosya_tanımlayıcı, (uintptr_t)veri, bayt_BAĞ_DEĞ_SAY, Ayarlar, (uintptr_t)ADRES, (uintptr_t)süre_değer));
}
int pk_getsockname(int Dosya_tanımlayıcı, struct pk_sockaddr *ADRES, pk_socklen_t *süre_değer) {
    return denetlendi(kullanıcıÇağrısı(36, Dosya_tanımlayıcı, (uintptr_t)ADRES, (uintptr_t)süre_değer, 0, 0, 0));
}
int pk_connect(int Dosya_tanımlayıcı,const struct pk_sockaddr *ADRES,pk_socklen_t süre_değer){return denetlendi(kullanıcıÇağrısı(37,Dosya_tanımlayıcı,(uintptr_t)ADRES,süre_değer,0,0,0));}
int pk_listen(int Dosya_tanımlayıcı,int Bekliyor_BAĞ_DEĞ_SAY){return denetlendi(kullanıcıÇağrısı(38,Dosya_tanımlayıcı,Bekliyor_BAĞ_DEĞ_SAY,0,0,0,0));}
int pk_accept(int Dosya_tanımlayıcı,struct pk_sockaddr *ADRES,pk_socklen_t *süre_değer){return denetlendi(kullanıcıÇağrısı(39,Dosya_tanımlayıcı,(uintptr_t)ADRES,(uintptr_t)süre_değer,0,0,0));}

/* Türkçe 공개 함수의 fiili_veri EL0 gerçekleme. 구조체는 SVC에서 örnek_değer·검증한다. */
int açmak_uç_nokta(int ADRES_Aile,int iletişim_mod,int devir_protokol) {
    return denetlendi(kullanıcıÇağrısı(32,ADRES_Aile,iletişim_mod,devir_protokol,0,0,0));
}
int BIND_ADRES(int uç_nokta,const struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR süre_değer) {
    return denetlendi(kullanıcıÇağrısı(33,uç_nokta,(uintptr_t)ADRES,süre_değer,0,0,0));
}
intptr_t göndermek_veri_birimi_veri(int uç_nokta,const void *veri,size_t öğe_BAĞ_DEĞ_SAY,int seçim_değer,const struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR süre_değer) {
    return denetlendi(kullanıcıÇağrısı(34,uç_nokta,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,seçim_değer,(uintptr_t)ADRES,süre_değer));
}
intptr_t almak_veri_birimi_veri(int uç_nokta,void *veri,size_t öğe_BAĞ_DEĞ_SAY,int seçim_değer,struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR *süre_değer) {
    return denetlendi(kullanıcıÇağrısı(35,uç_nokta,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,seçim_değer,(uintptr_t)ADRES,(uintptr_t)süre_değer));
}
int soketAdresiniOku(int uç_nokta,struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR *süre_değer) {
    return denetlendi(kullanıcıÇağrısı(36,uç_nokta,(uintptr_t)ADRES,(uintptr_t)süre_değer,0,0,0));
}
int bağla_ağ(int uç_nokta,const struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR süre_değer) {
    return denetlendi(kullanıcıÇağrısı(37,uç_nokta,(uintptr_t)ADRES,süre_değer,0,0,0));
}
int ağBağlantısınıBekle(int uç_nokta,int Bekliyor_BAĞ_DEĞ_SAY) {
    return denetlendi(kullanıcıÇağrısı(38,uç_nokta,Bekliyor_BAĞ_DEĞ_SAY,0,0,0,0));
}
int kabul_etmek_ağ_bağlantısı(int uç_nokta,struct yuva_ADRES *ADRES,yuva_ADRES_süre_TÜR *süre_değer) {
    return denetlendi(kullanıcıÇağrısı(39,uç_nokta,(uintptr_t)ADRES,(uintptr_t)süre_değer,0,0,0));
}

/* dosya 함수도 독립된 Türkçe işlev_değer 심볼로 제공한다. */
int açık_Dosya(const char *yol,int metot_mod,...) { return denetlendi(kullanıcıÇağrısı(3,(uintptr_t)yol,metot_mod,0,0,0,0)); }
girdiÇıktıSonuçTürü dosyaVerisiniOku(int dosya,void *veri,size_t öğe_BAĞ_DEĞ_SAY) { return denetlendi(kullanıcıÇağrısı(2,dosya,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,0,0,0)); }
girdiÇıktıSonuçTürü yazma_Dosya_veri(int dosya,const void *veri,size_t öğe_BAĞ_DEĞ_SAY) { return denetlendi(kullanıcıÇağrısı(1,dosya,(uintptr_t)veri,öğe_BAĞ_DEĞ_SAY,0,0,0)); }
int Kapat_Dosya(int dosya) { return denetlendi(kullanıcıÇağrısı(4,dosya,0,0,0,0,0)); }
Dosya_Ofset_TÜR arama_Dosya(int dosya,Dosya_Ofset_TÜR ara,int işlem_kök) { return denetlendi(kullanıcıÇağrısı(5,dosya,ara,işlem_kök,0,0,0)); }
int kaldırmak_Dosya_girdi_ad(const char *yol) { return denetlendi(kullanıcıÇağrısı(11,(uintptr_t)yol,0,0,0,0,0)); }
int küme_Dosya_süre(int dosya,Dosya_Ofset_TÜR Boyut) { return denetlendi(kullanıcıÇağrısı(10,dosya,Boyut,0,0,0,0)); }
int commit_Dosyalar(int dosya) { return denetlendi(kullanıcıÇağrısı(12,dosya,0,0,0,0,0)); }
int dosya_boyutu(int dosya) { return denetlendi(kullanıcıÇağrısı(9,dosya,0,0,0,0,0)); }
