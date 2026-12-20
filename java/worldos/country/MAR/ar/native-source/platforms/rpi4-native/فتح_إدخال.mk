PYTHON ?= python3
RESOLUTION ?= 640x480
ARGS ?=
.PHONY: all build run test test-compiler test-jvm test-shell test-desktop test-windows test-swing test-stream test-coding test-ftp test-elf test-examples network desktop image sdk
all: build
.PHONY: remote test-remote test-passwords بعيد_يتصل
remote: build
	$(PYTHON) أدوات/ينفذ_أمر.py --remote --resolution $(RESOLUTION) $(ARGS)
بعيد_يتصل: remote
test-remote: build
	$(PYTHON) أدوات/اتصال_بعيد_يختبر.py
test-passwords: build
	$(PYTHON) أدوات/اختبار_طول_كلمة_المرور.py
.PHONY: test-genet
test-genet:
	mkdir -p build
	clang -std=c11 -Wall -Wextra -Werror -idirafter شبكة_رمز -I vendor/lwip/src/include اختبارات/سلكي_شبكة_يختبر.c -o build/genet-mock-test
	build/genet-mock-test
build:
	$(PYTHON) أدوات/بنية_نظام.py
.PHONY: cosl-check cosl-dist test-relink
cosl-check:
	$(PYTHON) أدوات/توزيع_COSL.py check
cosl-dist: build
	$(PYTHON) أدوات/فتح_صورة.py --resolution $(RESOLUTION)
test-relink:
	$(PYTHON) أدوات/توزيع_COSL.py bundle
	$(PYTHON) أدوات/اختبار_إعادة_الوصل.py
desktop: build
	$(PYTHON) أدوات/ينفذ_أمر.py --desktop --resolution $(RESOLUTION) $(ARGS)
test-shell: build
	$(PYTHON) أدوات/اختبار_الصدفة.py
test-windows: build
	$(PYTHON) أدوات/اختبار_النوافذ.py
test-swing: build
	$(PYTHON) أدوات/اختبار_واجهة_Swing.py
test-stream: build
	$(PYTHON) أدوات/يختبر_بث.py
test-ftp: build
	$(PYTHON) أدوات/يختبر_بروتوكول_نقل_الملفات.py
test-elf: build
	$(PYTHON) أدوات/اختبار_ELF.py
test-examples: build
	$(PYTHON) أدوات/اختبار_الأمثلة.py
network: build
	$(PYTHON) أدوات/ينفذ_أمر.py --network --resolution $(RESOLUTION) $(ARGS)
test-coding: build
	$(PYTHON) أدوات/اختبار_البرمجة.py
test-desktop: build
	$(PYTHON) أدوات/يختبر_سطح_مكتب.py
run: build
	$(PYTHON) أدوات/ينفذ_أمر.py --resolution $(RESOLUTION) $(ARGS)
test-compiler:
	$(PYTHON) ../../compiler/test_arm64.py
test-jvm: build
	$(PYTHON) أدوات/يختبر_جهاز_Java_ظاهري.py
test: build test-compiler
	$(PYTHON) أدوات/اختبار_إدخال_هانغل.py
	$(PYTHON) أدوات/اختبار_الصدفة.py
	$(PYTHON) أدوات/يختبر_سطح_مكتب.py
	$(PYTHON) أدوات/اختبار_النوافذ.py
	$(PYTHON) أدوات/اختبار_واجهة_Swing.py
	$(PYTHON) أدوات/يختبر_بث.py
	$(PYTHON) أدوات/اختبار_البرمجة.py
	$(PYTHON) أدوات/يختبر_جهاز_Java_ظاهري.py
	$(PYTHON) أدوات/اختبار_الإقلاع.py
	$(PYTHON) أدوات/يختبر_يُجمع.py
	$(PYTHON) أدوات/دقة_يختبر.py
	$(PYTHON) أدوات/اختبار_تغيير_حجم_النافذة.py
image: build
	$(PYTHON) أدوات/فتح_صورة.py --resolution $(RESOLUTION)
	$(PYTHON) أدوات/تصدير_عدة_تطوير_البرامج.py
sdk: build
	$(PYTHON) أدوات/تصدير_عدة_تطوير_البرامج.py

.PHONY: بناء_الكل بنية_نظام ينفذ_أمر اختبارات الاتصالات سطح_مكتب_عرض صورة_قيمة أداة_التطوير
بناء_الكل: all
بنية_نظام: build
ينفذ_أمر: run
اختبارات: test
الاتصالات: network
سطح_مكتب_عرض: desktop
صورة_قيمة: image
أداة_التطوير: sdk

.PHONY: test-boot test-remmina test-naming
test-boot: build
	$(PYTHON) أدوات/اختبار_الإقلاع.py
test-remmina: build
	$(PYTHON) أدوات/اختبار_Remmina.py
test-naming:
	$(PYTHON) أدوات/فحص_الأسماء.py --الرمز_البريدي_لغة
	$(PYTHON) أدوات/فحص_الاستدعاءات_المباشرة.py
	$(PYTHON) أدوات/مصدر_تقييم.py

.PHONY: test-pip
test-pip: build
	$(PYTHON) أدوات/يختبر_يُجمع.py

.PHONY: test-resolution
test-resolution: build
	$(PYTHON) أدوات/دقة_يختبر.py

.PHONY: test-resize
test-resize: build
	$(PYTHON) أدوات/اختبار_تغيير_حجم_النافذة.py

.PHONY: test-redraw
test-redraw: build
	$(PYTHON) أدوات/اختبار_تحديث_الشاشة.py

.PHONY: test-system
test-system: build
	$(PYTHON) أدوات/يختبر_نظام_أدوات.py

.PHONY: test-layers
test-layers: build
	$(PYTHON) أدوات/فحوص_التشغيل.py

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
