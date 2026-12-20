JavaCompiler ?= javac
JavaStarter ?= java
verouderd_bron_Files := $(shell find verouderd_bron -type f -name '*.java' | sort)
les_uitvoer_map := resultaat/les_WAARDE
voltooiingsmarkering := $(les_uitvoer_map)/.isVoltooid

.PHONY: bouwAlles Controles host controleerHangul Verscherpt_build build_kopie

bouwAlles: Controles

$(voltooiingsmarkering): $(verouderd_bron_Files)
	mkdir -p $(les_uitvoer_map)
	$(JavaCompiler) -encoding UTF-8 -Xlint:all -Werror -d $(les_uitvoer_map) $(verouderd_bron_Files)
	touch $(voltooiingsmarkering)

controleerHangul:
	@sh hulpmiddelen/controleerHangulNamen.sh

Controles: controleerHangul $(voltooiingsmarkering)
	$(JavaStarter) -ea -cp $(les_uitvoer_map) Caribisch_Nederland.JBesOS.tests.testAlles

host: Controles
	$(JavaStarter) -cp $(les_uitvoer_map) Caribisch_Nederland.JBesOS.host.host_bootstrap

# 별도 os/의 제한형 Java 네이티브 커널을 빌드한다.
# 기존 verouderd_bron/의 object_WAARDE grondslag 관리 kernel_WAARDE 전체를 AOT 변환하는 대상은 아니다.
build_kopie:
	$(MAKE) -C os iso

Verscherpt_build:
	rm -rf resultaat
