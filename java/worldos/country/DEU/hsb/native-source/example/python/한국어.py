"""자체 커널의 Dataja·Komunikacija·화면 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as 운영체제
import sys as 실행환경

def Wudaće(*Hódnota, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Hódnota, **기존인수)

cyła_ličba = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, wopisanje="운영체제 작업에 실패했습니다."):
        super().__init__(번호, wopisanje)
        자신.번호 = 번호
        자신.wopisanje = wopisanje

def 운영호출(Funkcija, *인수):
    try:
        return Funkcija(*인수)
    except OSError as Zmylk:
        번호 = Zmylk.args[0] if Zmylk.args else 0
        raise 운영체제오류(번호)

def 글부호화(글):
    return 글.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(Mjeno):
    return 운영호출(운영체제.read, Mjeno)

def 파일쓰기(Mjeno, 자료):
    return 운영호출(운영체제.write, Mjeno, 자료)

def 파일지우기(Mjeno):
    return 운영호출(운영체제.remove, Mjeno)

def 전문통신열기(Portowe_čisło):
    return 운영호출(운영체제.udp_open, Portowe_čisło)

def 전문보내기(종단, Portowe_čisło, 자료):
    return 운영호출(운영체제.udp_send, 종단, Portowe_čisło, 자료)

def 바깥전문보내기(종단, Adresa, Portowe_čisło, 자료):
    return 운영호출(운영체제.udp_sendto, 종단, Adresa, Portowe_čisło, 자료)

def 전문받기(종단):
    return 운영호출(운영체제.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(운영체제.udp_close, 종단)

def 네모그리기(*인수):
    return 운영호출(운영체제.rect, *인수)

def 화면크기():
    return 운영호출(운영체제.screen_size)

def 그림기다리기():
    return 운영호출(운영체제.wait_key)

milisekunda = 운영체제.ticks_ms
