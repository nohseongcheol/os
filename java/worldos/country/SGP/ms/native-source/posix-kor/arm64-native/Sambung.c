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
    if (VALUE < 0) { 오류번호 = -VALUE; return -1; }
    return VALUE;
}
static int hantarLaluanKeKernel(const char *LALUAN) {
    if (!LALUAN) return result(-14);
    size_t kepanjangan_VALUE = 0;
    while (kepanjangan_VALUE < 64 && LALUAN[kepanjangan_VALUE]) kepanjangan_VALUE++;
    if (result(jfs_path_start((int32_t)kepanjangan_VALUE)) < 0) return -1;
    for (size_t subskrip_VALUE = 0; subskrip_VALUE < kepanjangan_VALUE; subskrip_VALUE++)
        if (result(jfs_path_byte(subskrip_VALUE, (unsigned char)LALUAN[subskrip_VALUE])) < 0) return -1;
    return 0;
}
int buka_fail(const char *LALUAN, int buka_Seting, ...) {
    // 현재 파일에는 keizinan 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (hantarLaluanKeKernel(LALUAN) < 0) return -1;
    return result(jfs_open(buka_Seting));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t bait_COUNT) {
    if (bait_COUNT > INTPTR_MAX) return result(-22);
    if (!data && bait_COUNT) return result(-14);
    if (!bait_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_jawatan = data;
    size_t Selesai_COUNT = 0;
    while (Selesai_COUNT < bait_COUNT) {
        int VALUE = jfs_read(fd);
        if (VALUE < 0) return Selesai_COUNT ? (입출력결과형)Selesai_COUNT : result(VALUE);
        if (VALUE == 256) break;
        data_jawatan[Selesai_COUNT++] = VALUE;
    }
    return Selesai_COUNT;
}
입출력결과형 tulis_fail_data(int fd, const void *data, size_t bait_COUNT) {
    if (bait_COUNT > INTPTR_MAX) return result(-22);
    if (!data && bait_COUNT) return result(-14);
    if (!bait_COUNT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_jawatan = data;
    size_t Selesai_COUNT = 0;
    while (Selesai_COUNT < bait_COUNT) {
        int VALUE = jfs_write(fd, data_jawatan[Selesai_COUNT]);
        if (VALUE < 0) return Selesai_COUNT ? (입출력결과형)Selesai_COUNT : result(VALUE);
        Selesai_COUNT++;
    }
    return Selesai_COUNT;
}
int Tutup_fail(int fd) { return result(jfs_close(fd)); }
fail_Ofset_TYPE cari_fail(int fd, fail_Ofset_TYPE Ofset_VALUE, int origin) {
    if (Ofset_VALUE < -16384 || Ofset_VALUE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Ofset_VALUE, origin));
}
int alih_keluar_fail_pemasukan_nama(const char *LALUAN) { return hantarLaluanKeKernel(LALUAN) < 0 ? -1 : result(jfs_unlink()); }
int set_fail_kepanjangan(int fd, fail_Ofset_TYPE Saiz) {
    if (Saiz < 0 || Saiz > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Saiz));
}
int lakukan_storan_fail(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSE_VALUE 응답하지 않는다.
}
int saiz_fail(int fd) { return result(jfs_size(fd)); }

/* Fail 함수도 독립된 Melayu fungsi_VALUE 심볼로 제공한다. */
int pk_open(const char *LALUAN,int kaedah_mod,...) { return buka_fail(LALUAN,kaedah_mod); }
입출력결과형 pk_read(int Fail,void *data,size_t item_COUNT) { return 파일자료읽기(Fail,data,item_COUNT); }
입출력결과형 pk_write(int Fail,const void *data,size_t item_COUNT) { return tulis_fail_data(Fail,data,item_COUNT); }
int pk_close(int Fail) { return Tutup_fail(Fail); }
fail_Ofset_TYPE pk_lseek(int Fail,fail_Ofset_TYPE jarak,int projek_akar) { return cari_fail(Fail,jarak,projek_akar); }
int pk_unlink(const char *LALUAN) { return alih_keluar_fail_pemasukan_nama(LALUAN); }
int pk_ftruncate(int Fail,fail_Ofset_TYPE Saiz) { return set_fail_kepanjangan(Fail,Saiz); }
int pk_fsync(int Fail) { return lakukan_storan_fail(Fail); }
int pk_size(int Fail) { return saiz_fail(Fail); }
