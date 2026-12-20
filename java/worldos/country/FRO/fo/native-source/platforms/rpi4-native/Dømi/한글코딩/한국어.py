"""자체 커널 MicroPython에서 사용하는 한글 함수 Navn."""
import jkoros as Stýrikervi
출력 = print
파일읽기 = Stýrikervi.read
파일쓰기 = Stýrikervi.write
파일지우기 = Stýrikervi.remove
입력읽기 = Stýrikervi.stdin
네모그리기 = Stýrikervi.rect
그림기다리기 = Stýrikervi.wait_key
millisekund = Stýrikervi.ticks_ms
전문통신열기 = Stýrikervi.udp_open
전문보내기 = Stýrikervi.udp_send
바깥전문보내기 = Stýrikervi.udp_sendto
전문받기 = Stýrikervi.udp_recv
통신닫기 = Stýrikervi.udp_close

def 글해독(dáta):
    return dáta.decode("utf-8")
