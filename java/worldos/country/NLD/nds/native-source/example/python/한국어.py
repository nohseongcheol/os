"""자체 커널의 Datei·통신·Billschirm 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as 운영체제
import sys as 실행환경

def Utgaav(*Wert, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Wert, **기존인수)

Hele_Tall = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, Beschrieven="운영체제 작업에 실패했습니다."):
        super().__init__(번호, Beschrieven)
        자신.번호 = 번호
        자신.Beschrieven = Beschrieven

def 운영호출(함수, *Argumenten):
    try:
        return 함수(*Argumenten)
    except OSError as Fehler:
        번호 = Fehler.args[0] if Fehler.args else 0
        raise 운영체제오류(번호)

def 글부호화(Text):
    return Text.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(Naam):
    return 운영호출(운영체제.read, Naam)

def 파일쓰기(Naam, 자료):
    return 운영호출(운영체제.write, Naam, 자료)

def 파일지우기(Naam):
    return 운영호출(운영체제.remove, Naam)

def 전문통신열기(접속번호):
    return 운영호출(운영체제.udp_open, 접속번호)

def 전문보내기(종단, 접속번호, 자료):
    return 운영호출(운영체제.udp_send, 종단, 접속번호, 자료)

def 바깥전문보내기(종단, 주소, 접속번호, 자료):
    return 운영호출(운영체제.udp_sendto, 종단, 주소, 접속번호, 자료)

def 전문받기(종단):
    return 운영호출(운영체제.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(운영체제.udp_close, 종단)

def 네모그리기(*Argumenten):
    return 운영호출(운영체제.rect, *Argumenten)

def 화면크기():
    return 운영호출(운영체제.screen_size)

def 그림기다리기():
    return 운영호출(운영체제.wait_key)

Millisekunnen = 운영체제.ticks_ms
