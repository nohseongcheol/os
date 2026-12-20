PYTHON ?= python3
CC := gcc
AR ?= ar
AS ?= as
LD ?= ld
원문목록 := $(shell rg --files Khodi_ya_xihlovo)
구현이름 := 파일입출력 통신종단점 바이트문자열 사용자진입
목적목록 := $(addprefix build/,$(addsuffix .o,$(구현이름))) build/운영체제호출.o
시험이름 := 파일규약시험 자료전문시험 표준입력시험 파일보존시험
시험목록 := $(addprefix build/,$(addsuffix .elf,$(시험이름)))
CFLAGS := -m32 -std=c11 -O2 -ffreestanding -fno-builtin -fno-pie -fno-pic -fno-stack-protector -fno-asynchronous-unwind-tables -fextended-identifiers -nostdinc -Wall -Wextra -Werror -Ibuild/Khodi_ya_xihlovo/포함
.PHONY: all test test-tools
all: build/libposix-kor.a $(시험목록)
build/변환완료: $(원문목록) Bokisi_ra_switirhisiwa/식별자변환.py
	mkdir -p build
	$(PYTHON) Bokisi_ra_switirhisiwa/식별자변환.py Khodi_ya_xihlovo build/Khodi_ya_xihlovo
	touch $@
build/%.o: build/변환완료
	$(CC) $(CFLAGS) -c build/Khodi_ya_xihlovo/구현/$*.c -o $@
build/운영체제호출.o: 기계/운영체제호출.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/사용자시작.o: 기계/사용자시작.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/libposix-kor.a: $(목적목록)
	$(AR) rcs $@ $^
build/%.elf: build/변환완료 build/사용자시작.o build/libposix-kor.a ../compiler/사용자배치.ld
	$(CC) $(CFLAGS) -c build/Khodi_ya_xihlovo/시험/$*.c -o build/$*.o
	$(LD) -m elf_i386 -T ../compiler/사용자배치.ld -o $@ build/사용자시작.o build/$*.o build/libposix-kor.a
test:
	$(MAKE) -C ../os test-posix
test-tools:
	$(PYTHON) Bokisi_ra_switirhisiwa/변환시험.py

.PHONY: clean
clean:
	rm -rf -- build
