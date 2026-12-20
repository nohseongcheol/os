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

static int result(int តំលៃ) {
    if (តំលៃ < 0) { 오류번호 = -តំលៃ; return -1; }
    return តំលៃ;
}
static int path_set(const char *ផ្លូវ) {
    if (!ផ្លូវ) return result(-14);
    size_t ប្រវែង_តំលៃ = 0;
    while (ប្រវែង_តំលៃ < 64 && ផ្លូវ[ប្រវែង_តំលៃ]) ប្រវែង_តំលៃ++;
    if (result(jfs_path_start((int32_t)ប្រវែង_តំលៃ)) < 0) return -1;
    for (size_t អក្សរតូចក្រោម_តំលៃ = 0; អក្សរតូចក្រោម_តំលៃ < ប្រវែង_តំលៃ; អក្សរតូចក្រោម_តំលៃ++)
        if (result(jfs_path_byte(អក្សរតូចក្រោម_តំលៃ, (unsigned char)ផ្លូវ[អក្សរតូចក្រោម_តំលៃ])) < 0) return -1;
    return 0;
}
int បើក_ឯកសារ(const char *ផ្លូវ, int បើក_ការកំណត់, ...) {
    // 현재 파일에는 ការអនុញ្ញាត 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(ផ្លូវ) < 0) return -1;
    return result(jfs_open(បើក_ការកំណត់));
}
입출력결과형 파일자료읽기(int fd, void *ទិន្នន័យ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ទិន្នន័យ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ទិន្នន័យ_កំណត់ទីតាំង = ទិន្នន័យ;
    size_t done = 0;
    while (done < count) {
        int តំលៃ = jfs_read(fd);
        if (តំលៃ < 0) return done ? (입출력결과형)done : result(តំលៃ);
        if (តំលៃ == 256) break;
        ទិន្នន័យ_កំណត់ទីតាំង[done++] = តំលៃ;
    }
    return done;
}
입출력결과형 សរសេរ_ឯកសារ_ទិន្នន័យ(int fd, const void *ទិន្នន័យ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ទិន្នន័យ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ទិន្នន័យ_កំណត់ទីតាំង = ទិន្នន័យ;
    size_t done = 0;
    while (done < count) {
        int តំលៃ = jfs_write(fd, ទិន្នន័យ_កំណត់ទីតាំង[done]);
        if (តំលៃ < 0) return done ? (입출력결과형)done : result(តំលៃ);
        done++;
    }
    return done;
}
int បិទ_ឯកសារ(int fd) { return result(jfs_close(fd)); }
ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល ស្វែងរក_ឯកសារ(int fd, ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល ការបែង_ភាគ_តំលៃ, int origin) {
    if (ការបែង_ភាគ_តំលៃ < -16384 || ការបែង_ភាគ_តំលៃ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ការបែង_ភាគ_តំលៃ, origin));
}
int យកចេញ_ឯកសារ_ការបញ្ចូល_ឈ្មោះ(const char *ផ្លូវ) { return path_set(ផ្លូវ) < 0 ? -1 : result(jfs_unlink()); }
int កំណត់_ឯកសារ_ប្រវែង(int fd, ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល ដាក់ទំហំ) {
    if (ដាក់ទំហំ < 0 || ដាក់ទំហំ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ដាក់ទំហំ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ឯកសារ_ដាក់ទំហំ(int fd) { return result(jfs_size(fd)); }

/* ឯកសារ 함수도 독립된 한국어 អនុគមន៍_តំលៃ 심볼로 제공한다. */
int pk_open(const char *ផ្លូវ,int វិធីសាស្រ្ត_ម៉ូដ,...) { return បើក_ឯកសារ(ផ្លូវ,វិធីសាស្រ្ត_ម៉ូដ); }
입출력결과형 pk_read(int ឯកសារ,void *ទិន្នន័យ,size_t 개수) { return 파일자료읽기(ឯកសារ,ទិន្នន័យ,개수); }
입출력결과형 pk_write(int ឯកសារ,const void *ទិន្នន័យ,size_t 개수) { return សរសេរ_ឯកសារ_ទិន្នន័យ(ឯកសារ,ទិន្នន័យ,개수); }
int pk_close(int ឯកសារ) { return បិទ_ឯកសារ(ឯកសារ); }
ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល pk_lseek(int ឯកសារ,ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល ចម្ងាយ,int បញ្ចាំង_ឬស) { return ស្វែងរក_ឯកសារ(ឯកសារ,ចម្ងាយ,បញ្ចាំង_ឬស); }
int pk_unlink(const char *ផ្លូវ) { return យកចេញ_ឯកសារ_ការបញ្ចូល_ឈ្មោះ(ផ្លូវ); }
int pk_ftruncate(int ឯកសារ,ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល ដាក់ទំហំ) { return កំណត់_ឯកសារ_ប្រវែង(ឯកសារ,ដាក់ទំហំ); }
int pk_fsync(int ឯកសារ) { return 파일저장확정(ឯកសារ); }
int pk_size(int ឯកសារ) { return ឯកសារ_ដាក់ទំហំ(ឯកសារ); }
