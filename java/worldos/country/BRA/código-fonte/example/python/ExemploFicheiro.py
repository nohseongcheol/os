from Português import saídaTexto, gravar_Arquivo, leitura_Arquivo, codificar_SMS, decodificarTexto
dados = "PYTHON ficheiro: Português 😀\n"
gravar_Arquivo("python.txt", codificar_SMS(dados))
leitura_SMS_VALOR = decodificarTexto(leitura_Arquivo("python.txt"))
assert leitura_SMS_VALOR == dados
saídaTexto(leitura_SMS_VALOR, extremidadeFinal="")
