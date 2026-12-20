#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int संचारटोक_तयार_करा(int पत्ता_योजना, int संचारजाळे_प्रकार, int काम_संख्या);
int बाइंड_करा_पत्ता(int संचिका_विवरणक, const struct sockaddr *पत्ता, socklen_t पत्ता_लांबी);
ssize_t स्वतंत्रसंदेश_डेटा_पाठवा(int संचिका_विवरणक, const void *डेटा, size_t बाइट_संख्या, int संयोजना,
               const struct sockaddr *पत्ता, socklen_t पत्ता_लांबी);
ssize_t स्वतंत्रसंदेश_डेटा_स्वीकारा(int संचिका_विवरणक, void *डेटा, size_t बाइट_संख्या, int संयोजना,
                 struct sockaddr *पत्ता, socklen_t *पत्ता_लांबी);
int संचारद्वार_पत्ता_वाचा(int संचिका_विवरणक, struct sockaddr *पत्ता, socklen_t *पत्ता_लांबी);
int बदल_करा_संचारजाळे_सेटिंग्ज(int संचिका_विवरणक, int थर_मूल्य, int सेटिंग्ज_नाव, const void *मूल्य, socklen_t मूल्य_लांबी);
int संचारजाळे_पत्ता_पार्स_करा(int पत्ता_योजना, const char *स्ट्रींग_मूल्य, void *पत्ता);
const char *स्वरूप_संचारजाळे_पत्ता(int पत्ता_योजना, const void *पत्ता, char *स्ट्रींग_मूल्य, socklen_t धारणक्षमता_मूल्य);
uint16_t संचारजाळे_लघु(uint16_t मूल्य);
uint32_t संचारजाळे_पूर्णांक(uint32_t मूल्य);
uint16_t मोबाइल_क्रम_लघु(uint16_t मूल्य);
uint32_t मोबाइल_क्रम_पूर्णांक(uint32_t मूल्य);
#ifdef __cplusplus
}
#endif
#endif
