package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class IovArray implements ChannelOutboundBuffer.MessageProcessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_SIZE;
    private static final int CAPACITY;
    private static final int IOV_SIZE;
    private int count;
    private long maxBytes = Limits.SSIZE_MAX;
    private final ByteBuffer memory;
    private final long memoryAddress;
    private long size;

    static {
        int iAddressSize = Buffer.addressSize();
        ADDRESS_SIZE = iAddressSize;
        int i11 = iAddressSize * 2;
        IOV_SIZE = i11;
        CAPACITY = Limits.IOV_MAX * i11;
    }

    public IovArray() {
        ByteBuffer byteBufferAllocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(CAPACITY);
        this.memory = byteBufferAllocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(byteBufferAllocateDirectWithNativeOrder);
    }

    private static int idx(int i11) {
        return IOV_SIZE * i11;
    }

    @Deprecated
    public boolean add(ByteBuf byteBuf) {
        return add(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public void clear() {
        this.count = 0;
        this.size = 0L;
    }

    public int count() {
        return this.count;
    }

    public void maxBytes(long j11) {
        this.maxBytes = Math.min(Limits.SSIZE_MAX, ObjectUtil.checkPositive(j11, "maxBytes"));
    }

    public long memoryAddress(int i11) {
        return this.memoryAddress + ((long) idx(i11));
    }

    @Override // io.netty.channel.ChannelOutboundBuffer.MessageProcessor
    public boolean processMessage(Object obj) throws Exception {
        if (!(obj instanceof ByteBuf)) {
            return false;
        }
        ByteBuf byteBuf = (ByteBuf) obj;
        return add(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public void release() {
        Buffer.free(this.memory);
    }

    public long size() {
        return this.size;
    }

    public boolean add(ByteBuf byteBuf, int i11, int i12) {
        if (this.count == Limits.IOV_MAX) {
            return false;
        }
        if (byteBuf.nioBufferCount() == 1) {
            if (i12 == 0) {
                return true;
            }
            if (byteBuf.hasMemoryAddress()) {
                return add(byteBuf.memoryAddress() + ((long) i11), i12);
            }
            ByteBuffer byteBufferInternalNioBuffer = byteBuf.internalNioBuffer(i11, i12);
            return add(Buffer.memoryAddress(byteBufferInternalNioBuffer) + ((long) byteBufferInternalNioBuffer.position()), i12);
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i11, i12);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining != 0 && (!add(Buffer.memoryAddress(byteBuffer) + ((long) byteBuffer.position()), iRemaining) || this.count == Limits.IOV_MAX)) {
                return false;
            }
        }
        return true;
    }

    public long maxBytes() {
        return this.maxBytes;
    }

    private boolean add(long j11, int i11) {
        long j12 = i11;
        if (this.maxBytes - j12 < this.size && this.count > 0) {
            return false;
        }
        int iIdx = idx(this.count);
        int i12 = ADDRESS_SIZE;
        int i13 = iIdx + i12;
        this.size += j12;
        this.count++;
        if (i12 == 8) {
            if (PlatformDependent.hasUnsafe()) {
                PlatformDependent.putLong(((long) iIdx) + this.memoryAddress, j11);
                PlatformDependent.putLong(((long) i13) + this.memoryAddress, j12);
            } else {
                this.memory.putLong(iIdx, j11);
                this.memory.putLong(i13, j12);
            }
        } else if (PlatformDependent.hasUnsafe()) {
            PlatformDependent.putInt(((long) iIdx) + this.memoryAddress, (int) j11);
            PlatformDependent.putInt(((long) i13) + this.memoryAddress, i11);
        } else {
            this.memory.putInt(iIdx, (int) j11);
            this.memory.putInt(i13, i11);
        }
        return true;
    }
}
