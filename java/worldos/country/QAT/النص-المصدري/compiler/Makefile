PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/عملية_الحساب

build/عملية_الحساب: الترجمة_المسبقة.sh $(wildcard أدواتجافا/*) دعمتشغيل.s نقطة_دخول_عملية_لينكس.s مِثَال/عملية_الحساب.java
	sh الترجمة_المسبقة.sh --target linux --entry عملية_الحساب.تشغيل -o $@ مِثَال/عملية_الحساب.java

test: all
	$(PYTHON) -m unittest discover -s اختبارات -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
