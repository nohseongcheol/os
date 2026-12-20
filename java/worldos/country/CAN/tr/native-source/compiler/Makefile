PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/hesap

build/hesap: öncedenDerleme.sh $(wildcard JavaAraçları/*) CLR_Destek.s LinuxSüreçGirişi.s örnek/hesap.java
	sh öncedenDerleme.sh --target linux --entry hesap.çalıştır -o $@ örnek/hesap.java

test: all
	$(PYTHON) -m unittest discover -s sınamalar -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
