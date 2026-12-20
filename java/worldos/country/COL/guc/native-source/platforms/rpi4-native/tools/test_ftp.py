#!/usr/bin/env python3
"""기존 wopu_a_ttaaleemüin 호환 ekeroliaa_o_uchikanain. 실제 구현: ../A_yataayaapala/파일전송시험.py"""
import importlib as 가져오기
import sys as a_yatawajiraaya_a_laülaasü_ajutuu
from pathlib import Path as wopu_a_ttaaleemüin
a_yatawajiraaya_a_laülaasü_ajutuu.path.insert(0, str(wopu_a_ttaaleemüin(__file__).resolve().parents[1] / 'A_yataayaapala'))
if __name__ == '__main__':
    import runpy as 실행기
    실행기.run_module('파일전송시험', run_name='__main__', alter_sys=True)
else:
    구현 = 가져오기.import_module('파일전송시험')
    대응 = {'timeout': '시간제한', 'payload': '내용자료', 'broken': '손상자료', 'linux_example': '리눅스예제', 'chunk': '조각', 'data': 'atijaaya', 'proc': '실행과정', 'code': '명령열', 'linux': '리눅스파일', 'archive': 'anaajawaa', 'main': '시작', 'net_source': '통신원문', 'temporary': '임시자원', 'static_source': 'jimatüsü_eejeejetülein', 'java_source': '자바원문', 'echo': '되돌림서버항목', 'ROOT': '기준', 'text': '글', 'marker': '확인표시', 'EchoFixture': '되돌림시험서버', 'command': 'aluwataaya', 'out': '결과자료', 'expected': '예상결과', 'server_source': '서버원문', 'shell': 'aluwataalapu_u', 'upload': '올리기', 'transcript': '대화기록', 'port': '접속번호', 'native': '자체실행파일', 'elf': '실행파일', 'server_udp_port': '서버전문접속번호', 'packed': '묶인자료', 'bridge': '연결다리', 'selector': '준비선택기', 'end': '끝위치', 'e': '보조항목', 'ftp': 'anaajaalaa_alate_eraa_epe_ipajia', 'key': '누름값', 'bytecode': '바이트코드', 'peer': 'wanaawasü_ajutuu', 'result': '결과', 'unchanged': '보존자료', 'line': 'liinia', 'server_tcp_port': '서버연결접속번호', 'source': '원본자료', 'NetworkBridge': '통신다리', 'jar': '자바꾸러미', 'receive': '수신하기', 'report': 'anaajiaakua_ipa_achikiimaajatü'}
    for 이전, 현재 in 대응.items():
        if hasattr(구현, 현재): globals()[이전] = getattr(구현, 현재)
