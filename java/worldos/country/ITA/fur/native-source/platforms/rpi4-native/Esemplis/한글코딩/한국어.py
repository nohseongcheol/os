"""자체 커널 MicroPython에서 사용하는 한글 Funzion Nom."""
import jkoros as Sisteme_Operatîf
Jessude = print
파일읽기 = Sisteme_Operatîf.read
파일쓰기 = Sisteme_Operatîf.write
파일지우기 = Sisteme_Operatîf.remove
입력읽기 = Sisteme_Operatîf.stdin
네모그리기 = Sisteme_Operatîf.rect
그림기다리기 = Sisteme_Operatîf.wait_key
밀리초 = Sisteme_Operatîf.ticks_ms
전문통신열기 = Sisteme_Operatîf.udp_open
전문보내기 = Sisteme_Operatîf.udp_send
바깥전문보내기 = Sisteme_Operatîf.udp_sendto
전문받기 = Sisteme_Operatîf.udp_recv
통신닫기 = Sisteme_Operatîf.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
