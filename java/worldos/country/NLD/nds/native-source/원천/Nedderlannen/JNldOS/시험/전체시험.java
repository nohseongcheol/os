// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nedderlannen.JNldOS.시험;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import Nedderlannen.JNldOS.기억공간.기억공간관리자;
import Nedderlannen.JNldOS.기억공간.쪽관리자;
import Nedderlannen.JNldOS.입력.입력사건;
import Nedderlannen.JNldOS.작업.과정;
import Nedderlannen.JNldOS.체계호출.체계호출;
import Nedderlannen.JNldOS.Dateisystem.실행파일적재기;
import Nedderlannen.JNldOS.핵심.핵심;
import Nedderlannen.JNldOS.호스트.호스트하드웨어;
import Nedderlannen.JNldOS.개입중단.개입중단관리자;
import Nedderlannen.JNldOS.서술자.전역서술자표;
import Nedderlannen.JNldOS.저장장치.고급기술결합장치;
import Nedderlannen.JNldOS.장치.주변장치연결관리자;
import Nedderlannen.JNldOS.통신망.통신망도구;
import Nedderlannen.JNldOS.통신망.통신망계층;
import Nedderlannen.JNldOS.장치.시계;
import Nedderlannen.JNldOS.서술자.작업상태구역;
import Nedderlannen.JNldOS.Billschirm.문자화면;
import Nedderlannen.JNldOS.Dateisystem.기본분할영역표;

public final class 전체시험 {
    private static int 통과수;

    private 전체시험() {
    }

    public static void main(String[] 인자) {
        호스트하드웨어 장치 = new 호스트하드웨어();
        핵심 커널 = new 핵심(장치);
        커널.Starte();

        기억공간시험(커널);
        쪽관리시험(커널);
        파일과과정시험(커널);
        실행파일시험(커널);
        입력시험(커널);
        하드웨어시험(장치);
        개입중단과서술자시험();
        저장장치와통신망시험();
        화면과시계시험();

        System.out.println("JNldOS 시험 통과: " + 통과수);
    }

    private static void 기억공간시험(핵심 커널) {
        기억공간관리자 관리자 = 커널.기억공간();
        int 첫주소 = 관리자.정렬할당(100, 64);
        확인((첫주소 & 63) == 0, "정렬 할당");
        관리자.바이트쓰기(첫주소, (byte) 0x5a);
        확인(관리자.바이트읽기(첫주소) == (byte) 0x5a, "물리 기억공간 읽고 Schrieven");
        int 사용전 = 관리자.사용크기();
        관리자.해제(첫주소);
        확인(관리자.사용크기() < 사용전, "기억공간 해제");
    }

    private static void 쪽관리시험(핵심 커널) {
        쪽관리자 관리자 = 커널.쪽관리();
        쪽관리자.주소공간 부모공간 = 관리자.새주소공간();
        관리자.쪽연결(부모공간, 0x1000, true);
        관리자.바이트쓰기(부모공간, 0x1010, (byte) 7);
        쪽관리자.주소공간 자식공간 = 관리자.쓰기시복사복제(부모공간);
        관리자.바이트쓰기(자식공간, 0x1010, (byte) 9);
        확인(관리자.바이트읽기(부모공간, 0x1010) == 7, "Schrieven 시 Koperen 부모 격리");
        확인(관리자.바이트읽기(자식공간, 0x1010) == 9, "Schrieven 시 Koperen 자식 Schrieven");
    }

    private static void 파일과과정시험(핵심 커널) {
        byte[] 내용 = "안녕하세요".getBytes(StandardCharsets.UTF_8);
        커널.Dateisystem().파일추가("시험", 내용);
        과정 부모 = 커널.첫과정();
        체계호출 호출 = 커널.체계호출();
        int 서술자 = 호출.Opmaken(부모, "/시험", 체계호출.읽기만);
        확인(서술자 >= 3, "Datei Opmaken");

        byte[] 받을곳 = new byte[내용.length];
        확인(호출.Lesen(부모, 서술자, 받을곳, 받을곳.length) == 내용.length, "Datei Lesen");
        확인(Arrays.equals(내용, 받을곳), "Datei 내용");
        확인(호출.위치옮기기(부모, 서술자, 0, 체계호출.찾기시작) == 0, "Datei Positschoon 이동");

        int 복제서술자 = 호출.서술자복제(부모, 서술자);
        확인(복제서술자 >= 0, "서술자 복제");
        과정 자식 = 호출.과정복제(부모);
        확인(자식.식별자() != 부모.식별자(), "과정 식별자 분리");
        확인(자식.부모식별자() == 부모.식별자(), "부모 과정 식별자");
        확인(호출.Sluten(자식, 서술자) == 0 && 부모.파일서술자().열려있음(서술자), "자식 Sluten 격리");

        int 이전끝 = 호출.프로그램끝늘리기(부모, 8192);
        확인(이전끝 == 0x06000000, "프로그램 끝 늘리기");
        확인(부모.프로그램끝() == 0x06002000, "프로그램 끝 반영");
        확인(자식.프로그램끝() == 0x06000000, "과정별 프로그램 끝 격리");

        자식.종료(7);
        확인(호출.자식기다리기(부모, 자식.식별자(), false) == (7 << 8), "자식 종료 기다리기");
        확인(호출.접근가능("시험", 1) == -13, "실행 권한 거부");
        확인(호출.사용자식별자() == 0 && 호출.무리식별자() == 0, "사용자와 무리 식별자");
        확인("/".equals(호출.현재작업목록(2)) && 호출.작업목록바꾸기("/") == 0, "현재 작업 목록");
        확인(호출.단말인가(부모, 1), "표준 Utgaav 단말");
        확인("JNldOS".equals(호출.체계정보().체계이름()), "Bedriefsysteem 정보");
    }

    private static void 실행파일시험(핵심 커널) {
        byte[] 자료 = new byte[92];
        자료[0] = 0x7f;
        자료[1] = 'E';
        자료[2] = 'L';
        자료[3] = 'F';
        자료[4] = 1;
        자료[5] = 1;
        정수쓰기(자료, 24, 0x04001000);
        정수쓰기(자료, 32, 52);
        짧은정수쓰기(자료, 46, 40);
        짧은정수쓰기(자료, 48, 1);
        정수쓰기(자료, 56, 8);
        정수쓰기(자료, 60, 2);
        정수쓰기(자료, 64, 0x04002000);
        정수쓰기(자료, 72, 64);

        실행파일적재기.실행영상 영상 = new 실행파일적재기().검사(자료);
        확인(영상.시작주소() == 0x04001000, "ELF Starte 주소");
        확인(영상.구역들().size() == 1 && 영상.구역들().get(0).종류() == 8, "ELF 빈 자료 구역");
        int 서술자 = 커널.체계호출().Opmaken(커널.첫과정(), "시험", 체계호출.읽기만);
        확인(커널.체계호출().파일제어(커널.첫과정(), 서술자, 2, 1) == 0, "실행 시 Sluten Instellens");
        확인(커널.체계호출().실행(커널.첫과정(), 자료, new String[] {"시험", "값"}, new String[] {"Spraak=한국어"}) == 0, "ELF 실행 영상 적재");
        확인(커널.첫과정().실행시작주소() == 0x04001000, "실행 Starte 주소 반영");
        확인(커널.첫과정().실행인자().length == 2 && 커널.첫과정().환경값().length == 1, "실행 인자와 환경");
        확인(!커널.첫과정().파일서술자().열려있음(서술자), "실행 시 서술자 Sluten");
        확인(커널.쪽관리().바이트읽기(커널.첫과정().주소공간(), 0x04002000) == 0, "빈 자료 구역 영 초기화");
    }

    private static void 입력시험(핵심 커널) {
        커널.입력관리().키누름('가');
        커널.입력관리().쥐이동(3, -2);
        입력사건 첫사건 = 커널.입력관리().다음사건();
        입력사건 둘째사건 = 커널.입력관리().다음사건();
        확인(첫사건.사건종류() == 입력사건.종류.키누름, "자판 사건");
        확인(둘째사건.첫째값() == 3 && 둘째사건.둘째값() == -2, "쥐 이동 사건");
    }

    private static void 하드웨어시험(호스트하드웨어 장치) {
        장치.포트바이트쓰기(0x3f8, 0xab);
        확인(장치.포트바이트읽기(0x3f8) == 0xab, "포트 입출력 경계");
        확인(장치.직렬기록().contains("JNldOS"), "직렬 기록");
    }

    private static void 개입중단과서술자시험() {
        개입중단관리자 관리자 = new 개입중단관리자();
        관리자.등록(0x21, 저장주소 -> 저장주소 + 4);
        관리자.활성화();
        확인(관리자.분배(0x21, 100) == 104, "개입중단 분배");
        관리자.비활성화();
        확인(관리자.분배(0x21, 100) == 100, "개입중단 비활성화");

        전역서술자표 서술자표 = new 전역서술자표();
        서술자표.기본값설정();
        확인(서술자표.조각들().size() == 5, "전역 서술자표");
        작업상태구역 작업상태 = new 작업상태구역();
        작업상태.특권쌓임공간설정(0x10, 0x800000);
        확인(작업상태.영번쌓임조각() == 0x10 && 작업상태.영번쌓임주소() == 0x800000, "작업 상태 구역");
    }

    private static void 저장장치와통신망시험() {
        고급기술결합장치 저장장치 = new 고급기술결합장치(4, false);
        byte[] 쓸자료 = new byte[고급기술결합장치.구역크기];
        byte[] 읽은자료 = new byte[고급기술결합장치.구역크기];
        쓸자료[17] = 42;
        저장장치.Schrieven(2, 쓸자료);
        저장장치.Lesen(2, 읽은자료);
        확인(읽은자료[17] == 42, "ATA 구역 읽고 Schrieven");

        주변장치연결관리자 주변장치 = new 주변장치연결관리자();
        주변장치.발견(new 주변장치연결관리자.장치(0x1022, 0x2000, 0xc000, 11));
        확인(주변장치.찾기(0x1022, 0x2000) != null, "주변 장치 찾기");

        byte[] 이더넷틀 = new byte[34];
        이더넷틀[12] = 0x08;
        이더넷틀[13] = 0x00;
        이더넷틀[14] = 0x45;
        확인(통신망도구.이더넷상위규약(이더넷틀) == 0x0800, "이더넷 상위 규약");
        확인(통신망도구.상호통신망규약사판인가(이더넷틀, 14), "상호통신망규약 4판");
        확인(통신망도구.인터넷검사합(new byte[] {0, 0}, 0, 2) == 0xffff, "인터넷 검사합");

        byte[] 첫구역 = new byte[512];
        첫구역[510] = 0x55;
        첫구역[511] = (byte) 0xaa;
        첫구역[450] = 0x0b;
        정수쓰기(첫구역, 454, 63);
        정수쓰기(첫구역, 458, 1024);
        확인(new 기본분할영역표().Lesen(첫구역).size() == 1, "기본 분할 영역표");

        통신망계층 계층 = new 통신망계층();
        int[] 받은수 = new int[1];
        계층.사용자자료단위등록(7, (자료, Starte, Längd) -> 받은수[0]++);
        byte[] 틀 = new byte[14 + 20 + 8];
        틀[12] = 0x08;
        틀[13] = 0x00;
        틀[14] = 0x45;
        틀[16] = 0;
        틀[17] = 28;
        틀[23] = 17;
        틀[36] = 0;
        틀[37] = 7;
        확인(계층.이더넷받기(틀) && 받은수[0] == 1, "사용자 자료 Eenheit 분배");
    }

    private static void 화면과시계시험() {
        문자화면 Billschirm = new 문자화면();
        Billschirm.Utgaav("가나\n다");
        확인(Billschirm.문자(0, 0) == '가' && Billschirm.문자(0, 1) == '다', "문자 Billschirm Utgaav");
        시계 시계 = new 시계(100);
        for (int 번호 = 0; 번호 < 10; 번호++) {
            시계.틱();
        }
        확인(시계.지난밀리초() == 100, "시계 틱 Konverteren");
    }

    private static void 정수쓰기(byte[] 자료, int Positschoon, int Wert) {
        자료[Positschoon] = (byte) Wert;
        자료[Positschoon + 1] = (byte) (Wert >>> 8);
        자료[Positschoon + 2] = (byte) (Wert >>> 16);
        자료[Positschoon + 3] = (byte) (Wert >>> 24);
    }

    private static void 짧은정수쓰기(byte[] 자료, int Positschoon, int Wert) {
        자료[Positschoon] = (byte) Wert;
        자료[Positschoon + 1] = (byte) (Wert >>> 8);
    }

    private static void 확인(boolean 조건, String Naam) {
        if (!조건) {
            throw new AssertionError("실패: " + Naam);
        }
        통과수++;
        System.out.println("통과: " + Naam);
    }
}
