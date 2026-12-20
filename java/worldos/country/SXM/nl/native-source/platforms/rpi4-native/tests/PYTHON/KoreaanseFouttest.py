from Nederlands import systeemfout, OpnieuwProberenFout, open_datagram, ontvangen_datagram, Sluiten_net, leesBestand, tekstuitvoer

eindpunt = open_datagram(0)
try:
    try:
        ontvangen_datagram(eindpunt)
        raise AssertionError("비어 있는 datagram 대기에서 예외가 필요합니다.")
    except systeemfout as fout:
        assert fout.INDEX == OpnieuwProberenFout
        assert fout.Beschrijving == "besturingssysteem 작업에 실패했습니다."
        tekstuitvoer("Nederlands datagram uitzondering bevestigen")
finally:
    Sluiten_net(eindpunt)
try:
    leesBestand("/없는파일")
except systeemfout as fout:
    assert fout.INDEX == 2
    tekstuitvoer("Nederlands bestand uitzondering bevestigen")
else:
    raise AssertionError("bestand 없음 예외가 필요합니다.")
