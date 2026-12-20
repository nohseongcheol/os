"""자체 커널 MicroPython에서 사용하는 한글 함수 No."""
import jkoros as sistinme_d_operance
출력 = print
파일읽기 = sistinme_d_operance.read
파일쓰기 = sistinme_d_operance.write
파일지우기 = sistinme_d_operance.remove
입력읽기 = sistinme_d_operance.stdin
네모그리기 = sistinme_d_operance.rect
그림기다리기 = sistinme_d_operance.wait_key
밀리초 = sistinme_d_operance.ticks_ms
전문통신열기 = sistinme_d_operance.udp_open
전문보내기 = sistinme_d_operance.udp_send
바깥전문보내기 = sistinme_d_operance.udp_sendto
전문받기 = sistinme_d_operance.udp_recv
통신닫기 = sistinme_d_operance.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
