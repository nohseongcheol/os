"""자체 커널 MicroPython에서 사용하는 한글 funkcio Nomo."""
import jkoros as Operaciumo
Eligo = print
파일읽기 = Operaciumo.read
파일쓰기 = Operaciumo.write
파일지우기 = Operaciumo.remove
입력읽기 = Operaciumo.stdin
네모그리기 = Operaciumo.rect
그림기다리기 = Operaciumo.wait_key
milisekundo = Operaciumo.ticks_ms
전문통신열기 = Operaciumo.udp_open
전문보내기 = Operaciumo.udp_send
바깥전문보내기 = Operaciumo.udp_sendto
전문받기 = Operaciumo.udp_recv
통신닫기 = Operaciumo.udp_close

def 글해독(datumo):
    return datumo.decode("utf-8")
