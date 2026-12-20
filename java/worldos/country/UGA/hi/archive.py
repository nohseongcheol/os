import बूट_फ़ाइल_संग्रह

def cpio(entries, output):
    return बूट_फ़ाइल_संग्रह.बूट_संग्रह_लिखें(entries, output)

def directory_entries(root):
    yield from बूट_फ़ाइल_संग्रह.निर्देशिका_की_प्रविष्टियाँ_पढ़ें(root)
