#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int abrirArchivo(const char *nombreEntradaElementoArchivo, int abrirAjustes, ...);
int crearArchivo(const char *nombreEntradaElementoArchivo, mode_t concederPermiso);
ssize_t leerDatosArchivo(int descriptorArchivo, void *Datos, size_t númeroElementosByte);
ssize_t escribirDatosArchivo(int descriptorArchivo, const void *Datos, size_t númeroElementosByte);
int cerrarArchivo(int descriptorArchivo);
off_t posicionarArchivo(int descriptorArchivo, off_t valorDesfase, int raízProyecto);
int descriptorArchivoDuplicado(int descriptorArchivo);
int enPosiciónDescriptorArchivoDuplicado(int descriptorArchivo, int descriptorNuevo);
int eliminarNombreEntradaElementoArchivo(const char *nombreEntradaElementoArchivo);
int establecerLongitudArchivo(int descriptorArchivo, off_t númeroElementosByte);
int almacenamientoArchivoConfirmar(int descriptorArchivo);
int leerEstadoArchivo(int descriptorArchivo, struct stat *valorEstadoValor);
int descriptorArchivoControl(int descriptorArchivo, int comando, ...);
#ifdef __cplusplus
}
#endif
#define leerValorSolamente O_RDONLY
#define escribirValorSolamente O_WRONLY
#define EscribirLeer O_RDWR
#define AusenteSiCrear O_CREAT
#define crearArchivoNuevo (O_CREAT | O_EXCL)
#define ContenidoTruncar O_TRUNC
#define añadirFinalFinEnPosición O_APPEND
#define esperarNoOperadorHacer O_NONBLOCK
#define PrincipioDesde SEEK_SET
#define raízActual SEEK_CUR
#define origenFin SEEK_END
#define estadoArchivo stat
typedef size_t tipoNúmeroElementosByte;
typedef ssize_t tipoResultadoEntradaSalida;
typedef off_t tipoDesfaseArchivo;
#endif
