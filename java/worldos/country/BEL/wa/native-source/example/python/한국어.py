"""자체 커널의 Fitchî·통신·waitroûle 호출과 한국어 예외. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as sistinme_d_operance
import sys as 실행환경

def 출력(*Valixhance, 사이=" ", 끝="\n", **기존인수):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in 기존인수: 기존인수["sep"] = 사이
    if "end" not in 기존인수: 기존인수["end"] = 끝
    print(*Valixhance, **기존인수)

정수 = int
명령인수 = 실행환경.argv
다시시도오류 = 11

class 운영체제오류(OSError):
    def __init__(자신, 번호, Discrijhaedje="sistinme_d_operance 작업에 실패했습니다."):
        super().__init__(번호, Discrijhaedje)
        자신.번호 = 번호
        자신.Discrijhaedje = Discrijhaedje

def 운영호출(함수, *Årgumints):
    try:
        return 함수(*Årgumints)
    except OSError as AROKE:
        번호 = AROKE.args[0] if AROKE.args else 0
        raise 운영체제오류(번호)

def 글부호화(Tecse):
    return Tecse.encode("utf-8")

def 글해독(자료):
    return 자료.decode("utf-8")

def 파일읽기(No):
    return 운영호출(sistinme_d_operance.read, No)

def 파일쓰기(No, 자료):
    return 운영호출(sistinme_d_operance.write, No, 자료)

def 파일지우기(No):
    return 운영호출(sistinme_d_operance.remove, No)

def 전문통신열기(접속번호):
    return 운영호출(sistinme_d_operance.udp_open, 접속번호)

def 전문보내기(종단, 접속번호, 자료):
    return 운영호출(sistinme_d_operance.udp_send, 종단, 접속번호, 자료)

def 바깥전문보내기(종단, 주소, 접속번호, 자료):
    return 운영호출(sistinme_d_operance.udp_sendto, 종단, 주소, 접속번호, 자료)

def 전문받기(종단):
    return 운영호출(sistinme_d_operance.udp_recv, 종단)

def 통신닫기(종단):
    return 운영호출(sistinme_d_operance.udp_close, 종단)

def 네모그리기(*Årgumints):
    return 운영호출(sistinme_d_operance.rect, *Årgumints)

def 화면크기():
    return 운영호출(sistinme_d_operance.screen_size)

def 그림기다리기():
    return 운영호출(sistinme_d_operance.wait_key)

밀리초 = sistinme_d_operance.ticks_ms
