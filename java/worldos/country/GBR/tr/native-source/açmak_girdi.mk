JavaDerleyicisi ?= javac
javaBaşlatıcısı ?= java
eski_kaynak_Dosyalar := $(shell find eski_kaynak -type f -name '*.java' | sort)
Sınıf_çıktı_dizin := sonuç/Sınıf_değer
tamamlanmaİşareti := $(Sınıf_çıktı_dizin)/.tamamMı

.PHONY: tümünüDerle Denetimler konak hangılıDenetle TEMİZ_BLD BLD_RESİM

tümünüDerle: Denetimler

$(tamamlanmaİşareti): $(eski_kaynak_Dosyalar)
	mkdir -p $(Sınıf_çıktı_dizin)
	$(JavaDerleyicisi) -encoding UTF-8 -Xlint:all -Werror -d $(Sınıf_çıktı_dizin) $(eski_kaynak_Dosyalar)
	touch $(tamamlanmaİşareti)

hangılıDenetle:
	@sh araçlar/hangılAdlarınıDenetle.sh

Denetimler: hangılıDenetle $(tamamlanmaİşareti)
	$(javaBaşlatıcısı) -ea -cp $(Sınıf_çıktı_dizin) Birleşik_Krallık.JGbrOS.sınamalar.tümünüSına

konak: Denetimler
	$(javaBaşlatıcısı) -cp $(Sınıf_çıktı_dizin) Birleşik_Krallık.JGbrOS.konak.konak_IPL

# 별도 os/의 제한형 Java 네이티브 커널을 빌드한다.
# 기존 eski_kaynak/의 nesne_değer temel 관리 çekirdek_değer 전체를 AOT 변환하는 대상은 아니다.
BLD_RESİM:
	$(MAKE) -C os iso

TEMİZ_BLD:
	rm -rf sonuç
