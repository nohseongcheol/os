#include <파일규약.h>
#include <통신규약.h>
#include <string.h>
#include <stdio.h>

static int 검사항목수;
static void 검사(int Condision, int 줄) {
    검사항목수++;
    if (!Condision) {
        puts("POSIX CHECK FAILED");
        char 숫자[12]; int longhesa = 0;
        do { 숫자[longhesa++] = '0' + 줄 % 10; 줄 /= 10; } while (줄);
        while (longhesa) putchar(숫자[--longhesa]);
        putchar('\n'); _exit(1);
    }
}
#define 확인(Condision) 검사((Condision), __LINE__)

int main(int 인수개수, char **인수목록) {
    char 자료[32]; struct stat 상태;
    확인(인수개수 == 2 && strcmp(인수목록[1], "check") == 0 && 인수목록[2] == 0);
    확인(sizeof(struct stat) == 48 && sizeof(struct sockaddr_in) == 16);
    확인(Verzi_file("absent", 읽기전용) == -1 && 오류번호 == ENOENT);
    int File = Verzi_file("/posix.txt", 읽고쓰기 | 새파일만들기, 0640);
    확인(File == 3);
    확인(파일자료쓰기(File, "abcd", 4) == 4);
    확인(Verzi_file("posix.txt", O_RDWR | O_CREAT | O_EXCL, 0600) == -1 && errno == EEXIST);
    확인(파일상태읽기(File, &상태) == 0 && 상태.st_size == 4 && S_ISREG(상태.st_mode));
    확인((상태.st_mode & 0777) == 0640 && 상태.st_nlink == 1);
    확인(파일위치옮기기(File, 0, 처음기준) == 0);
    int 복제 = 파일서술자복제(File);
    확인(복제 == 4);
    확인(파일자료읽기(복제, 자료, 2) == 2 && memcmp(자료, "ab", 2) == 0);
    확인(파일자료읽기(File, 자료, 2) == 2 && memcmp(자료, "cd", 2) == 0);
    확인(파일자료읽기(File, 자료, 1) == 0);
    확인(fcntl(File, F_SETFD, FD_CLOEXEC) == 0 && fcntl(File, F_GETFD) == 1);
    확인(fcntl(복제, F_GETFD) == 0);
    확인(dup2(File, File) == File && fcntl(File, F_GETFD) == 1);
    확인(dup2(-1, 복제) == -1 && errno == EBADF && fcntl(복제, F_GETFD) == 0);
    확인(fcntl(복제, F_SETFL, O_APPEND) == 0 && (fcntl(File, F_GETFL) & O_APPEND));
    확인(lseek(File, 0, SEEK_SET) == 0 && write(복제, "e", 1) == 1 && lseek(File, 0, SEEK_CUR) == 5);
    확인(fcntl(File, F_SETFL, 0) == 0);
    확인(lseek(File, 8, SEEK_SET) == 8 && write(File, "Z", 1) == 1);
    확인(lseek(복제, 5, SEEK_SET) == 5 && read(File, 자료, 4) == 4);
    확인(자료[0] == 0 && 자료[1] == 0 && 자료[2] == 0 && 자료[3] == 'Z');
    확인(ftruncate(File, 2) == 0 && lseek(File, 0, SEEK_CUR) == 9);
    확인(ftruncate(File, 6) == 0 && lseek(File, 2, SEEK_SET) == 2 && read(File, 자료, 4) == 4);
    확인(!자료[0] && !자료[1] && !자료[2] && !자료[3]);
    확인(lseek(File, 2147483647, SEEK_SET) == 2147483647);
    확인(lseek(File, 1, SEEK_CUR) == -1 && errno == EOVERFLOW);
    확인(lseek(File, -2147483647 - 1, SEEK_CUR) == -1 && errno == EINVAL);
    확인(write(File, "!", 1) == -1 && errno == EFBIG);
    확인(lseek(File, 0, SEEK_SET) == 0);
    확인(read(File, (void *)0x00100000, 1) == -1 && errno == EFAULT);
    확인(read(File, (void *)0x043fffff, 2) == -1 && errno == EFAULT);
    확인(write(File, (void *)0x00100000, 1) == -1 && errno == EFAULT);
    확인(read(File, 자료, (size_t)-1) == -1 && errno == EINVAL);
    확인(open((const char *)0x00100000, O_CREAT, 0600) == -1 && errno == EFAULT);
    확인(fstat(File, (void *)0x00100000) == -1 && errno == EFAULT);
    확인(lseek(File, 0, SEEK_CUR) == 0);
    확인(read(File, NULL, 0) == 0 && write(File, NULL, 0) == 0);
    확인(파일이름지우기("posix.txt") == 0);
    확인(fstat(File, &상태) == 0 && 상태.st_nlink == 0 && 상태.st_size == 6);
    int 새파일 = open("posix.txt", O_RDWR | O_CREAT | O_EXCL, 0600);
    확인(새파일 == 5 && fstat(새파일, &상태) == 0 && 상태.st_size == 0);
    확인(read(File, 자료, 2) == 2 && memcmp(자료, "ab", 2) == 0);
    확인(close(File) == 0 && close(복제) == 0 && close(새파일) == 0);
    확인(close(새파일) == -1 && errno == EBADF);
    확인(unlink("posix.txt") == 0);
    File = open("posix.txt", O_WRONLY | O_CREAT | O_CLOEXEC, 0600);
    확인(File == 3 && fcntl(File, F_GETFD) == 1);
    확인(read(File, 자료, 1) == -1 && errno == EBADF);
    확인(write(File, "keep", 4) == 4);
    for (int 번호 = 4; 번호 < 32; 번호++) 확인(dup(File) == 번호);
    확인(open("posix.txt", O_WRONLY | O_TRUNC) == -1 && errno == EMFILE);
    확인(open("no-side", O_CREAT | O_RDWR, 0600) == -1 && errno == EMFILE);
    확인(fstat(File, &상태) == 0 && 상태.st_size == 4);
    for (int 번호 = 3; 번호 < 32; 번호++) 확인(close(번호) == 0);
    확인(open("no-side", O_RDONLY) == -1 && errno == ENOENT);
    File = open("posix.txt", O_RDONLY);
    확인(File == 3 && write(File, 자료, 1) == -1 && errno == EBADF);
    확인(fcntl(File, F_DUPFD_CLOEXEC, 8) == 8 && fcntl(8, F_GETFD) == 1);
    확인(close(8) == 0 && close(File) == 0 && unlink("posix.txt") == 0);
    확인(lseek(1, 0, SEEK_SET) == -1 && errno == ESPIPE);
    확인(fstat(1, &상태) == 0 && S_ISCHR(상태.st_mode));
    확인(socket(AF_INET, SOCK_STREAM, 0) == -1 && errno == EPROTONOSUPPORT);
    확인(socket(99, SOCK_DGRAM, 0) == -1 && errno == EAFNOSUPPORT);
    struct in_addr Indariso; char 주소글[16];
    확인(inet_pton(AF_INET, "10.0.2.2", &Indariso) == 1 && ntohl(Indariso.s_addr) == 0x0a000202U);
    확인(inet_ntop(AF_INET, &Indariso, 주소글, sizeof 주소글) == 주소글 && strcmp(주소글, "10.0.2.2") == 0);
    확인(inet_pton(AF_INET, "256.0.0.1", &Indariso) == 0 && ntohl(Indariso.s_addr) == 0x0a000202U);
    확인(inet_pton(AF_INET, "01.0.0.1", &Indariso) == 0);
    확인(inet_ntop(AF_INET, &Indariso, 주소글, 3) == NULL && errno == ENOSPC);
    확인(ntohs(htons(12345)) == 12345 && ntohl(htonl(0x89abcdef)) == 0x89abcdef);
    int 보관[8], 개수 = 0; char nome[] = "slot0";
    for (int 번호 = 0; 번호 < 8; 번호++) {
        nome[4] = '0' + 번호;
        int 열린파일 = open(nome, O_RDWR | O_CREAT | O_EXCL, 0600);
        if (열린파일 < 0) { 확인(errno == ENOSPC); break; }
        보관[개수++] = 열린파일;
    }
    확인(개수 > 0 && 개수 < 8);
    확인(unlink("slot0") == 0);
    확인(open("held-slot", O_RDWR | O_CREAT, 0600) == -1 && errno == ENOSPC);
    확인(close(보관[0]) == 0);
    File = open("held-slot", O_RDWR | O_CREAT | O_EXCL, 0600);
    확인(File >= 0 && close(File) == 0 && unlink("held-slot") == 0);
    for (int 번호 = 1; 번호 < 개수; 번호++) {
        nome[4] = '0' + 번호;
        확인(close(보관[번호]) == 0 && unlink(nome) == 0);
    }
    확인(fsync(-1) == -1 && errno == EBADF);
    확인(fsync(1) == -1 && errno == EINVAL);
    puts("POSIX FILE CHECK PASS");
    puts("Korean identifiers and C ABI PASS");
    return 0;
}
