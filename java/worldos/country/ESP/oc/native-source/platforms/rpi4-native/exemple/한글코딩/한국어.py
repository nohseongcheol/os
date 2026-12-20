"""자체 커널 MicroPython에서 사용하는 한글 Foncion Nom."""
import jkoros as Sistèma_operatiu
Sortida = print
파일읽기 = Sistèma_operatiu.read
파일쓰기 = Sistèma_operatiu.write
파일지우기 = Sistèma_operatiu.remove
입력읽기 = Sistèma_operatiu.stdin
네모그리기 = Sistèma_operatiu.rect
그림기다리기 = Sistèma_operatiu.wait_key
밀리초 = Sistèma_operatiu.ticks_ms
전문통신열기 = Sistèma_operatiu.udp_open
전문보내기 = Sistèma_operatiu.udp_send
바깥전문보내기 = Sistèma_operatiu.udp_sendto
전문받기 = Sistèma_operatiu.udp_recv
통신닫기 = Sistèma_operatiu.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
