PYTHON ?= python3
CC := gcc
AR ?= ar
AS ?= as
LD ?= ld
قائمة_المصادر := $(shell rg --files مصدر)
أسماء_التطبيقات_البرمجية := ملف_إدخال_إخراج مأخذ_التوصيل_المشارك بايت_سلسلة مستخدم_يدخل
عنصر_ملف_قائمة := $(addprefix build/,$(addsuffix .o,$(أسماء_التطبيقات_البرمجية))) build/نظام_تشغيل_المكالمات.o
أسماء_الاختبارات := اختبار_واجهة_الملفات_الثنائية مخطط_بيانات_يختبر إدخال_قياسي_يختبر اختبار_حفظ_الملف
قائمة_الاخبارات := $(addprefix build/,$(addsuffix .elf,$(أسماء_الاختبارات)))
CFLAGS := -m32 -std=c11 -O2 -ffreestanding -fno-builtin -fno-pie -fno-pic -fno-stack-protector -fno-asynchronous-unwind-tables -fextended-identifiers -nostdinc -Wall -Wextra -Werror -Ibuild/مصدر/تصريحات
.PHONY: all test test-tools
all: build/libposix-kor.a $(قائمة_الاخبارات)
build/변환완료: $(قائمة_المصادر) أدوات/معرف_تحويل.py
	mkdir -p build
	$(PYTHON) أدوات/معرف_تحويل.py مصدر build/مصدر
	touch $@
build/%.o: build/변환완료
	$(CC) $(CFLAGS) -c build/مصدر/التنفيذ_البرمجي/$*.c -o $@
build/نظام_تشغيل_المكالمات.o: جهاز/نظام_تشغيل_المكالمات.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/بدء_مستخدم_تطبيق.o: جهاز/بدء_مستخدم_تطبيق.s
	mkdir -p build
	$(AS) --32 -o $@ $<
build/libposix-kor.a: $(عنصر_ملف_قائمة)
	$(AR) rcs $@ $^
build/%.elf: build/변환완료 build/بدء_مستخدم_تطبيق.o build/libposix-kor.a ../compiler/مستخدم_ربط_تخطيط.ld
	$(CC) $(CFLAGS) -c build/مصدر/اختبارات/$*.c -o build/$*.o
	$(LD) -m elf_i386 -T ../compiler/مستخدم_ربط_تخطيط.ld -o $@ build/بدء_مستخدم_تطبيق.o build/$*.o build/libposix-kor.a
test:
	$(MAKE) -C ../os test-posix
test-tools:
	$(PYTHON) أدوات/تحويل_يختبر.py

.PHONY: clean
clean:
	rm -rf -- build
