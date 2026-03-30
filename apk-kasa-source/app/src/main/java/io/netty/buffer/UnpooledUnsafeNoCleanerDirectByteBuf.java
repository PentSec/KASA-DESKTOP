package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
class UnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    UnpooledUnsafeNoCleanerDirectByteBuf(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        super(byteBufAllocator, i11, i12);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    protected ByteBuffer allocateDirect(int i11) {
        return PlatformDependent.allocateDirectNoCleaner(i11);
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i11) {
        checkNewCapacity(i11);
        if (i11 == capacity()) {
            return this;
        }
        trimIndicesToCapacity(i11);
        setByteBuffer(reallocateDirect(this.buffer, i11), false);
        return this;
    }

    @Override // io.netty.buffer.UnpooledDirectByteBuf
    protected void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectNoCleaner(byteBuffer);
    }

    ByteBuffer reallocateDirect(ByteBuffer byteBuffer, int i11) {
        return PlatformDependent.reallocateDirectNoCleaner(byteBuffer, i11);
    }
}
