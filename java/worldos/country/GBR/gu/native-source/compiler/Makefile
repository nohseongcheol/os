PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/ગણના

build/ગણના: 미리번역.sh $(wildcard 자바도구/*) સામાન્ય_ભાષા_રનટાઇમ_સપોર્ટ.s 리눅스시작.s ઉદાહરણો/ગણના.java
	sh 미리번역.sh --target linux --entry ગણના.ચલાવો_2 -o $@ ઉદાહરણો/ગણના.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
