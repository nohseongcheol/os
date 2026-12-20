PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/Вычисление

build/Вычисление: скомпилироватьЗаранее.sh $(wildcard СредстваJava/*) ПоддержкаВыполнения.s ТочкаВходаПроцессаLinux.s Примеры/Вычисление.java
	sh скомпилироватьЗаранее.sh --target linux --entry Вычисление.запустить -o $@ Примеры/Вычисление.java

test: all
	$(PYTHON) -m unittest discover -s испытания -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
