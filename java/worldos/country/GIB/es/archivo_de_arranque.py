"""Deterministic newc initramfs writer; no mount, mknod, or root needed."""
import os
from pathlib import Path
import stat

def escribir_archivo_de_arranque(entradas, ruta_de_salida):
    número_de_inodo = 1
    with Path(ruta_de_salida).open('wb') as flujo_de_salida:
        for nombre_de_entrada, modo_del_archivo, bytes_de_contenido, número_mayor, número_menor in list(entradas) + [('TRAILER!!!', 0, b'', 0, 0)]:
            nombre_en_bytes = nombre_de_entrada.encode('utf-8') + b'\0'
            campos_de_cabecera = [número_de_inodo, modo_del_archivo, 0, 0, 1, 0, len(bytes_de_contenido), 0, 0, número_mayor, número_menor, len(nombre_en_bytes), 0]
            flujo_de_salida.write(b'070701' + b''.join(('%08x' % valor_del_campo).encode() for valor_del_campo in campos_de_cabecera))
            flujo_de_salida.write(nombre_en_bytes)
            flujo_de_salida.write(b'\0' * (-(110 + len(nombre_en_bytes)) % 4))
            flujo_de_salida.write(bytes_de_contenido)
            flujo_de_salida.write(b'\0' * (-len(bytes_de_contenido) % 4))
            número_de_inodo += 1

def enumerar_entradas_del_directorio(directorio_raíz):
    directorio_raíz = Path(directorio_raíz)
    for ruta_de_entrada in sorted(directorio_raíz.rglob('*')):
        estado_del_archivo = ruta_de_entrada.lstat()
        modo_del_archivo = estado_del_archivo.st_mode
        if ruta_de_entrada.is_symlink():
            bytes_de_contenido = os.readlink(str(ruta_de_entrada)).encode()
        elif stat.S_ISREG(modo_del_archivo):
            bytes_de_contenido = ruta_de_entrada.read_bytes()
        elif stat.S_ISDIR(modo_del_archivo):
            bytes_de_contenido = b''
        else:
            raise ValueError('Unsupported host filesystem node: ' + str(ruta_de_entrada))
        yield str(ruta_de_entrada.relative_to(directorio_raíz)), modo_del_archivo, bytes_de_contenido, 0, 0
