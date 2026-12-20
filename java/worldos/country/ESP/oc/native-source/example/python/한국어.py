"""자체 커널의 Fichièr·comunicacion·ecran 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as Sistèma_operatiu
import sys as 실행환경

def Sortida(*Valor, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Valor, **기존인수)

nombre_entièr = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, Descripcion="Sistèma_operatiu 작업에 실패했습니다."):
        super().__init__(번호, Descripcion)
        자신.번호 = 번호
        자신.Descripcion = Descripcion

def 운영호출(Foncion, *인수):
    try:
        return Foncion(*인수)
    except OSError as ERROR:
        번호 = ERROR.args[0] if ERROR.args else 0
        raise 운영체제오류(번호)

def 글부호화(Tèxte):
    return Tèxte.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(Nom):
    return 운영호출(Sistèma_operatiu.read, Nom)

def 파일쓰기(Nom, 자료):
    return 운영호출(Sistèma_operatiu.write, Nom, 자료)

def 파일지우기(Nom):
    return 운영호출(Sistèma_operatiu.remove, Nom)

def 전문통신열기(Numèro_de_pòrt):
    return 운영호출(Sistèma_operatiu.udp_open, Numèro_de_pòrt)

def 전문보내기(종단, Numèro_de_pòrt, 자료):
    return 운영호출(Sistèma_operatiu.udp_send, 종단, Numèro_de_pòrt, 자료)

def 바깥전문보내기(종단, Adreça, Numèro_de_pòrt, 자료):
    return 운영호출(Sistèma_operatiu.udp_sendto, 종단, Adreça, Numèro_de_pòrt, 자료)

def 전문받기(종단):
    return 운영호출(Sistèma_operatiu.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(Sistèma_operatiu.udp_close, 종단)

def 네모그리기(*인수):
    return 운영호출(Sistèma_operatiu.rect, *인수)

def 화면크기():
    return 운영호출(Sistèma_operatiu.screen_size)

def 그림기다리기():
    return 운영호출(Sistèma_operatiu.wait_key)

밀리초 = Sistèma_operatiu.ticks_ms
