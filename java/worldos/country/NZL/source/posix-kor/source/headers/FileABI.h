#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int openFile(const char *fileEntryName, int openSettings, ...);
int createFile(const char *fileEntryName, mode_t grantPermission);
ssize_t readFileData(int fileDescriptor, void *data, size_t byteCount);
ssize_t writeFileData(int fileDescriptor, const void *data, size_t byteCount);
int closeFile(int fileDescriptor);
off_t seekFile(int fileDescriptor, off_t offsetValue, int projectRoot);
int duplicateFileDescriptor(int fileDescriptor);
int duplicateFileDescriptorAt(int fileDescriptor, int newDescriptor);
int removeFileEntryName(const char *fileEntryName);
int setFileLength(int fileDescriptor, off_t byteCount);
int commitFileStorage(int fileDescriptor);
int readFileStatus(int fileDescriptor, struct stat *stateValue);
int controlFileDescriptor(int fileDescriptor, int command, ...);
#ifdef __cplusplus
}
#endif
#define readOnlyValue O_RDONLY
#define writeOnlyValue O_WRONLY
#define ReadWrite O_RDWR
#define CreateIfMissing O_CREAT
#define createNewFile (O_CREAT | O_EXCL)
#define TruncateContents O_TRUNC
#define appendAtEnd O_APPEND
#define doNotWait O_NONBLOCK
#define FromBeginning SEEK_SET
#define currentRoot SEEK_CUR
#define endOrigin SEEK_END
#define fileStatus stat
typedef size_t byteCountType;
typedef ssize_t ioResultType;
typedef off_t fileOffsetType;
#endif
