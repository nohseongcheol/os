import أرشيف_ملفات_الإقلاع

def cpio(entries, output):
    return أرشيف_ملفات_الإقلاع.كتابة_أرشيف_الإقلاع(entries, output)

def directory_entries(root):
    yield from أرشيف_ملفات_الإقلاع.سرد_مدخلات_الدليل(root)
