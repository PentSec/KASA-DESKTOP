package io.netty.channel.epoll;

import io.netty.channel.unix.Buffer;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
final class EpollEventArray {
    private int length;
    private ByteBuffer memory;
    private long memoryAddress;
    private static final int EPOLL_EVENT_SIZE = Native.sizeofEpollEvent();
    private static final int EPOLL_DATA_OFFSET = Native.offsetofEpollData();

    EpollEventArray(int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException("length must be >= 1 but was " + i11);
        }
        this.length = i11;
        ByteBuffer byteBufferAllocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i11));
        this.memory = byteBufferAllocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(byteBufferAllocateDirectWithNativeOrder);
    }

    private static int calculateBufferCapacity(int i11) {
        return i11 * EPOLL_EVENT_SIZE;
    }

    private int getInt(int i11, int i12) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getInt(this.memoryAddress + ((long) (i11 * EPOLL_EVENT_SIZE)) + ((long) i12)) : this.memory.getInt((i11 * EPOLL_EVENT_SIZE) + i12);
    }

    int events(int i11) {
        return getInt(i11, 0);
    }

    int fd(int i11) {
        return getInt(i11, EPOLL_DATA_OFFSET);
    }

    void free() {
        Buffer.free(this.memory);
        this.memoryAddress = 0L;
    }

    void increase() {
        int i11 = this.length << 1;
        this.length = i11;
        ByteBuffer byteBufferAllocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i11));
        Buffer.free(this.memory);
        this.memory = byteBufferAllocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(byteBufferAllocateDirectWithNativeOrder);
    }

    int length() {
        return this.length;
    }

    long memoryAddress() {
        return this.memoryAddress;
    }
}
