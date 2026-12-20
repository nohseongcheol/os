// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class برنامج_التحية {
    public static int تشغيل() {
        فضاء_المستخدم.كتابة("Hello from a separate Java ELF!\n");
        فضاء_المستخدم.كتابة(فضاء_المستخدم.إذن_التنفيذ() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int فهرس = 0; فهرس < فضاء_المستخدم.عدد_الوسائط(); فهرس++) {
            فضاء_المستخدم.كتابة("arg: "); فضاء_المستخدم.كتابة(فضاء_المستخدم.وسائط(فهرس)); فضاء_المستخدم.كتابة("\n");
        }
        return فضاء_المستخدم.إذن_التنفيذ() == 3 ? 0 : 1;
    }
}
