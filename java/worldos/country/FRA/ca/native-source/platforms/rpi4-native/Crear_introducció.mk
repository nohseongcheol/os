PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords remot_CONNECTA
remote: build
	$(PYTHON) Eines/Executa_ordre.py --remote --resolution $(RESOLUTION) $(ARGS)
remot_CONNECTA: remote
test-remote: build
	$(PYTHON) Eines/원격접속시험.py
test-passwords: build
	$(PYTHON) Eines/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter xarxa_Pila -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Eines/generar_sistema.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Eines/COSL배포.py check
cosl-dist: build
	$(PYTHON) Eines/Crear_IMATGE.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Eines/COSL배포.py bundle
	$(PYTHON) Eines/재연결시험.py
desktop: build
	$(PYTHON) Eines/Executa_ordre.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Eines/셸시험.py
test-windows: build
	$(PYTHON) Eines/창시험.py
test-swing: build
	$(PYTHON) Eines/화면요소시험.py
test-stream: build
	$(PYTHON) Eines/흐름시험.py
test-ftp: build
	$(PYTHON) Eines/파일전송시험.py
test-elf: build
	$(PYTHON) Eines/실행파일시험.py
test-examples: build
	$(PYTHON) Eines/예제시험.py
network: build
	$(PYTHON) Eines/Executa_ordre.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Eines/코딩시험.py
test-desktop: build
	$(PYTHON) Eines/바탕화면시험.py
run: build
	$(PYTHON) Eines/Executa_ordre.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Eines/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Eines/한글입력시험.py
	$(PYTHON) Eines/셸시험.py
	$(PYTHON) Eines/바탕화면시험.py
	$(PYTHON) Eines/창시험.py
	$(PYTHON) Eines/화면요소시험.py
	$(PYTHON) Eines/흐름시험.py
	$(PYTHON) Eines/코딩시험.py
	$(PYTHON) Eines/자바가상기계시험.py
	$(PYTHON) Eines/부팅시험.py
	$(PYTHON) Eines/꾸러미시험.py
	$(PYTHON) Eines/해상도시험.py
	$(PYTHON) Eines/창크기시험.py
image: build
	$(PYTHON) Eines/Crear_IMATGE.py --resolution $(RESOLUTION)
	$(PYTHON) Eines/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Eines/개발꾸러미내보내기.py

.PHONY: 모두 generar_sistema Executa_ordre 시험 comunicació escriptori_visualitzar IMATGE_VALOR 개발꾸러미
모두: all
generar_sistema: build
Executa_ordre: run
시험: test
comunicació: network
escriptori_visualitzar: desktop
IMATGE_VALOR: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) Eines/부팅시험.py
test-remmina: build
	$(PYTHON) Eines/원격한글시험.py
test-naming:
	$(PYTHON) Eines/명명검사.py --시언어
	$(PYTHON) Eines/직접호출검사.py
	$(PYTHON) Eines/font_revisió.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Eines/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Eines/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Eines/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Eines/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Eines/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Eines/실행계층점검.py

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
