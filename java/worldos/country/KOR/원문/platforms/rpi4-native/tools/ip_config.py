"""이전 ip_config 모듈·명령행 규약의 호환 진입점."""
from pathlib import Path as 경로
import importlib.util as 모듈도구
규약=모듈도구.spec_from_file_location('자체통신주소설정',str(경로(__file__).resolve().parents[1]/'도구/통신주소설정.py'))
구현=모듈도구.module_from_spec(규약);규약.loader.exec_module(구현)
def 이전호출(실행,대응):
    def 호출(*인수,**지정):
        return 실행(*인수,**{대응.get(항목,항목):값 for 항목,값 in 지정.items()})
    return 호출
config_path=이전호출(구현.설정경로,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
read_config=이전호출(구현.설정읽기,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
qemu_network=이전호출(구현.가상망설정,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
write_header=이전호출(구현.머리쓰기,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
configure_java=이전호출(구현.자바설정,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
configure_guest_text=이전호출(구현.예제주소반영,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
main=이전호출(구현.시작,{'start': '시작경로', 'path': '설정파일', 'config': '통신설정', 'guest': '가상주소', 'destination': '목적경로', 'source': '원본경로', 'text': '원문'})
DEFAULTS=구현.기본값
if __name__=='__main__':구현.시작()
