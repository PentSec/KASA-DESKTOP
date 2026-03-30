package io.netty.channel.kqueue;

import io.netty.channel.unix.Buffer;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
final class KQueueEventArray {
    private int capacity;
    private ByteBuffer memory;
    private long memoryAddress;
    private int size;
    private static final int KQUEUE_EVENT_SIZE = Native.sizeofKEvent();
    private static final int KQUEUE_IDENT_OFFSET = Native.offsetofKEventIdent();
    private static final int KQUEUE_FILTER_OFFSET = Native.offsetofKEventFilter();
    private static final int KQUEUE_FFLAGS_OFFSET = Native.offsetofKEventFFlags();
    private static final int KQUEUE_FLAGS_OFFSET = Native.offsetofKEventFlags();
    private static final int KQUEUE_DATA_OFFSET = Native.offsetofKeventData();

    KQueueEventArray(int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1 but was " + i11);
        }
        ByteBuffer byteBufferAllocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i11));
        this.memory = byteBufferAllocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(byteBufferAllocateDirectWithNativeOrder);
        this.capacity = i11;
    }

    private static int calculateBufferCapacity(int i11) {
        return i11 * KQUEUE_EVENT_SIZE;
    }

    private static native void evSet(long j11, int i11, short s11, short s12, int i12);

    private static int getKEventOffset(int i11) {
        return i11 * KQUEUE_EVENT_SIZE;
    }

    private long getKEventOffsetAddress(int i11) {
        return ((long) getKEventOffset(i11)) + this.memoryAddress;
    }

    private short getShort(int i11, int i12) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getShort(getKEventOffsetAddress(i11) + ((long) i12)) : this.memory.getShort(getKEventOffset(i11) + i12);
    }

    private void reallocIfNeeded() {
        if (this.size == this.capacity) {
            realloc(true);
        }
    }

    int capacity() {
        return this.capacity;
    }

    void clear() {
        this.size = 0;
    }

    long data(int i11) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getLong(getKEventOffsetAddress(i11) + ((long) KQUEUE_DATA_OFFSET)) : this.memory.getLong(getKEventOffset(i11) + KQUEUE_DATA_OFFSET);
    }

    void evSet(AbstractKQueueChannel abstractKQueueChannel, short s11, short s12, int i11) {
        reallocIfNeeded();
        int i12 = this.size;
        this.size = i12 + 1;
        evSet(((long) getKEventOffset(i12)) + this.memoryAddress, abstractKQueueChannel.socket.intValue(), s11, s12, i11);
    }

    int fd(int i11) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.getInt(getKEventOffsetAddress(i11) + ((long) KQUEUE_IDENT_OFFSET)) : this.memory.getInt(getKEventOffset(i11) + KQUEUE_IDENT_OFFSET);
    }

    short fflags(int i11) {
        return getShort(i11, KQUEUE_FFLAGS_OFFSET);
    }

    short filter(int i11) {
        return getShort(i11, KQUEUE_FILTER_OFFSET);
    }

    short flags(int i11) {
        return getShort(i11, KQUEUE_FLAGS_OFFSET);
    }

    void free() {
        Buffer.free(this.memory);
        this.capacity = 0;
        this.size = 0;
        this.memoryAddress = 0;
    }

    long memoryAddress() {
        return this.memoryAddress;
    }

    void realloc(boolean z11) {
        int i11 = this.capacity;
        int i12 = i11 <= 65536 ? i11 << 1 : (i11 + i11) >> 1;
        try {
            ByteBuffer byteBufferAllocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i12));
            this.memory.position(0).limit(this.size);
            byteBufferAllocateDirectWithNativeOrder.put(this.memory);
            byteBufferAllocateDirectWithNativeOrder.position(0);
            Buffer.free(this.memory);
            this.memory = byteBufferAllocateDirectWithNativeOrder;
            this.memoryAddress = Buffer.memoryAddress(byteBufferAllocateDirectWithNativeOrder);
        } catch (OutOfMemoryError e11) {
            if (z11) {
                OutOfMemoryError outOfMemoryError = new OutOfMemoryError("unable to allocate " + i12 + " new bytes! Existing capacity is: " + this.capacity);
                outOfMemoryError.initCause(e11);
                throw outOfMemoryError;
            }
        }
    }

    int size() {
        return this.size;
    }
}
