from Nederlands import tekstuitvoer, schrijven_Bestand, leesBestand, coderen_sms, decodeerTekst
gegevens = "PYTHON bestand: Nederlands 😀\n"
schrijven_Bestand("python.txt", coderen_sms(gegevens))
leesTekstwaarde = decodeerTekst(leesBestand("python.txt"))
assert leesTekstwaarde == gegevens
tekstuitvoer(leesTekstwaarde, einde="")
