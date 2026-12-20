PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords 원격접속
remote: build
	$(PYTHON) Imassn/실행.py --remote --resolution $(RESOLUTION) $(ARGS)
원격접속: remote
test-remote: build
	$(PYTHON) Imassn/원격접속시험.py
test-passwords: build
	$(PYTHON) Imassn/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter 통신망 -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Imassn/빌드.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Imassn/COSL배포.py check
cosl-dist: build
	$(PYTHON) Imassn/영상만들기.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Imassn/COSL배포.py bundle
	$(PYTHON) Imassn/재연결시험.py
desktop: build
	$(PYTHON) Imassn/실행.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Imassn/셸시험.py
test-windows: build
	$(PYTHON) Imassn/창시험.py
test-swing: build
	$(PYTHON) Imassn/화면요소시험.py
test-stream: build
	$(PYTHON) Imassn/흐름시험.py
test-ftp: build
	$(PYTHON) Imassn/파일전송시험.py
test-elf: build
	$(PYTHON) Imassn/실행파일시험.py
test-examples: build
	$(PYTHON) Imassn/예제시험.py
network: build
	$(PYTHON) Imassn/실행.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Imassn/코딩시험.py
test-desktop: build
	$(PYTHON) Imassn/바탕화면시험.py
run: build
	$(PYTHON) Imassn/실행.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Imassn/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Imassn/한글입력시험.py
	$(PYTHON) Imassn/셸시험.py
	$(PYTHON) Imassn/바탕화면시험.py
	$(PYTHON) Imassn/창시험.py
	$(PYTHON) Imassn/화면요소시험.py
	$(PYTHON) Imassn/흐름시험.py
	$(PYTHON) Imassn/코딩시험.py
	$(PYTHON) Imassn/자바가상기계시험.py
	$(PYTHON) Imassn/부팅시험.py
	$(PYTHON) Imassn/꾸러미시험.py
	$(PYTHON) Imassn/해상도시험.py
	$(PYTHON) Imassn/창크기시험.py
image: build
	$(PYTHON) Imassn/영상만들기.py --resolution $(RESOLUTION)
	$(PYTHON) Imassn/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Imassn/개발꾸러미내보내기.py

.PHONY: 모두 빌드 실행 시험 통신 바탕화면 영상 개발꾸러미
모두: all
빌드: build
실행: run
시험: test
통신: network
바탕화면: desktop
영상: image
개발꾸러미: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) Imassn/부팅시험.py
test-remmina: build
	$(PYTHON) Imassn/원격한글시험.py
test-naming:
	$(PYTHON) Imassn/명명검사.py --시언어
	$(PYTHON) Imassn/직접호출검사.py
	$(PYTHON) Imassn/원문검토.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Imassn/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Imassn/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Imassn/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Imassn/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Imassn/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Imassn/실행계층점검.py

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
