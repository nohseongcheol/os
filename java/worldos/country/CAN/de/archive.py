import Startarchiv

def cpio(entries, output):
    return Startarchiv.StartarchivSchreiben(entries, output)

def directory_entries(root):
    yield from Startarchiv.VerzeichniseinträgeAufzählen(root)
