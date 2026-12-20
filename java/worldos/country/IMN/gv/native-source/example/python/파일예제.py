from 한국어 import 출력, 파일쓰기, 파일읽기, 글부호화, 글해독
nheeghyn = "PYTHON COADAN: gv 😀\n"
파일쓰기("python.txt", 글부호화(nheeghyn))
읽은글 = 글해독(파일읽기("python.txt"))
assert 읽은글 == nheeghyn
출력(읽은글, 끝="")
