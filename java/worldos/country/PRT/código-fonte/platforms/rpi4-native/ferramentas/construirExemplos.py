"""Embed boot-installed guest examples; canonical sources live in jkoros/example."""
import hashlib
import json
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'tools'))
from ip_config import read_config, configure_guest_text
from construirBibliotecaJava import criarBibliotecaJava


def criarExemplos(raiz_caminho, repositório_caminho, Executar_comando):
    dadosDeOrigem=repositório_caminho/'example';RC_dados=raiz_caminho/'build/examples';RC_dados.mkdir(parents=True,exist_ok=True)
    aula_caminho=RC_dados/'classes';aula_caminho.mkdir(exist_ok=True)
    criarBibliotecaJava(raiz_caminho,Executar_comando)
    ip_settings = read_config(raiz_caminho)
    def guest_bytes(path):
        data = path.read_bytes()
        return configure_guest_text(data.decode('utf-8'), ip_settings).encode('utf-8') if path.suffix in ('.java','.py','.c','.h','.md') else data
    java_sources = RC_dados/'java-source'; java_sources.mkdir(exist_ok=True)
    executarJava=[]
    for path in sorted((dadosDeOrigem/'java').glob('*.java')):
        target = java_sources/path.name; target.write_bytes(guest_bytes(path)); executarJava.append(target)
    Executar_comando(['javac','--release','8','-encoding','UTF-8','-cp',raiz_caminho/'build/java-library/classes','-d',aula_caminho]+executarJava)
    instrução_SEQUÊNCIA=['public final class PacoteDeExemplos { public static int instalar_VALOR(int Idioma) { int valorProcessado;',
          'valorProcessado=InterpretadorComandos.pastaDeExemplos("/example"); if(valorProcessado<0)return valorProcessado;']
    grupo_manifesto={}
    LEIAME=guest_bytes(dadosDeOrigem/'README.md')
    if len(LEIAME)>16384: raise ValueError('example README exceeds native VFS limit')
    instrução_SEQUÊNCIA.append('valorProcessado=InterpretadorComandos.ficheiroDeExemplo("/example/README.md","%s"); if(valorProcessado<0)return valorProcessado;'%LEIAME.hex())
    grupo_manifesto['/example/README.md']={'bytes':len(LEIAME),'sha256':hashlib.sha256(LEIAME).hexdigest()}
    instrução_SEQUÊNCIA.append('if(Idioma==0){valorProcessado=InterpretadorComandos.pastaDeExemplos("/lib"); if(valorProcessado<0)return valorProcessado;')
    for caminho in [dadosDeOrigem/'python/Português.py'] + sorted((raiz_caminho/'PYTHON_ponte/biblioteca').glob('*.py')):
        Conteúdo_VALOR=guest_bytes(caminho);meta='/lib/'+caminho.name
        if len(Conteúdo_VALOR)>16384: raise ValueError('Python library exceeds native VFS limit: '+meta)
        instrução_SEQUÊNCIA.append('valorProcessado=InterpretadorComandos.ficheiroDeExemplo(%s,"%s"); if(valorProcessado<0)return valorProcessado;'%(json.dumps(meta,ensure_ascii=True),Conteúdo_VALOR.hex()))
        grupo_manifesto[meta]={'bytes':len(Conteúdo_VALOR),'sha256':hashlib.sha256(Conteúdo_VALOR).hexdigest()}
    instrução_SEQUÊNCIA.append('}')
    for PROC_ÍNDICE,Idioma in enumerate(('java','c','python')):
        lista_de_arquivos=[(dados_cargo.name,dados_cargo) for dados_cargo in sorted((dadosDeOrigem/Idioma).iterdir()) if dados_cargo.is_file()]
        if Idioma=='java':lista_de_arquivos += [(dados_cargo.stem+'.class',aula_caminho/(dados_cargo.stem+'.class')) for dados_cargo in executarJava]
        instrução_SEQUÊNCIA += ['if(Idioma==%d){'%PROC_ÍNDICE,'valorProcessado=InterpretadorComandos.pastaDeExemplos("/example/%s"); if(valorProcessado<0)return valorProcessado;'%Idioma]
        for Nome,caminho in lista_de_arquivos:
            Conteúdo_VALOR=guest_bytes(caminho);meta='/example/'+Idioma+'/'+Nome
            if len(Conteúdo_VALOR)>16384 or len(meta.encode('utf-8'))>63:raise ValueError('example exceeds native VFS limit: '+meta)
            instrução_SEQUÊNCIA.append('valorProcessado=InterpretadorComandos.ficheiroDeExemplo(%s,"%s"); if(valorProcessado<0)return valorProcessado;'%(json.dumps(meta,ensure_ascii=True),Conteúdo_VALOR.hex()))
            grupo_manifesto[meta]={'bytes':len(Conteúdo_VALOR),'sha256':hashlib.sha256(Conteúdo_VALOR).hexdigest()}
        instrução_SEQUÊNCIA += ['return 0;}']
    instrução_SEQUÊNCIA += ['return -22;}}']
    (raiz_caminho/'build/PacoteDeExemplos.java').write_text('\n'.join(instrução_SEQUÊNCIA)+'\n')
    (RC_dados/'manifest.json').write_text(json.dumps(grupo_manifesto,ensure_ascii=False,indent=2)+'\n')
