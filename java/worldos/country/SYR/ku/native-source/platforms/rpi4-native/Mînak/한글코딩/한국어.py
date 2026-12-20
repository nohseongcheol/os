"""자체 커널 MicroPython에서 사용하는 한글 함수 Nav."""
import jkoros as pergala_xebitandinê
출력 = print
파일읽기 = pergala_xebitandinê.read
파일쓰기 = pergala_xebitandinê.write
파일지우기 = pergala_xebitandinê.remove
입력읽기 = pergala_xebitandinê.stdin
네모그리기 = pergala_xebitandinê.rect
그림기다리기 = pergala_xebitandinê.wait_key
밀리초 = pergala_xebitandinê.ticks_ms
전문통신열기 = pergala_xebitandinê.udp_open
전문보내기 = pergala_xebitandinê.udp_send
바깥전문보내기 = pergala_xebitandinê.udp_sendto
전문받기 = pergala_xebitandinê.udp_recv
통신닫기 = pergala_xebitandinê.udp_close

def 글해독(자료):
    return 자료.decode("utf-8")
