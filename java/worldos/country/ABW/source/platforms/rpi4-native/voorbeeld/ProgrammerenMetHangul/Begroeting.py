import Nederlands

def begroet(Naam):
    begroeting = "안녕하세요 " + Naam
    Nederlands.schrijven_Bestand("Begroeting.txt", begroeting)
    Nederlands.tekstuitvoer(Nederlands.decodeerTekst(Nederlands.leesBestand("Begroeting.txt")))

begroet("누리")
