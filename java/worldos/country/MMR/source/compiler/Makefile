PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/တွက်ချက်မှု

build/တွက်ချက်မှု: ကြိုတင်ပြုစု.sh $(wildcard Javaကိရိယာ/*) လည်ပတ်ဝန်းကျင်ထောက်ပံ့မှု.s Linuxလုပ်ငန်းဝင်ပေါက်.s ဥပမာ/တွက်ချက်မှု.java
	sh ကြိုတင်ပြုစု.sh --target linux --entry တွက်ချက်မှု.လုပ်ဆောင် -o $@ ဥပမာ/တွက်ချက်မှု.java

test: all
	$(PYTHON) -m unittest discover -s စမ်းသပ်မှု -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
