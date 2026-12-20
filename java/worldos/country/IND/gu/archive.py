import બૂટ_ફાઇલ_સંગ્રહ

def cpio(entries, output):
    return બૂટ_ફાઇલ_સંગ્રહ.બૂટ_સંગ્રહ_લખો(entries, output)

def directory_entries(root):
    yield from બૂટ_ફાઇલ_સંગ્રહ.ડિરેક્ટરીની_નોંધો_વાંચો(root)
