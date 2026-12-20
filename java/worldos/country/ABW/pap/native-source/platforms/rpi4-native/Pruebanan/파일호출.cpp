#include "../명명/기계연결이름.h"
#include "파일규약.h"
// 표준 C++ 라이브러리 없는 freestanding C++11 프로그램. 커널에 정적 링크한다.
extern "C" uintptr_t 시플플시험(void) {
    const char 내용[] = "C++ → Java 커널 · 한글 😀";
    unsigned char balorLesa[sizeof(내용)] = {};
    int Fail = 파일열기("Pruebanan.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Fail < 0) return 1;
    if (파일자료쓰기(Fail, 내용, sizeof(내용)) != sizeof(내용)) return 2;
    if (파일위치옮기기(Fail, 0, 처음기준) != 0) return 3;
    if (파일자료읽기(Fail, balorLesa, sizeof(balorLesa)) != sizeof(balorLesa)) return 4;
    for (size_t 순번 = 0; 순번 < sizeof(내용); 순번++) if (balorLesa[순번] != (unsigned char)내용[순번]) return 5;
    if (파일자료읽기(Fail, balorLesa, 1) != 0) return 6;
    if (파일저장확정(Fail) != -1 || 오류번호 != 38) return 7;
    if (파일닫기(Fail) || 파일닫기(Fail) != -1 || 오류번호 != 9) return 8;
    Fail = 파일열기("Pruebanan.txt", 읽기전용);
    if (Fail < 0 || 파일자료쓰기(Fail, 내용, 1) != -1 || 오류번호 != 9) return 9;
    if (파일닫기(Fail)) return 10;
    Fail = 파일열기("Pruebanan.txt", 읽고쓰기 | 끝에이어쓰기);
    if (Fail < 0 || 파일위치옮기기(Fail, 0, 처음기준) != 0 || 파일자료쓰기(Fail, "!", 1) != 1 || 파일크기(Fail) != sizeof(내용) + 1) return 11;
    if (파일길이정하기(Fail, 2) || 파일위치옮기기(Fail, 4, 처음기준) != 4) return 12;
    // append는 매 write 때 EOF를 사용한다.
    if (파일자료쓰기(Fail, "x", 1) != 1 || 파일크기(Fail) != 3 || 파일닫기(Fail)) return 13;
    Fail = 파일열기("구멍.bin", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Fail < 0 || 파일위치옮기기(Fail, 3, 처음기준) != 3 || 파일자료쓰기(Fail, "z", 1) != 1) return 14;
    if (파일위치옮기기(Fail, 0, 처음기준) != 0 || 파일자료읽기(Fail, balorLesa, 4) != 4 || balorLesa[0] || balorLesa[1] || balorLesa[2] || balorLesa[3] != 'z') return 15;
    if (파일이름지우기("구멍.bin") || 파일크기(Fail) != 4 || 파일닫기(Fail)) return 16;
    if (파일열기("구멍.bin", 읽기전용) != -1 || 오류번호 != 2) return 17;
    if (파일열기("Pruebanan.txt", 읽고쓰기 | 새파일만들기, 0600) != -1 || 오류번호 != 17) return 18;
    if (파일열기("../금지", 읽기전용) != -1) return 19;
    return 0;
}

extern "C" {
extern __typeof__(시플플시험) cpp_test __attribute__((alias("시플플시험")));
}
