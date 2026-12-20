from 한국어 import 출력, 파일쓰기, 파일읽기, 글부호화, 글해독
datumi = "PYTHON Dokumento: io 😀\n"
파일쓰기("python.txt", 글부호화(datumi))
읽은글 = 글해독(파일읽기("python.txt"))
assert 읽은글 == datumi
출력(읽은글, 끝="")
