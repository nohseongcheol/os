import بایگانی_پرونده_های_راه_اندازی

def cpio(entries, output):
    return بایگانی_پرونده_های_راه_اندازی.نوشتن_بایگانی_راه_اندازی(entries, output)

def directory_entries(root):
    yield from بایگانی_پرونده_های_راه_اندازی.پیمایش_مدخل_های_پوشه(root)
