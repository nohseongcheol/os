from Português import saídaTexto, abrir_datagrama, enviar_externo_datagrama, receber_datagrama, Close_rede, milissegundos
from Português import erro_do_sistema, ErroTentarDeNovo, codificar_SMS, argumentosDoComando, inteiro
empresa = abrir_datagrama(0)
try:
    datagrama = codificar_SMS("PYTHON UDP Português")
    enviar_externo_datagrama(empresa, "10.0.2.2", inteiro(argumentosDoComando[1]), datagrama)
    iniciar = milissegundos()
    while True:
        try:
            resposta, porta_VALOR = receber_datagrama(empresa)
            break
        except erro_do_sistema as erro:
            if erro.ÍNDICE != ErroTentarDeNovo or milissegundos() - iniciar >= 700:
                raise
    assert resposta == datagrama
    saídaTexto("PYTHON 네트워크 verificar: UDP Português")
finally:
    Close_rede(empresa)
