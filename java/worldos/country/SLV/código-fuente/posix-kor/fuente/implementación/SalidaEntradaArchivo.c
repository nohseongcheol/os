#include <ABIArchivo.h>
#include "FronteraLlamada.h"

int númeroError;
int resultadoInvocación(int resultado) {
    if (resultado < 0) { númeroError = -resultado; return -1; }
    return resultado;
}
int abrirArchivo(const char *nombreEntradaElementoArchivo, int abrirAjustes, ...) {
    mode_t concederPermiso = 0;
    if (abrirAjustes & O_CREAT) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, abrirAjustes);
        concederPermiso = __builtin_va_arg(argumentos, mode_t);
        __builtin_va_end(argumentos);
    }
    return resultadoInvocación(jkoros_syscall(30, (int)nombreEntradaElementoArchivo, abrirAjustes, concederPermiso, 0, 0));
}
int crearArchivo(const char *nombreEntradaElementoArchivo, mode_t concederPermiso) { return abrirArchivo(nombreEntradaElementoArchivo, O_WRONLY | O_CREAT | O_TRUNC, concederPermiso); }
ssize_t leerDatosArchivo(int descriptorArchivo, void *Datos, size_t númeroElementosByte) {
    return resultadoInvocación(jkoros_syscall(31, descriptorArchivo, (int)Datos, númeroElementosByte, 0, 0));
}
ssize_t escribirDatosArchivo(int descriptorArchivo, const void *Datos, size_t númeroElementosByte) {
    return resultadoInvocación(jkoros_syscall(32, descriptorArchivo, (int)Datos, númeroElementosByte, 0, 0));
}
int cerrarArchivo(int descriptorArchivo) { return resultadoInvocación(jkoros_syscall(33, descriptorArchivo, 0, 0, 0, 0)); }
off_t posicionarArchivo(int descriptorArchivo, off_t valorDesfase, int raízProyecto) {
    return resultadoInvocación(jkoros_syscall(34, descriptorArchivo, valorDesfase, raízProyecto, 0, 0));
}
int descriptorArchivoDuplicado(int descriptorArchivo) { return resultadoInvocación(jkoros_syscall(35, descriptorArchivo, 0, 0, 0, 0)); }
int enPosiciónDescriptorArchivoDuplicado(int descriptorArchivo, int descriptorNuevo) { return resultadoInvocación(jkoros_syscall(36, descriptorArchivo, descriptorNuevo, 0, 0, 0)); }
int leerEstadoArchivo(int descriptorArchivo, struct stat *valorEstadoValor) { return resultadoInvocación(jkoros_syscall(37, descriptorArchivo, (int)valorEstadoValor, 0, 0, 0)); }
int eliminarNombreEntradaElementoArchivo(const char *nombreEntradaElementoArchivo) { return resultadoInvocación(jkoros_syscall(38, (int)nombreEntradaElementoArchivo, 0, 0, 0, 0)); }
int establecerLongitudArchivo(int descriptorArchivo, off_t númeroElementosByte) { return resultadoInvocación(jkoros_syscall(39, descriptorArchivo, númeroElementosByte, 0, 0, 0)); }
int almacenamientoArchivoConfirmar(int descriptorArchivo) { return resultadoInvocación(jkoros_syscall(47, descriptorArchivo, 0, 0, 0, 0)); }
int descriptorArchivoControl(int descriptorArchivo, int comando, ...) {
    int valor = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, comando); valor = __builtin_va_arg(argumentos, int); __builtin_va_end(argumentos);
    }
    return resultadoInvocación(jkoros_syscall(40, descriptorArchivo, comando, valor, 0, 0));
}

int open(const char *nombreEntradaElementoArchivo, int abrirAjustes, ...) {
    mode_t concederPermiso = 0;
    if (abrirAjustes & O_CREAT) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, abrirAjustes);
        concederPermiso = __builtin_va_arg(argumentos, mode_t);
        __builtin_va_end(argumentos);
    }
    return abrirArchivo(nombreEntradaElementoArchivo, abrirAjustes, concederPermiso);
}
int creat(const char *nombreEntradaElementoArchivo, mode_t concederPermiso) {
    return crearArchivo(nombreEntradaElementoArchivo, concederPermiso);
}
ssize_t read(int descriptorArchivo, void *Datos, size_t númeroElementosByte) {
    return leerDatosArchivo(descriptorArchivo, Datos, númeroElementosByte);
}
ssize_t write(int descriptorArchivo, const void *Datos, size_t númeroElementosByte) {
    return escribirDatosArchivo(descriptorArchivo, Datos, númeroElementosByte);
}
int close(int descriptorArchivo) {
    return cerrarArchivo(descriptorArchivo);
}
off_t lseek(int descriptorArchivo, off_t valorDesfase, int raízProyecto) {
    return posicionarArchivo(descriptorArchivo, valorDesfase, raízProyecto);
}
int dup(int descriptorArchivo) {
    return descriptorArchivoDuplicado(descriptorArchivo);
}
int dup2(int descriptorArchivo, int descriptorNuevo) {
    return enPosiciónDescriptorArchivoDuplicado(descriptorArchivo, descriptorNuevo);
}
int unlink(const char *nombreEntradaElementoArchivo) {
    return eliminarNombreEntradaElementoArchivo(nombreEntradaElementoArchivo);
}
int ftruncate(int descriptorArchivo, off_t númeroElementosByte) {
    return establecerLongitudArchivo(descriptorArchivo, númeroElementosByte);
}
int fsync(int descriptorArchivo) {
    return almacenamientoArchivoConfirmar(descriptorArchivo);
}
int fstat(int descriptorArchivo, struct stat *valorEstadoValor) {
    return leerEstadoArchivo(descriptorArchivo, valorEstadoValor);
}
int fcntl(int descriptorArchivo, int comando, ...) {
    int valor = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, comando); valor = __builtin_va_arg(argumentos, int); __builtin_va_end(argumentos);
    }
    return descriptorArchivoControl(descriptorArchivo, comando, valor);
}
