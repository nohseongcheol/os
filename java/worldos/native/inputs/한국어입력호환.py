"""이전 입력 모듈·호출 이름의 호환 진입점."""
from 언어입력 import 언어입력, 입력기만들기

class 이전입력(언어입력):
    def __init__(자신, *인수, **지정):
        대응={'send':'보내기','profile':'설정'}
        super().__init__(*인수, **{대응.get(항목,항목):값 for 항목,값 in 지정.items()})

    def 글쇠넣기(자신, *인수, **지정):
        대응={'key':'글쇠','altgr':'오른쪽보조'}
        return super().글쇠넣기(*인수, **{대응.get(항목,항목):값 for 항목,값 in 지정.items()})

def 이전속성(이름):
    return property(lambda 자신:getattr(자신,이름),lambda 자신,값:setattr(자신,이름,값))

for 이전,현재 in {'send':'보내기','profile':'설정','table':'글자표','prefixes':'앞글자들','pending':'조합중','visible':'표시글','candidate':'후보번호','accent':'결합글자'}.items():
    setattr(이전입력,이전,이전속성(현재))
setattr(이전입력,'replace',언어입력.표시바꾸기)
setattr(이전입력,'value',언어입력.조합값)

def 이전생성(*인수, **지정):
    대응={'send':'보내기','directory':'기준폴더'}
    결과=입력기만들기(*인수, **{대응.get(항목,항목):값 for 항목,값 in 지정.items()})
    return 이전입력(결과.보내기,결과.설정) if isinstance(결과,언어입력) else 결과

globals().update({'LocalInput':이전입력,'create':이전생성})
