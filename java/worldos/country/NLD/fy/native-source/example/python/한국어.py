"""자체 커널의 Bestân·Kommunikaasje·화면 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as 운영체제
import sys as 실행환경

def Utkomst(*Wearde, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Wearde, **기존인수)

Hiel_getal = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, Beskriuwing="운영체제 작업에 실패했습니다."):
        super().__init__(번호, Beskriuwing)
        자신.번호 = 번호
        자신.Beskriuwing = Beskriuwing

def 운영호출(Funksje, *Arguminten):
    try:
        return Funksje(*Arguminten)
    except OSError as Flater:
        번호 = Flater.args[0] if Flater.args else 0
        raise 운영체제오류(번호)

def 글부호화(Tekst):
    return Tekst.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(Namme):
    return 운영호출(운영체제.read, Namme)

def 파일쓰기(Namme, 자료):
    return 운영호출(운영체제.write, Namme, 자료)

def 파일지우기(Namme):
    return 운영호출(운영체제.remove, Namme)

def 전문통신열기(Poartenûmer):
    return 운영호출(운영체제.udp_open, Poartenûmer)

def 전문보내기(종단, Poartenûmer, 자료):
    return 운영호출(운영체제.udp_send, 종단, Poartenûmer, 자료)

def 바깥전문보내기(종단, Adres, Poartenûmer, 자료):
    return 운영호출(운영체제.udp_sendto, 종단, Adres, Poartenûmer, 자료)

def 전문받기(종단):
    return 운영호출(운영체제.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(운영체제.udp_close, 종단)

def 네모그리기(*Arguminten):
    return 운영호출(운영체제.rect, *Arguminten)

def 화면크기():
    return 운영호출(운영체제.screen_size)

def 그림기다리기():
    return 운영호출(운영체제.wait_key)

millisekonde = 운영체제.ticks_ms
