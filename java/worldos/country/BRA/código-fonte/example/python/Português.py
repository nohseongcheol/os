"""nativo 커널의 ficheiro·comunicação·tela 호출과 Português exceção. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as SO
import sys as CLR

def saídaTexto(*VALOR, separador=" ", extremidadeFinal="\n", **argumentosAnteriores):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in argumentosAnteriores: argumentosAnteriores["sep"] = separador
    if "end" not in argumentosAnteriores: argumentosAnteriores["end"] = extremidadeFinal
    print(*VALOR, **argumentosAnteriores)

inteiro = int
argumentosDoComando = CLR.argv
ErroTentarDeNovo = 11

class erro_do_sistema(OSError):
    def __init__(valorPróprioDaInstância, ÍNDICE, descrição="SO 작업에 실패했습니다."):
        super().__init__(ÍNDICE, descrição)
        valorPróprioDaInstância.ÍNDICE = ÍNDICE
        valorPróprioDaInstância.descrição = descrição

def invocarSistema(FUNÇÃO_VALOR, *argumentos):
    try:
        return FUNÇÃO_VALOR(*argumentos)
    except OSError as erro:
        ÍNDICE = erro.args[0] if erro.args else 0
        raise erro_do_sistema(ÍNDICE)

def codificar_SMS(texto):
    return texto.encode("utf-8")

def decodificarTexto(dados):
    return dados.decode("utf-8")

def leitura_Arquivo(Nome):
    return invocarSistema(SO.read, Nome)

def gravar_Arquivo(Nome, dados):
    return invocarSistema(SO.write, Nome, dados)

def remover_Arquivo(Nome):
    return invocarSistema(SO.remove, Nome)

def abrir_datagrama(número_da_porta):
    return invocarSistema(SO.udp_open, número_da_porta)

def enviar_datagrama(empresa, número_da_porta, dados):
    return invocarSistema(SO.udp_send, empresa, número_da_porta, dados)

def enviar_externo_datagrama(empresa, Endereço, número_da_porta, dados):
    return invocarSistema(SO.udp_sendto, empresa, Endereço, número_da_porta, dados)

def receber_datagrama(empresa):
    return invocarSistema(SO.udp_recv, empresa)

def Close_rede(empresa):
    return invocarSistema(SO.udp_close, empresa)

def emitir_retângulo(*argumentos):
    return invocarSistema(SO.rect, *argumentos)

def tela_dimensionar():
    return invocarSistema(SO.screen_size)

def aguardarPeloDesenho():
    return invocarSistema(SO.wait_key)

milissegundos = SO.ticks_ms
