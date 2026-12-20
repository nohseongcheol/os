import Português

def saudar(Nome):
    saudação = "안녕하세요 " + Nome
    Português.gravar_Arquivo("saudação_ae353e94.txt", saudação)
    Português.saídaTexto(Português.descodificarTexto(Português.leitura_Arquivo("saudação_ae353e94.txt")))

saudar("누리")
