"""Independent host TCP/UDP echo peers for native network integration tests."""
import socket
import threading


class eco_acessório:
    def __enter__(valorPróprioDaInstância):
        valorPróprioDaInstância.conexão_visual = socket.socket(); valorPróprioDaInstância.conexão_visual.bind(('127.0.0.1', 0)); valorPróprioDaInstância.conexão_visual.listen(1)
        valorPróprioDaInstância.datagrama_visual = socket.socket(socket.AF_INET, socket.SOCK_DGRAM); valorPróprioDaInstância.datagrama_visual.bind(('127.0.0.1', 0))
        valorPróprioDaInstância.conexão_visual.settimeout(30); valorPróprioDaInstância.datagrama_visual.settimeout(30)
        valorPróprioDaInstância.porta_TCP = valorPróprioDaInstância.conexão_visual.getsockname()[1]; valorPróprioDaInstância.UDP_porta = valorPróprioDaInstância.datagrama_visual.getsockname()[1]
        valorPróprioDaInstância.listaDeErros = []; valorPróprioDaInstância.jáRecebido = {}
        def conexão_visual():
            try:
                conexão_e05f319b, _ = valorPróprioDaInstância.conexão_visual.accept()
                with conexão_e05f319b:
                    conexão_e05f319b.settimeout(5); dados = bytearray()
                    while b'\n' not in dados:
                        fragmento_VALOR = conexão_e05f319b.recv(512)
                        if not fragmento_VALOR: raise RuntimeError('TCP EOF before request')
                        dados.extend(fragmento_VALOR)
                    valorPróprioDaInstância.jáRecebido['tcp'] = bytes(dados); conexão_e05f319b.sendall(dados)
            except Exception as entradaAuxiliar: valorPróprioDaInstância.listaDeErros.append(str(entradaAuxiliar))
        def datagrama_visual():
            try:
                dados, par_VALOR = valorPróprioDaInstância.datagrama_visual.recvfrom(512); valorPróprioDaInstância.jáRecebido['udp'] = dados; valorPróprioDaInstância.datagrama_visual.sendto(dados, par_VALOR)
            except Exception as entradaAuxiliar: valorPróprioDaInstância.listaDeErros.append(str(entradaAuxiliar))
        valorPróprioDaInstância.tarefasConcorrentes = [threading.Thread(target=Arquivo_entrada, daemon=True) for Arquivo_entrada in (conexão_visual, datagrama_visual)]
        for Terminal_entrada in valorPróprioDaInstância.tarefasConcorrentes: Terminal_entrada.start()
        return valorPróprioDaInstância

    def __exit__(valorPróprioDaInstância, *argumento_MATRIZ):
        valorPróprioDaInstância.conexão_visual.close(); valorPróprioDaInstância.datagrama_visual.close()
        for Terminal_entrada in valorPróprioDaInstância.tarefasConcorrentes: Terminal_entrada.join(timeout=1)
