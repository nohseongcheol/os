// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Suopma.JFinOS.체계호출;

import Suopma.JFinOS.기억공간.쪽관리자;
import Suopma.JFinOS.작업.과정;
import Suopma.JFinOS.작업.배정기;
import Suopma.JFinOS.파일체계.실행파일적재기;
import Suopma.JFinOS.파일체계.파일체계;
import Suopma.JFinOS.파일체계.파일정보;
import Suopma.JFinOS.핵심.하드웨어;
import Suopma.JFinOS.biebman.입력관리자;
import Suopma.JFinOS.biebman.입력사건;

/** engos POSIX 1단계 호출의 Java 관리 계층이다. */
public final class 체계호출 {
    public static final int 읽기만 = 0;
    public static final int 찾기시작 = 0;
    public static final int 찾기현재 = 1;
    public static final int 찾기끝 = 2;

    private final 파일체계 파일체계;
    private final 쪽관리자 쪽관리;
    private final 배정기 배정기;
    private final 실행파일적재기 적재기 = new 실행파일적재기();
    private final 하드웨어 장치;
    private final 입력관리자 입력관리;

    public 체계호출(파일체계 파일체계, 쪽관리자 쪽관리, 배정기 배정기, 하드웨어 장치, 입력관리자 입력관리) {
        this.파일체계 = 파일체계;
        this.쪽관리 = 쪽관리;
        this.배정기 = 배정기;
        this.장치 = 장치;
        this.입력관리 = 입력관리;
    }

    public int 과정식별자(과정 현재과정) {
        return 현재과정.식별자();
    }

    public int 부모과정식별자(과정 현재과정) {
        return 현재과정.부모식별자();
    }

    public int Raba(과정 현재과정, String Namma, int 깃발) {
        if (깃발 != 읽기만) {
            return -30;
        }
        return 현재과정.파일서술자().Raba(Namma);
    }

    public int Loga(과정 현재과정, int 서술자, byte[] 받을곳, int Sturrodat) {
        if (서술자 == 0) {
            if (Sturrodat <= 0 || 받을곳.length == 0) {
                return 0;
            }
            입력사건 사건 = 입력관리.다음사건();
            if (사건 == null || 사건.사건종류() != 입력사건.종류.키누름) {
                return -11;
            }
            받을곳[0] = (byte) 사건.첫째값();
            return 1;
        }
        return 현재과정.파일서술자().Loga(서술자, 받을곳, Sturrodat);
    }

    public int Čále(과정 현재과정, int 서술자, byte[] 자료, int Sturrodat) {
        if (서술자 != 1 && 서술자 != 2) {
            return 현재과정.파일서술자().열려있음(서술자) ? -30 : -9;
        }
        if (Sturrodat < 0 || Sturrodat > 자료.length) {
            return -22;
        }
        장치.직렬출력(new String(자료, 0, Sturrodat, java.nio.charset.StandardCharsets.UTF_8));
        return Sturrodat;
    }

    public int Gidde(과정 현재과정, int 서술자) {
        return 현재과정.파일서술자().Gidde(서술자);
    }

    public int 위치옮기기(과정 현재과정, int 서술자, int gaska, int 기준) {
        return 현재과정.파일서술자().위치옮기기(서술자, gaska, 기준);
    }

    public int 서술자복제(과정 현재과정, int 서술자) {
        return 현재과정.파일서술자().복제서술자(서술자, 0);
    }

    public int 지정서술자복제(과정 현재과정, int 서술자, int 새서술자) {
        return 현재과정.파일서술자().지정복제(서술자, 새서술자);
    }

    public int 접근가능(String Namma, int 방식) {
        파일정보 informašuvdna = 파일체계.informašuvdna(Namma);
        if (informašuvdna == null) {
            return -2;
        }
        if ((방식 & 1) != 0 && (informašuvdna.형태() & 0111) == 0) {
            return -13;
        }
        if ((방식 & 2) != 0) {
            return -30;
        }
        return 0;
    }

    public int 작업목록바꾸기(String Namma) {
        return "/".equals(Namma) ? 0 : -20;
    }

    public String 현재작업목록(int 받을크기) {
        return 받을크기 >= 2 ? "/" : null;
    }

    public int 사용자식별자() { return 0; }
    public int 유효사용자식별자() { return 0; }
    public int 무리식별자() { return 0; }
    public int 유효무리식별자() { return 0; }

    public int 파일동기화(과정 현재과정, int 서술자) {
        return 현재과정.파일서술자().informašuvdna(서술자) == null ? -9 : 0;
    }

    public void 모두동기화() {
        // 현재 파일체계는 Loga 전용이어서 밀어낼 자료가 없다.
    }

    public boolean 단말인가(과정 현재과정, int 서술자) {
        파일정보 informašuvdna = 현재과정.파일서술자().informašuvdna(서술자);
        return informašuvdna != null && (informašuvdna.형태() & 0170000) == 0020000;
    }

    public int 파일제어(과정 현재과정, int 서술자, int Gohččun, int 인자) {
        if (Gohččun == 0) {
            return 현재과정.파일서술자().복제서술자(서술자, 인자);
        }
        if (Gohččun == 1) {
            return 현재과정.파일서술자().실행시닫기값(서술자);
        }
        if (Gohččun == 2) {
            return 현재과정.파일서술자().실행시닫기설정(서술자, (인자 & 1) != 0);
        }
        if (Gohččun == 3) {
            return 현재과정.파일서술자().informašuvdna(서술자) == null ? -9 : 읽기만;
        }
        if (Gohččun == 4) {
            return 인자 == 읽기만 ? 0 : -30;
        }
        return -22;
    }

    public int 만들기(String Namma, int 권한) {
        return -30;
    }

    public 파일정보 서술자정보(과정 현재과정, int 서술자) {
        return 현재과정.파일서술자().informašuvdna(서술자);
    }

    public 체계정보 체계정보() {
        return new 체계정보("JFinOS", "JFinOS", "0.1", "Java managed kernel", "i386");
    }

    public 파일정보 파일정보(String Namma) {
        return 파일체계.informašuvdna(Namma);
    }

    public 과정 과정복제(과정 부모) {
        return 배정기.복제(부모);
    }

    public int 자식기다리기(과정 부모, int 자식식별자, boolean 기다리지않음) {
        return 배정기.자식기다리기(부모, 자식식별자, 기다리지않음);
    }

    public int 프로그램끝(과정 현재과정, int 새끝) {
        int 이전끝 = 현재과정.프로그램끝();
        if (새끝 == 0) {
            return 이전끝;
        }
        if (새끝 < 0x06000000 || 새끝 > 0x07000000) {
            return -12;
        }
        int 첫쪽 = 이전끝 / 쪽관리자.쪽크기;
        int 끝쪽 = (새끝 + 쪽관리자.쪽크기 - 1) / 쪽관리자.쪽크기;
        if (새끝 > 이전끝) {
            for (int 번호 = 첫쪽; 번호 < 끝쪽; 번호++) {
                int 주소 = 번호 * 쪽관리자.쪽크기;
                try {
                    쪽관리.바이트읽기(현재과정.주소공간(), 주소);
                } catch (IllegalStateException Meattáhus) {
                    쪽관리.쪽연결(현재과정.주소공간(), 주소, true);
                }
            }
        }
        현재과정.프로그램끝설정(새끝);
        return 새끝;
    }

    public int 프로그램끝늘리기(과정 현재과정, int 증가량) {
        int 이전끝 = 현재과정.프로그램끝();
        int boađus = 프로그램끝(현재과정, 이전끝 + 증가량);
        return boađus < 0 ? boađus : 이전끝;
    }

    public int 실행(과정 현재과정, byte[] 실행파일) {
        return 실행(현재과정, 실행파일, new String[0], new String[0]);
    }

    public int 실행(과정 현재과정, byte[] 실행파일, String[] 인자, String[] luondu) {
        실행파일적재기.실행영상 영상;
        try {
            영상 = 적재기.검사(실행파일);
        } catch (IllegalArgumentException Meattáhus) {
            return -8;
        }
        if (인자 == null || luondu == null || 인자.length > 16 || luondu.length > 16) {
            return -7;
        }
        for (실행파일적재기.구역 구역 : 영상.구역들()) {
            if ((구역.깃발() & 2) == 0 || 구역.Sturrodat() == 0) {
                continue;
            }
            int 첫쪽 = 구역.주소() / 쪽관리자.쪽크기;
            int 끝쪽 = (구역.주소() + 구역.Sturrodat() + 쪽관리자.쪽크기 - 1) / 쪽관리자.쪽크기;
            for (int 번호 = 첫쪽; 번호 < 끝쪽; 번호++) {
                int 주소 = 번호 * 쪽관리자.쪽크기;
                try {
                    쪽관리.바이트읽기(현재과정.주소공간(), 주소);
                    쪽관리.범위개인쓰기(현재과정.주소공간(), 주소, 쪽관리자.쪽크기);
                } catch (IllegalStateException Meattáhus) {
                    쪽관리.쪽연결(현재과정.주소공간(), 주소, true);
                }
            }
            for (int 번호 = 0; 번호 < 구역.Sturrodat(); 번호++) {
                byte Árvu = 구역.종류() == 8 ? 0 : 실행파일[구역.파일위치() + 번호];
                쪽관리.바이트쓰기(현재과정.주소공간(), 구역.주소() + 번호, Árvu);
            }
        }
        현재과정.실행문맥설정(영상.시작주소(), 인자, luondu);
        현재과정.파일서술자().실행시닫기();
        return 0;
    }

    public void 끝내기(과정 현재과정, int 상태) {
        현재과정.종료(상태);
    }
}
