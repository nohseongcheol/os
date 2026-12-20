#include "파일규약.h"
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

static int result(int VALUE) {
    if (VALUE < 0) { nomor_kesalahan = -VALUE; return -1; }
    return VALUE;
}
static int kirimJalurKeKernel(const char *jalur) {
    if (!jalur) return result(-14);
    size_t panjang_VALUE = 0;
    while (panjang_VALUE < 64 && jalur[panjang_VALUE]) panjang_VALUE++;
    if (result(jfs_path_start((int32_t)panjang_VALUE)) < 0) return -1;
    for (size_t subskrip_VALUE = 0; subskrip_VALUE < panjang_VALUE; subskrip_VALUE++)
        if (result(jfs_path_byte(subskrip_VALUE, (unsigned char)jalur[subskrip_VALUE])) < 0) return -1;
    return 0;
}
int buat_file(const char *jalur, int buat_Pengaturan, ...) {
    // saat_ini_item 파일에는 izin 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (kirimJalurKeKernel(jalur) < 0) return -1;
    return result(jfs_open(buat_Pengaturan));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_posisi = data;
    size_t Selesai_COUNT = 0;
    while (Selesai_COUNT < byte_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Selesai_COUNT ? (입출력결과형)Selesai_COUNT : result(VALUE);
        if (VALUE == 256) break;
        data_posisi[Selesai_COUNT++] = VALUE;
    }
    return Selesai_COUNT;
}
입출력결과형 tulis_file_data(int fd, const void *data, size_t byte_COUNT) {
    if (byte_COUNT > INTPTR_MAX) return result(-22);
    if (!data && byte_COUNT) return result(-14);
    if (!byte_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_posisi = data;
    size_t Selesai_COUNT = 0;
    while (Selesai_COUNT < byte_COUNT) {
        int VALUE = jfs_write(fd, data_posisi[Selesai_COUNT]);
        if (VALUE < 0) return Selesai_COUNT ? (입출력결과형)Selesai_COUNT : result(VALUE);
        Selesai_COUNT++;
    }
    return Selesai_COUNT;
}
int Tutup_file(int fd) { return result(jfs_close(fd)); }
file_OFFSET_TYPE cari_file(int fd, file_OFFSET_TYPE OFFSET_VALUE, int origin) {
    if (OFFSET_VALUE < -16384 || OFFSET_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)OFFSET_VALUE, origin));
}
int hapus_file_entri_nama(const char *jalur) { return kirimJalurKeKernel(jalur) < 0 ? -1 : result(jfs_unlink()); }
int set_file_panjang(int fd, file_OFFSET_TYPE Ukuran) {
    if (Ukuran < 0 || Ukuran > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Ukuran));
}
int penerapan_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int ukuran_file(int fd) { return result(jfs_size(fd)); }

/* berkas 함수도 독립된 Indonesia fungsi_VALUE 심볼로 제공한다. */
int pk_open(const char *jalur,int metode_MODE,...) { return buat_file(jalur,metode_MODE); }
입출력결과형 pk_read(int berkas,void *data,size_t item_COUNT) { return 파일자료읽기(berkas,data,item_COUNT); }
입출력결과형 pk_write(int berkas,const void *data,size_t item_COUNT) { return tulis_file_data(berkas,data,item_COUNT); }
int pk_close(int berkas) { return Tutup_file(berkas); }
file_OFFSET_TYPE pk_lseek(int berkas,file_OFFSET_TYPE jarak,int Tugas_akar) { return cari_file(berkas,jarak,Tugas_akar); }
int pk_unlink(const char *jalur) { return hapus_file_entri_nama(jalur); }
int pk_ftruncate(int berkas,file_OFFSET_TYPE Ukuran) { return set_file_panjang(berkas,Ukuran); }
int pk_fsync(int berkas) { return penerapan_Files(berkas); }
int pk_size(int berkas) { return ukuran_file(berkas); }
