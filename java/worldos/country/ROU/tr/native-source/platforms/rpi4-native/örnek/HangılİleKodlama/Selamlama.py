import Türkçe

def selamla(İsim):
    selamlamaMetni = "안녕하세요 " + İsim
    Türkçe.yazma_Dosya("Selamlama.txt", selamlamaMetni)
    Türkçe.metinÇıktısı(Türkçe.metniÇöz(Türkçe.dosyayıOku("Selamlama.txt")))

selamla("누리")
