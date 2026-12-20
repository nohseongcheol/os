import Italiano

def saluta(Nome):
    messaggio_di_saluto = "안녕하세요 " + Nome
    Italiano.scrivere_File("messaggio_di_saluto_ae353e94.txt", messaggio_di_saluto)
    Italiano.uscitaTesto(Italiano.decodificaTesto(Italiano.leggiFile("messaggio_di_saluto_ae353e94.txt")))

saluta("누리")
