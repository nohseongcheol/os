/* မြန်မာ မူရင်းကုဒ်အပင်ဖွဲ့စည်းပုံ 이름과 기존 စက် ချိတ်ဆက် သဘောတူစည်းမျဉ်းတန်ဖိုး. 자동 ထုတ်လုပ်: အမည်ပေးခြင်း/Cအမည်များ.json */
#ifndef ကိုယ်ပိုင်စက်ချိတ်အမည်များခေါင်းစီး
#define ကိုယ်ပိုင်စက်ချိတ်အမည်များခေါင်းစီး

#pragma redefine_extname ပတ်ဝန်းကျင်အဓိပ္ပာယ်အလှည့်ပြောင်း context_switch

#pragma redefine_extname Javaအချက် java_entry
#pragma redefine_extname Javaအလုပ် java_task

#pragma redefine_extname 자바파일항목바이트 jfs_entry_byte
#pragma redefine_extname 자바파일항목개수 jfs_entry_count
#pragma redefine_extname 자바파일항목길이 jfs_entry_length
#pragma redefine_extname 자바파일항목크기 jfs_entry_size

#pragma redefine_extname Javaလမ်းကြောင်းစတင် jfs_path_start
#pragma redefine_extname Javaလမ်းကြောင်းဘိုက် jfs_path_byte
#pragma redefine_extname Javaဖန်တီးဖိုင်တွဲ jfs_mkdir
#pragma redefine_extname Javaဖယ်ရှားဖိုင်တွဲ jfs_rmdir
#pragma redefine_extname Javaအချက်အမျိုးအစား jfs_kind

#pragma redefine_extname 되돌림전문주소 jloopnet_address
#pragma redefine_extname 되돌림전문묶기 jloopnet_bind
#pragma redefine_extname 되돌림전문닫기 jloopnet_close
#pragma redefine_extname 되돌림전문상대 jloopnet_peer
#pragma redefine_extname 되돌림전문접속번호 jloopnet_port
#pragma redefine_extname 되돌림전문받기 jloopnet_recv
#pragma redefine_extname 되돌림전문보내기 jloopnet_send
#pragma redefine_extname 되돌림전문만들기 jloopnet_socket
#pragma redefine_extname 되돌림흐름연결받기 jloopstream_accept
#pragma redefine_extname 되돌림흐름묶기 jloopstream_bind
#pragma redefine_extname 되돌림흐름닫기 jloopstream_close
#pragma redefine_extname 되돌림흐름연결 jloopstream_connect
#pragma redefine_extname 되돌림흐름만들기 jloopstream_create
#pragma redefine_extname 되돌림흐름듣기 jloopstream_listen
#pragma redefine_extname 되돌림흐름상대 jloopstream_peer
#pragma redefine_extname 되돌림흐름접속번호 jloopstream_port
#pragma redefine_extname 되돌림흐름읽기 jloopstream_read
#pragma redefine_extname 되돌림흐름쓰기 jloopstream_write

#pragma redefine_extname 자바전문얻기 jnet_get

#pragma redefine_extname 자바전문넣기 jnet_put

#pragma redefine_extname 자바셸입력 jshell_input
#pragma redefine_extname 자바셸대화형 jshell_interactive
#pragma redefine_extname 자바셸출력 jshell_output

#pragma redefine_extname အဆုံးသုံးစက်စာလုံးပုံစံ terminal_font

#pragma redefine_extname အသုံးပြုသူအဆင့်ဝင်ပေါက် user_enter

#pragma redefine_extname 사용자실수보관 user_fp_save
#pragma redefine_extname 사용자재개 user_resume
#pragma redefine_extname သုံးစွဲသူပြန်ပေး user_return

#pragma redefine_extname ကြိုတင်ဘာသာပြန်မှတ်ဉာဏ်ရှာကြည့် aot_heap_info
#pragma redefine_extname ထပ်ဆင့်အစုထိပ် __stack_top

#pragma redefine_extname 자바그림준비 jdraw_prepare
#pragma redefine_extname 자바그림마침 jdraw_end
#pragma redefine_extname 자바사각그림 jdraw_rectangle
#pragma redefine_extname 자바포인터 jdraw_pointer
#pragma redefine_extname 자바그림너비 jdraw_width
#pragma redefine_extname 자바그림높이 jdraw_height
#pragma redefine_extname 자바그림기록아래 jdraw_count_low
#pragma redefine_extname 자바그림기록위 jdraw_count_high
#pragma redefine_extname 자바그림범위 jdraw_clip
#pragma redefine_extname 자바그림범위값 jdraw_clip_value
#pragma redefine_extname 자바그림시작 jdraw_begin
#pragma redefine_extname 자바그림화소 jdraw_pixel
#endif
