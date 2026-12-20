/* A real Linux AArch64 static ELF example. No jkoros headers or ABI note. */
static long استدعاء(long فهرس, long المعامل_الأول, long المعامل_الثاني, long المعامل_الثالث, long المعامل_الرابع) {
    register long سجل_صفر __asm__("x0")=المعامل_الأول, المسجل_الأول __asm__("x1")=المعامل_الثاني;
    register long المسجل_الثاني __asm__("x2")=المعامل_الثالث, المسجل_الثالث __asm__("x3")=المعامل_الرابع;
    register long المسجل_الثامن __asm__("x8")=فهرس;
    __asm__ volatile("svc #0" : "+r"(سجل_صفر) : "r"(المسجل_الأول),"r"(المسجل_الثاني),"r"(المسجل_الثالث),"r"(المسجل_الثامن) : "memory","cc");
    return سجل_صفر;
}
static int الطُّول(const char *نص) { int رقم=0;while(نص[رقم])رقم++;return رقم; }
static int مخرجات(const char *نص) { int رقم=الطُّول(نص);return استدعاء(64,1,(long)نص,رقم,0)==رقم; }
int main(int عدد_وسائط_الاستدعاء,char **وسائط) {
    if(عدد_وسائط_الاستدعاء!=2 || !وسائط[0] || !وسائط[1] || وسائط[2])return 2;
    /* Linux syscall 6 is not jkoros's exit syscall. */
    long غير_مدعوم=استدعاء(6,99,0,0,0);
    if(غير_مدعوم!=-38 && غير_مدعوم!=-14)return 3; /* Linux: EFAULT; subset: ENOSYS */
    if(استدعاء(64,1,0x80000,1,0)!=-14)return 4;
    const char محتوى_قيمة[]="LINUX ELF FILE IO\n";
    long التوثيق=استدعاء(56,-100,(long)"linux.txt",578,0600);
    if(التوثيق<0)return 5;
    if(استدعاء(64,التوثيق,(long)محتوى_قيمة,sizeof(محتوى_قيمة)-1,0)!=sizeof(محتوى_قيمة)-1)return 6;
    if(استدعاء(62,التوثيق,0,0,0)!=0)return 7;
    char يقرأ_نص_قيمة[sizeof(محتوى_قيمة)]={0};
    if(استدعاء(63,التوثيق,(long)يقرأ_نص_قيمة,sizeof(محتوى_قيمة)-1,0)!=sizeof(محتوى_قيمة)-1)return 8;
    for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<sizeof(محتوى_قيمة);الفهرس_الترتيبي++)if(محتوى_قيمة[الفهرس_الترتيبي]!=يقرأ_نص_قيمة[الفهرس_الترتيبي])return 9;
    if(استدعاء(57,التوثيق,0,0,0))return 10;
    long قيمة_الوقت[2];if(استدعاء(113,1,(long)قيمة_الوقت,0,0) || قيمة_الوقت[1]<0 || قيمة_الوقت[1]>=1000000000)return 11;
    if(!مخرجات("LINUX ARM64 ELF PASS\n") || !مخرجات(وسائط[1]) || !مخرجات("\n"))return 12;
    return 0;
}
