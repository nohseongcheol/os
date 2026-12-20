// Python -> SVC -> Java RAM files / loopback and external IPv4 UDP / framebuffer.
#include "py/runtime.h"
#include "py/objstr.h"
#include "py/mperrno.h"
#include "çağrıYap.h"
#include "ağ_ABI.h"
static intptr_t denetlendi(intptr_t sonuç) { if (sonuç < 0) mp_raise_OSError(-sonuç); return sonuç; }
static const char *yol_bağımsız_değişken(mp_obj_t değer) {
    size_t öğe_BAĞ_DEĞ_SAY; const char *yol = mp_obj_str_get_data(değer, &öğe_BAĞ_DEĞ_SAY);
    if (!öğe_BAĞ_DEĞ_SAY || öğe_BAĞ_DEĞ_SAY > 63) mp_raise_OSError(36 /* ENAMETOOLONG */);
    for (size_t sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY; sıraDizini++) if (!yol[sıraDizini]) mp_raise_OSError(MP_EINVAL);
    return yol;
}
static mp_obj_t dosyayıOku(mp_obj_t İsim) {
    intptr_t dosya_tanıtıcısı = denetlendi(kullanıcıÇağrısı(3, (uintptr_t)yol_bağımsız_değişken(İsim), 0, 0, 0, 0, 0));
    // Allocate before opening would need a maximum-sized buffer. Protect fd across allocation failure.
    nlr_buf_t yerelOlmayanDönüş;
    if (nlr_push(&yerelOlmayanDönüş) == 0) {
        size_t Boyut = denetlendi(kullanıcıÇağrısı(9, dosya_tanıtıcısı, 0, 0, 0, 0, 0));
        vstr_t veri; vstr_init_len(&veri, Boyut);
        intptr_t sonuç = kullanıcıÇağrısı(2, dosya_tanıtıcısı, (uintptr_t)veri.buf, Boyut, 0, 0, 0);
        denetlendi(sonuç); veri.len = sonuç;
        mp_obj_t değer = mp_obj_new_bytes_from_vstr(&veri);
        nlr_pop(); kullanıcıÇağrısı(4, dosya_tanıtıcısı, 0, 0, 0, 0, 0); return değer;
    }
    kullanıcıÇağrısı(4, dosya_tanıtıcısı, 0, 0, 0, 0, 0); nlr_jump(yerelOlmayanDönüş.ret_val);
}
static MP_DEFINE_CONST_FUN_OBJ_1(Dosya_Okuyucu_nesne, dosyayıOku);
static mp_obj_t standartGirdiyiOku(mp_obj_t kapasiteSınırı) {
    mp_int_t Boyut=mp_obj_get_int(kapasiteSınırı);
    if(Boyut<0||Boyut>16384) mp_raise_OSError(MP_EINVAL);
    vstr_t veri; vstr_init_len(&veri,Boyut);
    intptr_t öğe_BAĞ_DEĞ_SAY=kullanıcıÇağrısı(2,0,(uintptr_t)veri.buf,Boyut,0,0,0);
    if(öğe_BAĞ_DEĞ_SAY<0) { vstr_clear(&veri); denetlendi(öğe_BAĞ_DEĞ_SAY); }
    veri.len=öğe_BAĞ_DEĞ_SAY; return mp_obj_new_bytes_from_vstr(&veri);
}
static MP_DEFINE_CONST_FUN_OBJ_1(STDIN_Okuyucu_nesne, standartGirdiyiOku);
static mp_obj_t yazma_Dosya(mp_obj_t İsim, mp_obj_t içerik_değer) {
    const char *yol = yol_bağımsız_değişken(İsim);
    mp_buffer_info_t veri; mp_get_buffer_raise(içerik_değer, &veri, MP_BUFFER_READ);
    if (veri.len > 16384) mp_raise_OSError(MP_EFBIG);
    intptr_t dosya_tanıtıcısı = denetlendi(kullanıcıÇağrısı(3, (uintptr_t)yol, 577, 0, 0, 0, 0));
    intptr_t girdi_BAĞ_DEĞ_SAY = kullanıcıÇağrısı(1, dosya_tanıtıcısı, (uintptr_t)veri.buf, veri.len, 0, 0, 0);
    kullanıcıÇağrısı(4, dosya_tanıtıcısı, 0, 0, 0, 0, 0); return mp_obj_new_int(denetlendi(girdi_BAĞ_DEĞ_SAY));
}
static MP_DEFINE_CONST_FUN_OBJ_2(Dosya_Yazar_nesne, yazma_Dosya);
static mp_obj_t kaldırmak_Dosya(mp_obj_t İsim) { denetlendi(kullanıcıÇağrısı(11, (uintptr_t)yol_bağımsız_değişken(İsim), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(dosyaSiliciNesne, kaldırmak_Dosya);
static mp_obj_t Paint_dikdörtgen(size_t öğe_BAĞ_DEĞ_SAY, const mp_obj_t *bağımsız_değişken_DİZİ) {
    (void)öğe_BAĞ_DEĞ_SAY; unsigned ilkDeğer[5]; for (unsigned sıraDizini = 0; sıraDizini < 5; sıraDizini++) ilkDeğer[sıraDizini] = mp_obj_get_int(bağımsız_değişken_DİZİ[sıraDizini]);
    denetlendi(ekranDikdörtgeni(ilkDeğer[0], ilkDeğer[1], ilkDeğer[2], ilkDeğer[3], ilkDeğer[4])); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(dikdörtgen_nesne, 5, 5, Paint_dikdörtgen);
static mp_obj_t ekranBoyutunuOku(void) {
    mp_obj_t Boyut[2] = {mp_obj_new_int(denetlendi(ekranGenişliğiniOku())), mp_obj_new_int(denetlendi(ekranYüksekliğiniOku()))};
    return mp_obj_new_tuple(2, Boyut);
}
static MP_DEFINE_CONST_FUN_OBJ_0(ekranBoyutuNesnesi, ekranBoyutunuOku);
static mp_obj_t ekranGirdisiniBekle(void) { return mp_obj_new_int(denetlendi(ekranTuşunuBekle())); }
static MP_DEFINE_CONST_FUN_OBJ_0(ekranBeklemeNesnesi, ekranGirdisiniBekle);
static mp_obj_t Saat_değer(void) { return mp_obj_new_int_from_uint(kullanıcıÇağrısı(7, 0, 0, 0, 0, 0, 0)); }
static MP_DEFINE_CONST_FUN_OBJ_0(Saat_nesne, Saat_değer);
static mp_obj_t UDP_açık(mp_obj_t bağlantı_noktası_numarası) {
    int veri_konum = mp_obj_get_int(bağlantı_noktası_numarası); if (veri_konum < 0 || veri_konum > 65535) mp_raise_OSError(MP_EINVAL);
    intptr_t dosya_tanıtıcısı = denetlendi(kullanıcıÇağrısı(32, AF_INET, SOCK_DGRAM, 0, 0, 0, 0));
    struct pk_sockaddr_in ilkDeğer = {0}; ilkDeğer.sin_family = AF_INET; ilkDeğer.sin_port = pk_htons(veri_konum); ilkDeğer.sin_addr.s_addr = 0;
    intptr_t sonuç = kullanıcıÇağrısı(33, dosya_tanıtıcısı, (uintptr_t)&ilkDeğer, sizeof(ilkDeğer), 0, 0, 0);
    if (sonuç < 0) { kullanıcıÇağrısı(4, dosya_tanıtıcısı, 0, 0, 0, 0, 0); denetlendi(sonuç); }
    return mp_obj_new_int(dosya_tanıtıcısı);
}
static MP_DEFINE_CONST_FUN_OBJ_1(UDP_açık_OBJ, UDP_açık);
static mp_obj_t UDP_göndermek(mp_obj_t dosya_tanıtıcısı, mp_obj_t bağlantı_noktası_numarası, mp_obj_t içerik_değer) {
    int veri_konum = mp_obj_get_int(bağlantı_noktası_numarası); if (veri_konum < 1 || veri_konum > 65535) mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t veri; mp_get_buffer_raise(içerik_değer, &veri, MP_BUFFER_READ);
    struct pk_sockaddr_in ilkDeğer = {0}; ilkDeğer.sin_family = AF_INET; ilkDeğer.sin_port = pk_htons(veri_konum); ilkDeğer.sin_addr.s_addr = pk_htonl(0x7f000001);
    return mp_obj_new_int(denetlendi(kullanıcıÇağrısı(34, mp_obj_get_int(dosya_tanıtıcısı), (uintptr_t)veri.buf, veri.len, 0, (uintptr_t)&ilkDeğer, sizeof(ilkDeğer))));
}
static MP_DEFINE_CONST_FUN_OBJ_3(UDP_göndermek_OBJ, UDP_göndermek);
static uint32_t internetAdresiniOku(mp_obj_t değer) {
    size_t süre_değer; const char *metin=mp_obj_str_get_data(değer,&süre_değer);
    unsigned geçerli_konum=0; uint32_t ADRES=0;
    for(unsigned altParçaDeğeri=0;altParçaDeğeri<4;altParçaDeğeri++) {
        unsigned değer=0,rakam_BAĞ_DEĞ_SAY=0;
        while(geçerli_konum<süre_değer&&metin[geçerli_konum]>='0'&&metin[geçerli_konum]<='9') {
            değer=değer*10+metin[geçerli_konum++]-'0'; if(++rakam_BAĞ_DEĞ_SAY>3||değer>255)mp_raise_OSError(MP_EINVAL);
        }
        if(!rakam_BAĞ_DEĞ_SAY)mp_raise_OSError(MP_EINVAL);
        ADRES=ADRES<<8|değer;
        if(altParçaDeğeri<3&&(geçerli_konum>=süre_değer||metin[geçerli_konum++]!='.'))mp_raise_OSError(MP_EINVAL);
    }
    if(geçerli_konum!=süre_değer)mp_raise_OSError(MP_EINVAL);
    return ADRES;
}
static mp_obj_t udpHedefeGönder(size_t girdi_BAĞ_DEĞ_SAY, const mp_obj_t *bağımsız_değişken_DİZİ) {
    (void)girdi_BAĞ_DEĞ_SAY; uint32_t ADRES=internetAdresiniOku(bağımsız_değişken_DİZİ[1]);
    int bağlantı_noktası_numarası=mp_obj_get_int(bağımsız_değişken_DİZİ[2]);if(bağlantı_noktası_numarası<1||bağlantı_noktası_numarası>65535)mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t veri;mp_get_buffer_raise(bağımsız_değişken_DİZİ[3],&veri,MP_BUFFER_READ);
    struct pk_sockaddr_in hedef={0};hedef.sin_family=AF_INET;hedef.sin_port=pk_htons(bağlantı_noktası_numarası);hedef.sin_addr.s_addr=pk_htonl(ADRES);
    return mp_obj_new_int(denetlendi(kullanıcıÇağrısı(34,mp_obj_get_int(bağımsız_değişken_DİZİ[0]),(uintptr_t)veri.buf,veri.len,0,(uintptr_t)&hedef,sizeof(hedef))));
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(udpNesnesiniHedefeGönder,4,4,udpHedefeGönder);
static mp_obj_t udpAl(mp_obj_t dosya_tanıtıcısı) {
    unsigned char veri[512]; struct pk_sockaddr_in eş_değer; pk_socklen_t süre_veri = sizeof(eş_değer);
    intptr_t Boyut = denetlendi(kullanıcıÇağrısı(35, mp_obj_get_int(dosya_tanıtıcısı), (uintptr_t)veri, 512, 0, (uintptr_t)&eş_değer, (uintptr_t)&süre_veri));
    mp_obj_t değerDizisi[2] = {mp_obj_new_bytes(veri, Boyut), MP_OBJ_NEW_SMALL_INT(pk_htons(eş_değer.sin_port))};
    return mp_obj_new_tuple(2, değerDizisi);
}
static MP_DEFINE_CONST_FUN_OBJ_1(udpNesnesineAl, udpAl);
static mp_obj_t UDP_Kapat(mp_obj_t dosya_tanıtıcısı) { denetlendi(kullanıcıÇağrısı(4, mp_obj_get_int(dosya_tanıtıcısı), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(UDP_Kapat_OBJ, UDP_Kapat);
static mp_obj_t açık_akış(void) {
    return mp_obj_new_int(denetlendi(kullanıcıÇağrısı(32,bulut_Aile,akış_ağ,akış_aktarım_protokolü,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_0(akışAçıcıNesne,açık_akış);
static mp_obj_t bağla_akış(mp_obj_t uç_nokta,mp_obj_t ADRES_SMS,mp_obj_t Dizin) {
    int bağlantı_noktası_numarası=mp_obj_get_int(Dizin); if(bağlantı_noktası_numarası<1||bağlantı_noktası_numarası>65535)mp_raise_OSError(MP_EINVAL);
    struct bulut_yuva_ADRES ADRES={0}; ADRES.ADRES_Aile=bulut_Aile;
    ADRES.bağlantı_noktası_numarası=ağSıralıKısaTamsayı(bağlantı_noktası_numarası); ADRES.İnternet_adresi.ADRES_değer=ağ_bilgi(internetAdresiniOku(ADRES_SMS));
    denetlendi(kullanıcıÇağrısı(37,mp_obj_get_int(uç_nokta),(uintptr_t)&ADRES,sizeof(ADRES),0,0,0));
    return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_3(akış_Bağlayıcı_nesne,bağla_akış);
static mp_obj_t akışıOku(mp_obj_t uç_nokta,mp_obj_t kapasiteSınırı) {
    int süre_değer=mp_obj_get_int(kapasiteSınırı); if(süre_değer<1||süre_değer>512)mp_raise_OSError(MP_EINVAL);
    unsigned char veri[512];
    intptr_t öğe_BAĞ_DEĞ_SAY=denetlendi(kullanıcıÇağrısı(2,mp_obj_get_int(uç_nokta),(uintptr_t)veri,süre_değer,0,0,0));
    return mp_obj_new_bytes(veri,öğe_BAĞ_DEĞ_SAY);
}
static MP_DEFINE_CONST_FUN_OBJ_2(akış_Okuyucu_nesne,akışıOku);
static mp_obj_t yazma_akış(mp_obj_t uç_nokta,mp_obj_t içerik_değer) {
    mp_buffer_info_t veri; mp_get_buffer_raise(içerik_değer,&veri,MP_BUFFER_READ);
    return mp_obj_new_int(denetlendi(kullanıcıÇağrısı(1,mp_obj_get_int(uç_nokta),(uintptr_t)veri.buf,veri.len,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_2(akış_Yazar_nesne,yazma_akış);
static mp_obj_t geçiciOlarakBekle(mp_obj_t zaman_değeri) {
    denetlendi(kullanıcıÇağrısı(17,mp_obj_get_int(zaman_değeri),0,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(bekle_nesne,geçiciOlarakBekle);
static mp_obj_t girdi_Tip(mp_obj_t İsim) {
    return mp_obj_new_int(denetlendi(kullanıcıÇağrısı(18,(uintptr_t)yol_bağımsız_değişken(İsim),0,0,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_1(girdi_Tip_nesne,girdi_Tip);
static mp_obj_t açmak_dizin(mp_obj_t İsim) {
    denetlendi(kullanıcıÇağrısı(18,(uintptr_t)yol_bağımsız_değişken(İsim),1,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(dizin_yazar_nesne,açmak_dizin);
static mp_obj_t kaldırmak_dizin(mp_obj_t İsim) {
    denetlendi(kullanıcıÇağrısı(18,(uintptr_t)yol_bağımsız_değişken(İsim),2,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(dizinSiliciNesne,kaldırmak_dizin);
static const mp_rom_map_elem_t modülAdları[] = {
    { MP_ROM_QSTR(MP_QSTR___name__), MP_ROM_QSTR(MP_QSTR_jkoros) },
    { MP_ROM_QSTR(MP_QSTR_tcp_open), MP_ROM_PTR(&akışAçıcıNesne) },
    { MP_ROM_QSTR(MP_QSTR_tcp_connect), MP_ROM_PTR(&akış_Bağlayıcı_nesne) },
    { MP_ROM_QSTR(MP_QSTR_tcp_read), MP_ROM_PTR(&akış_Okuyucu_nesne) },
    { MP_ROM_QSTR(MP_QSTR_tcp_write), MP_ROM_PTR(&akış_Yazar_nesne) },
    { MP_ROM_QSTR(MP_QSTR_sleep_ms), MP_ROM_PTR(&bekle_nesne) },
    { MP_ROM_QSTR(MP_QSTR_path_kind), MP_ROM_PTR(&girdi_Tip_nesne) },
    { MP_ROM_QSTR(MP_QSTR_mkdir), MP_ROM_PTR(&dizin_yazar_nesne) },
    { MP_ROM_QSTR(MP_QSTR_rmdir), MP_ROM_PTR(&dizinSiliciNesne) },
    { MP_ROM_QSTR(MP_QSTR_stdin), MP_ROM_PTR(&STDIN_Okuyucu_nesne) },
    { MP_ROM_QSTR(MP_QSTR_read), MP_ROM_PTR(&Dosya_Okuyucu_nesne) },
    { MP_ROM_QSTR(MP_QSTR_write), MP_ROM_PTR(&Dosya_Yazar_nesne) },
    { MP_ROM_QSTR(MP_QSTR_remove), MP_ROM_PTR(&dosyaSiliciNesne) },
    { MP_ROM_QSTR(MP_QSTR_rect), MP_ROM_PTR(&dikdörtgen_nesne) },
    { MP_ROM_QSTR(MP_QSTR_screen_size), MP_ROM_PTR(&ekranBoyutuNesnesi) },
    { MP_ROM_QSTR(MP_QSTR_wait_key), MP_ROM_PTR(&ekranBeklemeNesnesi) },
    { MP_ROM_QSTR(MP_QSTR_ticks_ms), MP_ROM_PTR(&Saat_nesne) },
    { MP_ROM_QSTR(MP_QSTR_udp_open), MP_ROM_PTR(&UDP_açık_OBJ) },
    { MP_ROM_QSTR(MP_QSTR_udp_send), MP_ROM_PTR(&UDP_göndermek_OBJ) },
    { MP_ROM_QSTR(MP_QSTR_udp_sendto), MP_ROM_PTR(&udpNesnesiniHedefeGönder) },
    { MP_ROM_QSTR(MP_QSTR_udp_recv), MP_ROM_PTR(&udpNesnesineAl) },
    { MP_ROM_QSTR(MP_QSTR_udp_close), MP_ROM_PTR(&UDP_Kapat_OBJ) },
};
static MP_DEFINE_CONST_DICT(modülGenelDeğişkenleri, modülAdları);
const mp_obj_module_t jkoros_module = { .base = {&mp_type_module}, .globals = (mp_obj_dict_t *)&modülGenelDeğişkenleri };
MP_REGISTER_MODULE(MP_QSTR_jkoros, jkoros_module);
