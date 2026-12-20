#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int संचिका_उघडा(const char *संचिका_प्रविष्टी_नाव, int सेटिंग्ज_उघडा, ...);
int संचिका_तयार_करा(const char *संचिका_प्रविष्टी_नाव, mode_t अनुमती_परवानगी);
ssize_t संचिका_डेटा_वाचा(int संचिका_विवरणक, void *डेटा, size_t बाइट_संख्या);
ssize_t संचिका_डेटा_लिहा(int संचिका_विवरणक, const void *डेटा, size_t बाइट_संख्या);
int संचिका_मिटवा(int संचिका_विवरणक);
off_t शोधा_संचिका(int संचिका_विवरणक, off_t ऑफसेट_मूल्य, int प्रोजेक्ट_मूळ);
int प्रतिरूप_संचिका_विवरणक(int संचिका_विवरणक);
int प्रतिरूप_संचिका_विवरणक_येथे(int संचिका_विवरणक, int नवे_विवरणक);
int संचिका_प्रविष्टी_नाव_काढणे(const char *संचिका_प्रविष्टी_नाव);
int संचिका_लांबी_संच(int संचिका_विवरणक, off_t बाइट_संख्या);
int स्थिरकरा_फाईल_संग्रहण(int संचिका_विवरणक);
int संचिका_राज्य_वाचा(int संचिका_विवरणक, struct stat *राज्य_मूल्य);
int नियंत्रण_संचिका_विवरणक(int संचिका_विवरणक, int आदेश, ...);
#ifdef __cplusplus
}
#endif
#define केवळ_मूल्य_वाचा O_RDONLY
#define केवळ_मूल्य_लिहा O_WRONLY
#define वाचणे_लिहिणे O_RDWR
#define जर_अनुपस्थित_तयार_करा O_CREAT
#define नवे_संचिका_तयार_करा (O_CREAT | O_EXCL)
#define छाटूनरिकामेकरा_सामुग्री O_TRUNC
#define शेवटीजोडा_येथे_शेवट_करा O_APPEND
#define करा_नाही_प्रतीक्षा_करा O_NONBLOCK
#define पासून_आरंभ SEEK_SET
#define सध्याचे_मूळ SEEK_CUR
#define शेवट_करा_उगम SEEK_END
#define संचिका_राज्य stat
typedef size_t बाइट_संख्या_टाइप_करा;
typedef ssize_t आदानप्रदान_मोजमाप_टाइप_करा;
typedef off_t संचिका_ऑफसेट_टाइप_करा;
#endif
