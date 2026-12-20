"""자체 커널의 Dosiero·interkomunikiĝo·ekrano 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as Operaciumo
import sys as 실행환경

def Eligo(*Valoro, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Valoro, **기존인수)

entjero = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, indekso, Priskribo="Operaciumo 작업에 실패했습니다."):
        super().__init__(indekso, Priskribo)
        자신.indekso = indekso
        자신.Priskribo = Priskribo

def 운영호출(funkcio, *Argumentoj):
    try:
        return funkcio(*Argumentoj)
    except OSError as eraro:
        indekso = eraro.args[0] if eraro.args else 0
        raise 운영체제오류(indekso)

def 글부호화(Teksto):
    return Teksto.encode("utf-8")

def 글해독(datumo):
    return datumo.decode("utf-8")

def 파일읽기(Nomo):
    return 운영호출(Operaciumo.read, Nomo)

def 파일쓰기(Nomo, datumo):
    return 운영호출(Operaciumo.write, Nomo, datumo)

def 파일지우기(Nomo):
    return 운영호출(Operaciumo.remove, Nomo)

def 전문통신열기(Porda_numero):
    return 운영호출(Operaciumo.udp_open, Porda_numero)

def 전문보내기(종단, Porda_numero, datumo):
    return 운영호출(Operaciumo.udp_send, 종단, Porda_numero, datumo)

def 바깥전문보내기(종단, adreso, Porda_numero, datumo):
    return 운영호출(Operaciumo.udp_sendto, 종단, adreso, Porda_numero, datumo)

def 전문받기(종단):
    return 운영호출(Operaciumo.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(Operaciumo.udp_close, 종단)

def 네모그리기(*Argumentoj):
    return 운영호출(Operaciumo.rect, *Argumentoj)

def 화면크기():
    return 운영호출(Operaciumo.screen_size)

def 그림기다리기():
    return 운영호출(Operaciumo.wait_key)

milisekundo = Operaciumo.ticks_ms
