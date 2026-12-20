"""Öz 커널의 dosya·iletişim·ekran 호출과 Türkçe özel_durum. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as işletim_sistemi
import sys as CLR

def metinÇıktısı(*değer, ayıraç=" ", sonlanış="\n", **eskiArgümanlar):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in eskiArgümanlar: eskiArgümanlar["sep"] = ayıraç
    if "end" not in eskiArgümanlar: eskiArgümanlar["end"] = sonlanış
    print(*değer, **eskiArgümanlar)

bilgi = int
komutArgümanları = CLR.argv
YenidenDeneHatası = 11

class sistem_hatası(OSError):
    def __init__(özDeğer, Dizin, Açıklama="işletim_sistemi 작업에 실패했습니다."):
        super().__init__(Dizin, Açıklama)
        özDeğer.Dizin = Dizin
        özDeğer.Açıklama = Açıklama

def sistemÇağrısıYap(işlev_değer, *bağımsız_değişkenler):
    try:
        return işlev_değer(*bağımsız_değişkenler)
    except OSError as hata:
        Dizin = hata.args[0] if hata.args else 0
        raise sistem_hatası(Dizin)

def kodlamak_SMS(metin):
    return metin.encode("utf-8")

def metniÇöz(veri):
    return veri.decode("utf-8")

def dosyayıOku(İsim):
    return sistemÇağrısıYap(işletim_sistemi.read, İsim)

def yazma_Dosya(İsim, veri):
    return sistemÇağrısıYap(işletim_sistemi.write, İsim, veri)

def kaldırmak_Dosya(İsim):
    return sistemÇağrısıYap(işletim_sistemi.remove, İsim)

def açık_veri_birimi(bağlantı_noktası_numarası):
    return sistemÇağrısıYap(işletim_sistemi.udp_open, bağlantı_noktası_numarası)

def göndermek_veri_birimi(uç_nokta, bağlantı_noktası_numarası, veri):
    return sistemÇağrısıYap(işletim_sistemi.udp_send, uç_nokta, bağlantı_noktası_numarası, veri)

def göndermek_dış_veri_birimi(uç_nokta, ADRES, bağlantı_noktası_numarası, veri):
    return sistemÇağrısıYap(işletim_sistemi.udp_sendto, uç_nokta, ADRES, bağlantı_noktası_numarası, veri)

def almak_veri_birimi(uç_nokta):
    return sistemÇağrısıYap(işletim_sistemi.udp_recv, uç_nokta)

def Kapat_ağ(uç_nokta):
    return sistemÇağrısıYap(işletim_sistemi.udp_close, uç_nokta)

def Çizim_dikdörtgen(*bağımsız_değişkenler):
    return sistemÇağrısıYap(işletim_sistemi.rect, *bağımsız_değişkenler)

def ekranBoyutu():
    return sistemÇağrısıYap(işletim_sistemi.screen_size)

def çizimiBekle():
    return sistemÇağrısıYap(işletim_sistemi.wait_key)

milisaniye = işletim_sistemi.ticks_ms
