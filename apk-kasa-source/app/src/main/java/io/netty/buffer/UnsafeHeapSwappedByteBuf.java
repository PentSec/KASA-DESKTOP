package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
final class UnsafeHeapSwappedByteBuf extends AbstractUnsafeSwappedByteBuf {
    UnsafeHeapSwappedByteBuf(AbstractByteBuf abstractByteBuf) {
        super(abstractByteBuf);
    }

    private static int idx(ByteBuf byteBuf, int i11) {
        return byteBuf.arrayOffset() + i11;
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected int _getInt(AbstractByteBuf abstractByteBuf, int i11) {
        return PlatformDependent.getInt(abstractByteBuf.array(), idx(abstractByteBuf, i11));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected long _getLong(AbstractByteBuf abstractByteBuf, int i11) {
        return PlatformDependent.getLong(abstractByteBuf.array(), idx(abstractByteBuf, i11));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected short _getShort(AbstractByteBuf abstractByteBuf, int i11) {
        return PlatformDependent.getShort(abstractByteBuf.array(), idx(abstractByteBuf, i11));
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected void _setInt(AbstractByteBuf abstractByteBuf, int i11, int i12) {
        PlatformDependent.putInt(abstractByteBuf.array(), idx(abstractByteBuf, i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected void _setLong(AbstractByteBuf abstractByteBuf, int i11, long j11) {
        PlatformDependent.putLong(abstractByteBuf.array(), idx(abstractByteBuf, i11), j11);
    }

    @Override // io.netty.buffer.AbstractUnsafeSwappedByteBuf
    protected void _setShort(AbstractByteBuf abstractByteBuf, int i11, short s11) {
        PlatformDependent.putShort(abstractByteBuf.array(), idx(abstractByteBuf, i11), s11);
    }
}
