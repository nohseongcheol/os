#include <파일규약.h>
#include <통신규약.h>
#include <string.h>
#include <stdio.h>

static int 검사항목수;
static void 검사(int Услов, int Ред) {
    검사항목수++;
    if (!Услов) {
        puts("POSIX CHECK FAILED");
        char 숫자[12]; int дужина = 0;
        do { 숫자[дужина++] = '0' + Ред % 10; Ред /= 10; } while (Ред);
        while (дужина) putchar(숫자[--дужина]);
        putchar('\n'); _exit(1);
    }
}
#define 확인(Услов) 검사((Услов), __LINE__)

int main(int 인수개수, char **인수목록) {
    char податак[32]; struct stat 상태;
    확인(인수개수 == 2 && strcmp(인수목록[1], "check") == 0 && 인수목록[2] == 0);
    확인(sizeof(struct stat) == 48 && sizeof(struct sockaddr_in) == 16);
    확인(Отвори_датотеку("absent", 읽기전용) == -1 && 오류번호 == ENOENT);
    int Датотека = Отвори_датотеку("/posix.txt", 읽고쓰기 | 새파일만들기, 0640);
    확인(Датотека == 3);
    확인(파일자료쓰기(Датотека, "abcd", 4) == 4);
    확인(Отвори_датотеку("posix.txt", O_RDWR | O_CREAT | O_EXCL, 0600) == -1 && errno == EEXIST);
    확인(파일상태읽기(Датотека, &상태) == 0 && 상태.st_size == 4 && S_ISREG(상태.st_mode));
    확인((상태.st_mode & 0777) == 0640 && 상태.st_nlink == 1);
    확인(파일위치옮기기(Датотека, 0, 처음기준) == 0);
    int 복제 = 파일서술자복제(Датотека);
    확인(복제 == 4);
    확인(파일자료읽기(복제, податак, 2) == 2 && memcmp(податак, "ab", 2) == 0);
    확인(파일자료읽기(Датотека, податак, 2) == 2 && memcmp(податак, "cd", 2) == 0);
    확인(파일자료읽기(Датотека, податак, 1) == 0);
    확인(fcntl(Датотека, F_SETFD, FD_CLOEXEC) == 0 && fcntl(Датотека, F_GETFD) == 1);
    확인(fcntl(복제, F_GETFD) == 0);
    확인(dup2(Датотека, Датотека) == Датотека && fcntl(Датотека, F_GETFD) == 1);
    확인(dup2(-1, 복제) == -1 && errno == EBADF && fcntl(복제, F_GETFD) == 0);
    확인(fcntl(복제, F_SETFL, O_APPEND) == 0 && (fcntl(Датотека, F_GETFL) & O_APPEND));
    확인(lseek(Датотека, 0, SEEK_SET) == 0 && write(복제, "e", 1) == 1 && lseek(Датотека, 0, SEEK_CUR) == 5);
    확인(fcntl(Датотека, F_SETFL, 0) == 0);
    확인(lseek(Датотека, 8, SEEK_SET) == 8 && write(Датотека, "Z", 1) == 1);
    확인(lseek(복제, 5, SEEK_SET) == 5 && read(Датотека, податак, 4) == 4);
    확인(податак[0] == 0 && податак[1] == 0 && податак[2] == 0 && податак[3] == 'Z');
    확인(ftruncate(Датотека, 2) == 0 && lseek(Датотека, 0, SEEK_CUR) == 9);
    확인(ftruncate(Датотека, 6) == 0 && lseek(Датотека, 2, SEEK_SET) == 2 && read(Датотека, податак, 4) == 4);
    확인(!податак[0] && !податак[1] && !податак[2] && !податак[3]);
    확인(lseek(Датотека, 2147483647, SEEK_SET) == 2147483647);
    확인(lseek(Датотека, 1, SEEK_CUR) == -1 && errno == EOVERFLOW);
    확인(lseek(Датотека, -2147483647 - 1, SEEK_CUR) == -1 && errno == EINVAL);
    확인(write(Датотека, "!", 1) == -1 && errno == EFBIG);
    확인(lseek(Датотека, 0, SEEK_SET) == 0);
    확인(read(Датотека, (void *)0x00100000, 1) == -1 && errno == EFAULT);
    확인(read(Датотека, (void *)0x043fffff, 2) == -1 && errno == EFAULT);
    확인(write(Датотека, (void *)0x00100000, 1) == -1 && errno == EFAULT);
    확인(read(Датотека, податак, (size_t)-1) == -1 && errno == EINVAL);
    확인(open((const char *)0x00100000, O_CREAT, 0600) == -1 && errno == EFAULT);
    확인(fstat(Датотека, (void *)0x00100000) == -1 && errno == EFAULT);
    확인(lseek(Датотека, 0, SEEK_CUR) == 0);
    확인(read(Датотека, NULL, 0) == 0 && write(Датотека, NULL, 0) == 0);
    확인(파일이름지우기("posix.txt") == 0);
    확인(fstat(Датотека, &상태) == 0 && 상태.st_nlink == 0 && 상태.st_size == 6);
    int 새파일 = open("posix.txt", O_RDWR | O_CREAT | O_EXCL, 0600);
    확인(새파일 == 5 && fstat(새파일, &상태) == 0 && 상태.st_size == 0);
    확인(read(Датотека, податак, 2) == 2 && memcmp(податак, "ab", 2) == 0);
    확인(close(Датотека) == 0 && close(복제) == 0 && close(새파일) == 0);
    확인(close(새파일) == -1 && errno == EBADF);
    확인(unlink("posix.txt") == 0);
    Датотека = open("posix.txt", O_WRONLY | O_CREAT | O_CLOEXEC, 0600);
    확인(Датотека == 3 && fcntl(Датотека, F_GETFD) == 1);
    확인(read(Датотека, податак, 1) == -1 && errno == EBADF);
    확인(write(Датотека, "keep", 4) == 4);
    for (int 번호 = 4; 번호 < 32; 번호++) 확인(dup(Датотека) == 번호);
    확인(open("posix.txt", O_WRONLY | O_TRUNC) == -1 && errno == EMFILE);
    확인(open("no-side", O_CREAT | O_RDWR, 0600) == -1 && errno == EMFILE);
    확인(fstat(Датотека, &상태) == 0 && 상태.st_size == 4);
    for (int 번호 = 3; 번호 < 32; 번호++) 확인(close(번호) == 0);
    확인(open("no-side", O_RDONLY) == -1 && errno == ENOENT);
    Датотека = open("posix.txt", O_RDONLY);
    확인(Датотека == 3 && write(Датотека, податак, 1) == -1 && errno == EBADF);
    확인(fcntl(Датотека, F_DUPFD_CLOEXEC, 8) == 8 && fcntl(8, F_GETFD) == 1);
    확인(close(8) == 0 && close(Датотека) == 0 && unlink("posix.txt") == 0);
    확인(lseek(1, 0, SEEK_SET) == -1 && errno == ESPIPE);
    확인(fstat(1, &상태) == 0 && S_ISCHR(상태.st_mode));
    확인(socket(AF_INET, SOCK_STREAM, 0) == -1 && errno == EPROTONOSUPPORT);
    확인(socket(99, SOCK_DGRAM, 0) == -1 && errno == EAFNOSUPPORT);
    struct in_addr Адреса; char 주소글[16];
    확인(inet_pton(AF_INET, "10.0.2.2", &Адреса) == 1 && ntohl(Адреса.s_addr) == 0x0a000202U);
    확인(inet_ntop(AF_INET, &Адреса, 주소글, sizeof 주소글) == 주소글 && strcmp(주소글, "10.0.2.2") == 0);
    확인(inet_pton(AF_INET, "256.0.0.1", &Адреса) == 0 && ntohl(Адреса.s_addr) == 0x0a000202U);
    확인(inet_pton(AF_INET, "01.0.0.1", &Адреса) == 0);
    확인(inet_ntop(AF_INET, &Адреса, 주소글, 3) == NULL && errno == ENOSPC);
    확인(ntohs(htons(12345)) == 12345 && ntohl(htonl(0x89abcdef)) == 0x89abcdef);
    int 보관[8], 개수 = 0; char Назив[] = "slot0";
    for (int 번호 = 0; 번호 < 8; 번호++) {
        Назив[4] = '0' + 번호;
        int 열린파일 = open(Назив, O_RDWR | O_CREAT | O_EXCL, 0600);
        if (열린파일 < 0) { 확인(errno == ENOSPC); break; }
        보관[개수++] = 열린파일;
    }
    확인(개수 > 0 && 개수 < 8);
    확인(unlink("slot0") == 0);
    확인(open("held-slot", O_RDWR | O_CREAT, 0600) == -1 && errno == ENOSPC);
    확인(close(보관[0]) == 0);
    Датотека = open("held-slot", O_RDWR | O_CREAT | O_EXCL, 0600);
    확인(Датотека >= 0 && close(Датотека) == 0 && unlink("held-slot") == 0);
    for (int 번호 = 1; 번호 < 개수; 번호++) {
        Назив[4] = '0' + 번호;
        확인(close(보관[번호]) == 0 && unlink(Назив) == 0);
    }
    확인(fsync(-1) == -1 && errno == EBADF);
    확인(fsync(1) == -1 && errno == EINVAL);
    puts("POSIX FILE CHECK PASS");
    puts("Korean identifiers and C ABI PASS");
    return 0;
}
