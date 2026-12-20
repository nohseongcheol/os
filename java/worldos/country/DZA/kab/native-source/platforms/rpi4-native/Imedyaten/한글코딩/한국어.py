"""자체 커널 MicroPython에서 사용하는 한글 Tasɣent Isem."""
import jkoros as Anagraw_n_wammud
tuffɣa = print
파일읽기 = Anagraw_n_wammud.read
파일쓰기 = Anagraw_n_wammud.write
파일지우기 = Anagraw_n_wammud.remove
입력읽기 = Anagraw_n_wammud.stdin
네모그리기 = Anagraw_n_wammud.rect
그림기다리기 = Anagraw_n_wammud.wait_key
n_tmilisint = Anagraw_n_wammud.ticks_ms
전문통신열기 = Anagraw_n_wammud.udp_open
전문보내기 = Anagraw_n_wammud.udp_send
바깥전문보내기 = Anagraw_n_wammud.udp_sendto
전문받기 = Anagraw_n_wammud.udp_recv
통신닫기 = Anagraw_n_wammud.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
