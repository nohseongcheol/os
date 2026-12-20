#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int បើក_ឯកសារ(const char *ឯកសារ_ការបញ្ចូល_ឈ្មោះ, int បើក_ការកំណត់, ...);
int បង្កើត_ឯកសារ(const char *ឯកសារ_ការបញ្ចូល_ឈ្មោះ, mode_t 허가);
ssize_t 파일자료읽기(int 파일서술자, void *ទិន្នន័យ, size_t 바이트수);
ssize_t សរសេរ_ឯកសារ_ទិន្នន័យ(int 파일서술자, const void *ទិន្នន័យ, size_t 바이트수);
int បិទ_ឯកសារ(int 파일서술자);
off_t ស្វែងរក_ឯកសារ(int 파일서술자, off_t ការបែង_ភាគ_តំលៃ, int បញ្ចាំង_ឬស);
int 파일서술자복제(int 파일서술자);
int 파일서술자지정복제(int 파일서술자, int 새서술자);
int យកចេញ_ឯកសារ_ការបញ្ចូល_ឈ្មោះ(const char *ឯកសារ_ការបញ្ចូល_ឈ្មោះ);
int កំណត់_ឯកសារ_ប្រវែង(int 파일서술자, off_t 바이트수);
int 파일저장확정(int 파일서술자);
int 파일상태읽기(int 파일서술자, struct stat *ភាព_តំលៃ);
int 파일서술자제어(int 파일서술자, int ពាក្យ_បញ្ជា, ...);
#ifdef __cplusplus
}
#endif
#define ដែលបានត្រឹមតែអាន_តំលៃ O_RDONLY
#define 쓰기전용 O_WRONLY
#define អាន_សរសេរ O_RDWR
#define 없으면만들기 O_CREAT
#define 새파일만들기 (O_CREAT | O_EXCL)
#define 내용비우기 O_TRUNC
#define 끝에이어쓰기 O_APPEND
#define 기다리지않기 O_NONBLOCK
#define 처음기준 SEEK_SET
#define 현재기준 SEEK_CUR
#define 끝기준 SEEK_END
#define ឯកសារ_ភាព stat
typedef size_t 바이트수형;
typedef ssize_t 입출력결과형;
typedef off_t ឯកសារ_ការបែង_ភាគ_វាយបញ្ចូល;
#endif
