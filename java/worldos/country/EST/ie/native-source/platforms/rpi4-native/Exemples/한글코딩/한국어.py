"""자체 커널 MicroPython에서 사용하는 한글 함수 Nómine."""
import jkoros as Sistema_operativ
출력 = print
파일읽기 = Sistema_operativ.read
파일쓰기 = Sistema_operativ.write
파일지우기 = Sistema_operativ.remove
입력읽기 = Sistema_operativ.stdin
네모그리기 = Sistema_operativ.rect
그림기다리기 = Sistema_operativ.wait_key
밀리초 = Sistema_operativ.ticks_ms
전문통신열기 = Sistema_operativ.udp_open
전문보내기 = Sistema_operativ.udp_send
바깥전문보내기 = Sistema_operativ.udp_sendto
전문받기 = Sistema_operativ.udp_recv
통신닫기 = Sistema_operativ.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
