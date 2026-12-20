import αρχείο_εκκίνησης

def cpio(entries, output):
    return αρχείο_εκκίνησης.εγγραφή_αρχείου_εκκίνησης(entries, output)

def directory_entries(root):
    yield from αρχείο_εκκίνησης.απαρίθμηση_καταχωρίσεων_καταλόγου(root)
