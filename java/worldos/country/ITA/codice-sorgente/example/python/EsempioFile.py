from Italiano import uscitaTesto, scrivere_File, leggiFile, codificare_SMS, decodificaTesto
dati = "PYTHON file: Italiano 😀\n"
scrivere_File("python.txt", codificare_SMS(dati))
testoLetto = decodificaTesto(leggiFile("python.txt"))
assert testoLetto == dati
uscitaTesto(testoLetto, estremoFinale="")
