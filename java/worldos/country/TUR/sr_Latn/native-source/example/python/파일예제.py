from 한국어 import izlaz, 파일쓰기, 파일읽기, kodirati_SMS, 글해독
podaci = "PYTHON Datoteka: sr_Latn 😀\n"
파일쓰기("python.txt", kodirati_SMS(podaci))
읽은글 = 글해독(파일읽기("python.txt"))
assert 읽은글 == podaci
izlaz(읽은글, 끝="")
