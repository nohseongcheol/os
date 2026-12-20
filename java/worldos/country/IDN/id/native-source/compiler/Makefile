PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/hisab

build/hisab: 미리번역.sh $(wildcard 자바도구/*) runtime_bahasa_umum_dukung.s TitikMasukProsesLinux.s misal/hisab.java
	sh 미리번역.sh --target linux --entry hisab.jalankan -o $@ misal/hisab.java

test: all
	$(PYTHON) -m unittest discover -s pengujian -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
