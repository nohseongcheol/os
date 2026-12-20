#!/usr/bin/env python3
"""nativo Java local_Scope 이름을 바꾼다. cadeia_VALOR·주석·externo_VALOR 멤버 이름은 보존한다."""
import json
import re
from pathlib import Path

ação_raiz = Path(__file__).resolve().parents[1]
mapeamento_VALOR = json.loads((ação_raiz / 'Nomenclatura/NomesJava.json').read_text())
parte_expressão = re.compile(r'//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[\w$]+|[^\w\s]', re.UNICODE)
LOG_linha = []
for Diretório_VALOR in ('códigoFonte', 'espaço_do_utilizador/Java', 'JavaLocalizado'):
    for caminho in sorted((ação_raiz / Diretório_VALOR).rglob('*.java')):
        códigoFonte = caminho.read_text()
        listaDeBlocos = list(parte_expressão.finditer(códigoFonte))
        nomeUsado = {parte_entrada.group() for parte_entrada in listaDeBlocos if re.search('[primeiroOperando-힣]', parte_entrada.group())}
        mapeamento_de_arquivo = {}
        for Anterior_item, valorSeguinte in mapeamento_VALOR.items():
            # A pre-existing Korean binding must never be shadowed by renaming.
            novoNome = valorSeguinte
            while novoNome in nomeUsado: novoNome = 'local_Scope' + novoNome
            mapeamento_de_arquivo[Anterior_item] = novoNome
        modificarValor = []
        Anterior_parte = ''
        for parte_entrada in listaDeBlocos:
            palavraLéxica = parte_entrada.group()
            if palavraLéxica.startswith(('//', '/*', '"', "'")): continue
            if palavraLéxica in mapeamento_de_arquivo and Anterior_parte != '.':
                modificarValor.append((parte_entrada.start(), parte_entrada.end(), mapeamento_de_arquivo[palavraLéxica]))
                LOG_linha.append((str(caminho.relative_to(ação_raiz)), palavraLéxica, mapeamento_de_arquivo[palavraLéxica]))
            Anterior_parte = palavraLéxica
        for iniciar, extremidadeFinal, novoNome in reversed(modificarValor): códigoFonte = códigoFonte[:iniciar] + novoNome + códigoFonte[extremidadeFinal:]
        if modificarValor: caminho.write_text(códigoFonte)
(ação_raiz / 'Nomenclatura/CorrespondênciaDeNomesJava.tsv').write_text('ficheiro\t이전\t이후\n' + ''.join('\t'.join(entrada_VALOR_962f286b)+'\n' for entrada_VALOR_962f286b in sorted(set(LOG_linha))))
print('Java Nome Referência alterar_VALOR:', len(LOG_linha))
