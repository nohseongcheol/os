"""자체 커널의 Afaylu·Taɣwalt·Agdil 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as Anagraw_n_wammud
import sys as 실행환경

def tuffɣa(*Azal, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Azal, **기존인수)

Ummid = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, 설명="Anagraw_n_wammud 작업에 실패했습니다."):
        super().__init__(번호, 설명)
        자신.번호 = 번호
        자신.설명 = 설명

def 운영호출(Tasɣent, *Ifukal):
    try:
        return Tasɣent(*Ifukal)
    except OSError as Agul:
        번호 = Agul.args[0] if Agul.args else 0
        raise 운영체제오류(번호)

def 글부호화(글):
    return 글.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(Isem):
    return 운영호출(Anagraw_n_wammud.read, Isem)

def 파일쓰기(Isem, 자료):
    return 운영호출(Anagraw_n_wammud.write, Isem, 자료)

def 파일지우기(Isem):
    return 운영호출(Anagraw_n_wammud.remove, Isem)

def 전문통신열기(Uṭṭun_n_tewwurt):
    return 운영호출(Anagraw_n_wammud.udp_open, Uṭṭun_n_tewwurt)

def 전문보내기(종단, Uṭṭun_n_tewwurt, 자료):
    return 운영호출(Anagraw_n_wammud.udp_send, 종단, Uṭṭun_n_tewwurt, 자료)

def 바깥전문보내기(종단, Tansa, Uṭṭun_n_tewwurt, 자료):
    return 운영호출(Anagraw_n_wammud.udp_sendto, 종단, Tansa, Uṭṭun_n_tewwurt, 자료)

def 전문받기(종단):
    return 운영호출(Anagraw_n_wammud.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(Anagraw_n_wammud.udp_close, 종단)

def 네모그리기(*Ifukal):
    return 운영호출(Anagraw_n_wammud.rect, *Ifukal)

def 화면크기():
    return 운영호출(Anagraw_n_wammud.screen_size)

def 그림기다리기():
    return 운영호출(Anagraw_n_wammud.wait_key)

n_tmilisint = Anagraw_n_wammud.ticks_ms
