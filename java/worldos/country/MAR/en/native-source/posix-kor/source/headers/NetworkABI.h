#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int createEndpoint(int addressScheme, int networkKind, int contractNumber);
int bindAddress(int fileDescriptor, const struct sockaddr *address, socklen_t addressLength);
ssize_t sendDatagramData(int fileDescriptor, const void *data, size_t byteCount, int settings,
               const struct sockaddr *address, socklen_t addressLength);
ssize_t receiveDatagramData(int fileDescriptor, void *data, size_t byteCount, int settings,
                 struct sockaddr *address, socklen_t *addressLength);
int readSocketAddress(int fileDescriptor, struct sockaddr *address, socklen_t *addressLength);
int changeNetworkSettings(int fileDescriptor, int layerValue, int settingsName, const void *value, socklen_t valueLength);
int parseNetworkAddress(int addressScheme, const char *stringValue, void *address);
const char *formatNetworkAddress(int addressScheme, const void *address, char *stringValue, socklen_t capacityValue);
uint16_t networkShort(uint16_t value);
uint32_t networkInteger(uint32_t value);
uint16_t deviceOrderShort(uint16_t value);
uint32_t deviceOrderInteger(uint32_t value);
#ifdef __cplusplus
}
#endif
#endif
