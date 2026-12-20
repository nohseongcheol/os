PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords ya_kgole_KGOKAGANYA
remote: build
	$(PYTHON) Ditholosi/phethagatša_taelo.py --remote --resolution $(RESOLUTION) $(ARGS)
ya_kgole_KGOKAGANYA: remote
test-remote: build
	$(PYTHON) Ditholosi/원격접속시험.py
test-passwords: build
	$(PYTHON) Ditholosi/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter Netweke_kgoboko -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Ditholosi/aga_lenaneo.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Ditholosi/COSL배포.py check
cosl-dist: build
	$(PYTHON) Ditholosi/영상만들기.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Ditholosi/COSL배포.py bundle
	$(PYTHON) Ditholosi/재연결시험.py
desktop: build
	$(PYTHON) Ditholosi/phethagatša_taelo.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Ditholosi/셸시험.py
test-windows: build
	$(PYTHON) Ditholosi/창시험.py
test-swing: build
	$(PYTHON) Ditholosi/화면요소시험.py
test-stream: build
	$(PYTHON) Ditholosi/흐름시험.py
test-ftp: build
	$(PYTHON) Ditholosi/파일전송시험.py
test-elf: build
	$(PYTHON) Ditholosi/실행파일시험.py
test-examples: build
	$(PYTHON) Ditholosi/예제시험.py
network: build
	$(PYTHON) Ditholosi/phethagatša_taelo.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Ditholosi/코딩시험.py
test-desktop: build
	$(PYTHON) Ditholosi/바탕화면시험.py
run: build
	$(PYTHON) Ditholosi/phethagatša_taelo.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Ditholosi/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Ditholosi/한글입력시험.py
	$(PYTHON) Ditholosi/셸시험.py
	$(PYTHON) Ditholosi/바탕화면시험.py
	$(PYTHON) Ditholosi/창시험.py
	$(PYTHON) Ditholosi/화면요소시험.py
	$(PYTHON) Ditholosi/흐름시험.py
	$(PYTHON) Ditholosi/코딩시험.py
	$(PYTHON) Ditholosi/자바가상기계시험.py
	$(PYTHON) Ditholosi/부팅시험.py
	$(PYTHON) Ditholosi/꾸러미시험.py
	$(PYTHON) Ditholosi/해상도시험.py
	$(PYTHON) Ditholosi/창크기시험.py
image: build
	$(PYTHON) Ditholosi/영상만들기.py --resolution $(RESOLUTION)
	$(PYTHON) Ditholosi/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Ditholosi/개발꾸러미내보내기.py

.PHONY: 모두 aga_lenaneo phethagatša_taelo 시험 Poledišano teskethopo_pogelo seswantšho_boleng 개발꾸러미
모두: all
aga_lenaneo: build
phethagatša_taelo: run
시험: test
Poledišano: network
teskethopo_pogelo: desktop
seswantšho_boleng: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) Ditholosi/부팅시험.py
test-remmina: build
	$(PYTHON) Ditholosi/원격한글시험.py
test-naming:
	$(PYTHON) Ditholosi/명명검사.py --시언어
	$(PYTHON) Ditholosi/직접호출검사.py
	$(PYTHON) Ditholosi/mohlodi_hlahloba.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Ditholosi/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Ditholosi/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Ditholosi/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Ditholosi/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Ditholosi/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Ditholosi/실행계층점검.py

.PHONY: clean
clean:
	# Keep device credentials and downloaded packages.
	@if test -d build/remote; then \
		find build/remote -mindepth 1 -maxdepth 1 ! -name access.json ! -name host-key.der -exec rm -rf -- {} +; \
	fi
	@if test -d build; then \
		find build -mindepth 1 -maxdepth 1 ! -name remote ! -name pip-cache -exec rm -rf -- {} +; \
	fi
	rm -rf -- dist
