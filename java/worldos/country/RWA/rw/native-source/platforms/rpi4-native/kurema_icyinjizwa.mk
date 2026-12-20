PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords kure_Guhuza
remote: build
	$(PYTHON) Ibikoresho/gukora_ibwiriza.py --remote --resolution $(RESOLUTION) $(ARGS)
kure_Guhuza: remote
test-remote: build
	$(PYTHON) Ibikoresho/원격접속시험.py
test-passwords: build
	$(PYTHON) Ibikoresho/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter Urusobemiyoboro_Ikirundo -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Ibikoresho/gusohora_sisitemu.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Ibikoresho/COSL배포.py check
cosl-dist: build
	$(PYTHON) Ibikoresho/kurema_ishusho.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Ibikoresho/COSL배포.py bundle
	$(PYTHON) Ibikoresho/재연결시험.py
desktop: build
	$(PYTHON) Ibikoresho/gukora_ibwiriza.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Ibikoresho/셸시험.py
test-windows: build
	$(PYTHON) Ibikoresho/창시험.py
test-swing: build
	$(PYTHON) Ibikoresho/화면요소시험.py
test-stream: build
	$(PYTHON) Ibikoresho/흐름시험.py
test-ftp: build
	$(PYTHON) Ibikoresho/파일전송시험.py
test-elf: build
	$(PYTHON) Ibikoresho/실행파일시험.py
test-examples: build
	$(PYTHON) Ibikoresho/예제시험.py
network: build
	$(PYTHON) Ibikoresho/gukora_ibwiriza.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Ibikoresho/코딩시험.py
test-desktop: build
	$(PYTHON) Ibikoresho/바탕화면시험.py
run: build
	$(PYTHON) Ibikoresho/gukora_ibwiriza.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Ibikoresho/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Ibikoresho/한글입력시험.py
	$(PYTHON) Ibikoresho/셸시험.py
	$(PYTHON) Ibikoresho/바탕화면시험.py
	$(PYTHON) Ibikoresho/창시험.py
	$(PYTHON) Ibikoresho/화면요소시험.py
	$(PYTHON) Ibikoresho/흐름시험.py
	$(PYTHON) Ibikoresho/코딩시험.py
	$(PYTHON) Ibikoresho/자바가상기계시험.py
	$(PYTHON) Ibikoresho/부팅시험.py
	$(PYTHON) Ibikoresho/꾸러미시험.py
	$(PYTHON) Ibikoresho/해상도시험.py
	$(PYTHON) Ibikoresho/창크기시험.py
image: build
	$(PYTHON) Ibikoresho/kurema_ishusho.py --resolution $(RESOLUTION)
	$(PYTHON) Ibikoresho/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Ibikoresho/개발꾸러미내보내기.py

.PHONY: 모두 gusohora_sisitemu gukora_ibwiriza 시험 Itumanaho biro_igaragaza ishusho_agaciro 개발꾸러미
모두: all
gusohora_sisitemu: build
gukora_ibwiriza: run
시험: test
Itumanaho: network
biro_igaragaza: desktop
ishusho_agaciro: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) Ibikoresho/부팅시험.py
test-remmina: build
	$(PYTHON) Ibikoresho/원격한글시험.py
test-naming:
	$(PYTHON) Ibikoresho/명명검사.py --시언어
	$(PYTHON) Ibikoresho/직접호출검사.py
	$(PYTHON) Ibikoresho/inkomoko_isuzuma.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Ibikoresho/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Ibikoresho/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Ibikoresho/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Ibikoresho/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Ibikoresho/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Ibikoresho/실행계층점검.py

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
