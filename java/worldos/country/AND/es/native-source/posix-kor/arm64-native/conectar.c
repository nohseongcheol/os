#include "ABIArchivo.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int resultadoInvocación(int valor) {
    if (valor < 0) { númeroError = -valor; return -1; }
    return valor;
}
static int enviarRutaAlNúcleo(const char *ruta) {
    if (!ruta) return resultadoInvocación(-14);
    size_t longitud = 0;
    while (longitud < 64 && ruta[longitud]) longitud++;
    if (resultadoInvocación(jfs_path_start((int32_t)longitud)) < 0) return -1;
    for (size_t valorÍndiceArreglo = 0; valorÍndiceArreglo < longitud; valorÍndiceArreglo++)
        if (resultadoInvocación(jfs_path_byte(valorÍndiceArreglo, (unsigned char)ruta[valorÍndiceArreglo])) < 0) return -1;
    return 0;
}
int abrirArchivo(const char *ruta, int abrirAjustes, ...) {
    // elementoListaActual 파일에는 permisosAcceso 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (enviarRutaAlNúcleo(ruta) < 0) return -1;
    return resultadoInvocación(jfs_open(abrirAjustes));
}
tipoResultadoEntradaSalida leerDatosArchivo(int descriptorArchivo, void *Datos, size_t númeroElementosByte) {
    if (númeroElementosByte > INTPTR_MAX) return resultadoInvocación(-22);
    if (!Datos && númeroElementosByte) return resultadoInvocación(-14);
    if (!númeroElementosByte) return resultadoInvocación(jfs_seek(descriptorArchivo, 0, 1)) < 0 ? -1 : 0;
    unsigned char *posiciónDatos = Datos;
    size_t númeroElementosCompletado = 0;
    while (númeroElementosCompletado < númeroElementosByte) {
        int valor = jfs_read(descriptorArchivo);
        if (valor < 0) return númeroElementosCompletado ? (tipoResultadoEntradaSalida)númeroElementosCompletado : resultadoInvocación(valor);
        if (valor == 256) break;
        posiciónDatos[númeroElementosCompletado++] = valor;
    }
    return númeroElementosCompletado;
}
tipoResultadoEntradaSalida escribirDatosArchivo(int descriptorArchivo, const void *Datos, size_t númeroElementosByte) {
    if (númeroElementosByte > INTPTR_MAX) return resultadoInvocación(-22);
    if (!Datos && númeroElementosByte) return resultadoInvocación(-14);
    if (!númeroElementosByte) return resultadoInvocación(jfs_seek(descriptorArchivo, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *posiciónDatos = Datos;
    size_t númeroElementosCompletado = 0;
    while (númeroElementosCompletado < númeroElementosByte) {
        int valor = jfs_write(descriptorArchivo, posiciónDatos[númeroElementosCompletado]);
        if (valor < 0) return númeroElementosCompletado ? (tipoResultadoEntradaSalida)númeroElementosCompletado : resultadoInvocación(valor);
        númeroElementosCompletado++;
    }
    return númeroElementosCompletado;
}
int cerrarArchivo(int descriptorArchivo) { return resultadoInvocación(jfs_close(descriptorArchivo)); }
tipoDesfaseArchivo posicionarArchivo(int descriptorArchivo, tipoDesfaseArchivo valorDesfase, int posicionarOrigen) {
    if (valorDesfase < -16384 || valorDesfase > 16384) return resultadoInvocación(-22);
    return resultadoInvocación(jfs_seek(descriptorArchivo, (int32_t)valorDesfase, posicionarOrigen));
}
int eliminarNombreEntradaElementoArchivo(const char *ruta) { return enviarRutaAlNúcleo(ruta) < 0 ? -1 : resultadoInvocación(jfs_unlink()); }
int establecerLongitudArchivo(int descriptorArchivo, tipoDesfaseArchivo tamaño) {
    if (tamaño < 0 || tamaño > 16384) return resultadoInvocación(-22);
    return resultadoInvocación(jfs_truncate(descriptorArchivo, (int32_t)tamaño));
}
int almacenamientoArchivoConfirmar(int descriptorArchivo) {
    if (resultadoInvocación(jfs_size(descriptorArchivo)) < 0) return -1;
    return resultadoInvocación(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 valorFalso 응답하지 않는다.
}
int tamañoArchivo(int descriptorArchivo) { return resultadoInvocación(jfs_size(descriptorArchivo)); }

/* Archivo 함수도 독립된 español Función 심볼로 제공한다. */
int pk_open(const char *ruta,int modoMétodo,...) { return abrirArchivo(ruta,modoMétodo); }
tipoResultadoEntradaSalida pk_read(int Archivo,void *Datos,size_t númeroElementosElementoLista) { return leerDatosArchivo(Archivo,Datos,númeroElementosElementoLista); }
tipoResultadoEntradaSalida pk_write(int Archivo,const void *Datos,size_t númeroElementosElementoLista) { return escribirDatosArchivo(Archivo,Datos,númeroElementosElementoLista); }
int pk_close(int Archivo) { return cerrarArchivo(Archivo); }
tipoDesfaseArchivo pk_lseek(int Archivo,tipoDesfaseArchivo valorDistancia,int raízProyecto) { return posicionarArchivo(Archivo,valorDistancia,raízProyecto); }
int pk_unlink(const char *ruta) { return eliminarNombreEntradaElementoArchivo(ruta); }
int pk_ftruncate(int Archivo,tipoDesfaseArchivo tamaño) { return establecerLongitudArchivo(Archivo,tamaño); }
int pk_fsync(int Archivo) { return almacenamientoArchivoConfirmar(Archivo); }
int pk_size(int Archivo) { return tamañoArchivo(Archivo); }
