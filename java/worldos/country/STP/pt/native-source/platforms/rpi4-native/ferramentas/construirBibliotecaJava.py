"""nativo JVM용 Português class/JAR와 EL0에 넣을 Leitura 전용 class 자료를 만든다."""
from pathlib import Path
import json
import zipfile


def criarBibliotecaJava(raiz_caminho, Executar_comando):
    (raiz_caminho / 'build/user').mkdir(parents=True, exist_ok=True)
    saída = raiz_caminho / 'build/java-library'
    aula_caminho = saída / 'classes'
    aula_caminho.mkdir(parents=True, exist_ok=True)
    fontes = sorted((raiz_caminho / 'JavaLocalizado').rglob('*.java'))
    Executar_comando(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', aula_caminho] + fontes)
    listaDeEntradas = []
    for endereçoDeOrigem in fontes:
        caminho_relativo = endereçoDeOrigem.relative_to(raiz_caminho / 'JavaLocalizado').with_suffix('.class')
        carga_dados = (aula_caminho / caminho_relativo).read_bytes()
        Nome = str(caminho_relativo).replace('/', '.')
        if len(carga_dados) > 16384 or len(Nome.encode('utf-8')) > 511:
            raise ValueError('JVM class/name limit: ' + Nome)
        listaDeEntradas.append((caminho_relativo, Nome, carga_dados))
    Cabeçalho_VALOR = ['/* Generated class resources; accessed only within the EL0 JVM. */',
              'typedef struct { const char *Nome; const unsigned char *dados; unsigned Tamanho; } 자바자원;']
    for índiceOrdinal, (_, Nome, carga_dados) in enumerate(listaDeEntradas):
        Cabeçalho_VALOR.append('static const unsigned char 자바클래스자료_%d[] = {%s};' % (índiceOrdinal, ','.join(str(SEGUNDO_VALOR) for SEGUNDO_VALOR in carga_dados)))
    Cabeçalho_VALOR.append('static const 자바자원 listaDeClassesJava[] = {')
    for índiceOrdinal, (_, Nome, carga_dados) in enumerate(listaDeEntradas):
        Cabeçalho_VALOR.append('{%s, 자바클래스자료_%d, %d},' % (json.dumps(Nome, ensure_ascii=False), índiceOrdinal, len(carga_dados)))
    Cabeçalho_VALOR.append('};')
    (raiz_caminho / 'build/user/java-resources.h').write_text('\n'.join(Cabeçalho_VALOR) + '\n', encoding='utf-8')
    distribuição_caminho = raiz_caminho / 'dist'; distribuição_caminho.mkdir(exist_ok=True)
    with zipfile.ZipFile(str(distribuição_caminho / 'jkoros-native-korean.jar'), 'w', compression=zipfile.ZIP_DEFLATED) as pacoteJava:
        for caminho_relativo, _, carga_dados in listaDeEntradas:
            msinfo32_exe = zipfile.ZipInfo(str(caminho_relativo), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            pacoteJava.writestr(msinfo32_exe, carga_dados)
    with zipfile.ZipFile(str(distribuição_caminho / 'jkoros-native-korean-sources.zip'), 'w', compression=zipfile.ZIP_DEFLATED) as arquivo:
        for endereçoDeOrigem in fontes:
            msinfo32_exe = zipfile.ZipInfo(str(endereçoDeOrigem.relative_to(raiz_caminho / 'JavaLocalizado')), date_time=(1980, 1, 1, 0, 0, 0)); msinfo32_exe.compress_type = zipfile.ZIP_DEFLATED
            arquivo.writestr(msinfo32_exe, endereçoDeOrigem.read_bytes())
