PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords 원격접속
remote: build
	$(PYTHON) Minanw/실행.py --remote --resolution $(RESOLUTION) $(ARGS)
원격접속: remote
test-remote: build
	$(PYTHON) Minanw/원격접속시험.py
test-passwords: build
	$(PYTHON) Minanw/암호길이시험.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter 통신망 -I vendor/lwip/src/include 시험/유선망시험.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) Minanw/빌드.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) Minanw/COSL배포.py check
cosl-dist: build
	$(PYTHON) Minanw/영상만들기.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) Minanw/COSL배포.py bundle
	$(PYTHON) Minanw/재연결시험.py
desktop: build
	$(PYTHON) Minanw/실행.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) Minanw/셸시험.py
test-windows: build
	$(PYTHON) Minanw/창시험.py
test-swing: build
	$(PYTHON) Minanw/화면요소시험.py
test-stream: build
	$(PYTHON) Minanw/흐름시험.py
test-ftp: build
	$(PYTHON) Minanw/파일전송시험.py
test-elf: build
	$(PYTHON) Minanw/실행파일시험.py
test-examples: build
	$(PYTHON) Minanw/예제시험.py
network: build
	$(PYTHON) Minanw/실행.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) Minanw/코딩시험.py
test-desktop: build
	$(PYTHON) Minanw/바탕화면시험.py
run: build
	$(PYTHON) Minanw/실행.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) Minanw/자바가상기계시험.py
test: build test-compiler
	$(PYTHON) Minanw/한글입력시험.py
	$(PYTHON) Minanw/셸시험.py
	$(PYTHON) Minanw/바탕화면시험.py
	$(PYTHON) Minanw/창시험.py
	$(PYTHON) Minanw/화면요소시험.py
	$(PYTHON) Minanw/흐름시험.py
	$(PYTHON) Minanw/코딩시험.py
	$(PYTHON) Minanw/자바가상기계시험.py
	$(PYTHON) Minanw/부팅시험.py
	$(PYTHON) Minanw/꾸러미시험.py
	$(PYTHON) Minanw/해상도시험.py
	$(PYTHON) Minanw/창크기시험.py
image: build
	$(PYTHON) Minanw/영상만들기.py --resolution $(RESOLUTION)
	$(PYTHON) Minanw/개발꾸러미내보내기.py
sdk: build
	$(PYTHON) Minanw/개발꾸러미내보내기.py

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
	$(PYTHON) Minanw/부팅시험.py
test-remmina: build
	$(PYTHON) Minanw/원격한글시험.py
test-naming:
	$(PYTHON) Minanw/명명검사.py --시언어
	$(PYTHON) Minanw/직접호출검사.py
	$(PYTHON) Minanw/원문검토.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) Minanw/꾸러미시험.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) Minanw/해상도시험.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) Minanw/창크기시험.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) Minanw/화면갱신시험.py

.PHONY: test-system
test-system: build
	$(PYTHON) Minanw/체계도구시험.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) Minanw/실행계층점검.py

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
