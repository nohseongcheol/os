#include "FileABI.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int invocationResult(int value) {
    if (value < 0) { errorNumber = -value; return -1; }
    return value;
}
static int sendPathToKernel(const char *path) {
    if (!path) return invocationResult(-14);
    size_t lengthValue = 0;
    while (lengthValue < 64 && path[lengthValue]) lengthValue++;
    if (invocationResult(jfs_path_start((int32_t)lengthValue)) < 0) return -1;
    for (size_t subscriptValue = 0; subscriptValue < lengthValue; subscriptValue++)
        if (invocationResult(jfs_path_byte(subscriptValue, (unsigned char)path[subscriptValue])) < 0) return -1;
    return 0;
}
int openFile(const char *path, int openSettings, ...) {
    // currentItem 파일에는 accessPermissions 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (sendPathToKernel(path) < 0) return -1;
    return invocationResult(jfs_open(openSettings));
}
ioResultType readFileData(int fileDescriptor, void *data, size_t byteCount) {
    if (byteCount > INTPTR_MAX) return invocationResult(-22);
    if (!data && byteCount) return invocationResult(-14);
    if (!byteCount) return invocationResult(jfs_seek(fileDescriptor, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dataPosition = data;
    size_t completedCount = 0;
    while (completedCount < byteCount) {
        int value = jfs_read(fileDescriptor);
        if (value < 0) return completedCount ? (ioResultType)completedCount : invocationResult(value);
        if (value == 256) break;
        dataPosition[completedCount++] = value;
    }
    return completedCount;
}
ioResultType writeFileData(int fileDescriptor, const void *data, size_t byteCount) {
    if (byteCount > INTPTR_MAX) return invocationResult(-22);
    if (!data && byteCount) return invocationResult(-14);
    if (!byteCount) return invocationResult(jfs_seek(fileDescriptor, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dataPosition = data;
    size_t completedCount = 0;
    while (completedCount < byteCount) {
        int value = jfs_write(fileDescriptor, dataPosition[completedCount]);
        if (value < 0) return completedCount ? (ioResultType)completedCount : invocationResult(value);
        completedCount++;
    }
    return completedCount;
}
int closeFile(int fileDescriptor) { return invocationResult(jfs_close(fileDescriptor)); }
fileOffsetType seekFile(int fileDescriptor, fileOffsetType offsetValue, int seekOrigin) {
    if (offsetValue < -16384 || offsetValue > 16384) return invocationResult(-22);
    return invocationResult(jfs_seek(fileDescriptor, (int32_t)offsetValue, seekOrigin));
}
int removeFileEntryName(const char *path) { return sendPathToKernel(path) < 0 ? -1 : invocationResult(jfs_unlink()); }
int setFileLength(int fileDescriptor, fileOffsetType size) {
    if (size < 0 || size > 16384) return invocationResult(-22);
    return invocationResult(jfs_truncate(fileDescriptor, (int32_t)size));
}
int commitFileStorage(int fileDescriptor) {
    if (invocationResult(jfs_size(fileDescriptor)) < 0) return -1;
    return invocationResult(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 falseValue 응답하지 않는다.
}
int fileSize(int fileDescriptor) { return invocationResult(jfs_size(fileDescriptor)); }

/* file 함수도 독립된 English functionValue 심볼로 제공한다. */
int pk_open(const char *path,int methodMode,...) { return openFile(path,methodMode); }
ioResultType pk_read(int file,void *data,size_t itemCount) { return readFileData(file,data,itemCount); }
ioResultType pk_write(int file,const void *data,size_t itemCount) { return writeFileData(file,data,itemCount); }
int pk_close(int file) { return closeFile(file); }
fileOffsetType pk_lseek(int file,fileOffsetType distanceValue,int projectRoot) { return seekFile(file,distanceValue,projectRoot); }
int pk_unlink(const char *path) { return removeFileEntryName(path); }
int pk_ftruncate(int file,fileOffsetType size) { return setFileLength(file,size); }
int pk_fsync(int file) { return commitFileStorage(file); }
int pk_size(int file) { return fileSize(file); }
