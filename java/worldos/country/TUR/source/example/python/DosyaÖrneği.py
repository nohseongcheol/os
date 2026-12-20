from Türkçe import metinÇıktısı, yazma_Dosya, dosyayıOku, kodlamak_SMS, metniÇöz
veri = "PYTHON dosya: Türkçe 😀\n"
yazma_Dosya("python.txt", kodlamak_SMS(veri))
metinDeğeriniOku = metniÇöz(dosyayıOku("python.txt"))
assert metinDeğeriniOku == veri
metinÇıktısı(metinDeğeriniOku, sonlanış="")
