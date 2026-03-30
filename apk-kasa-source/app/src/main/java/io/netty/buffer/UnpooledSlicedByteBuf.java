package io.netty.buffer;

/* JADX INFO: loaded from: classes7.dex */
class UnpooledSlicedByteBuf extends AbstractUnpooledSlicedByteBuf {
    UnpooledSlicedByteBuf(AbstractByteBuf abstractByteBuf, int i11, int i12) {
        super(abstractByteBuf, i11, i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        return unwrap()._getByte(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        return unwrap()._getInt(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        return unwrap()._getIntLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        return unwrap()._getLong(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        return unwrap()._getLongLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        return unwrap()._getShort(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        return unwrap()._getShortLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        return unwrap()._getUnsignedMedium(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        return unwrap()._getUnsignedMediumLE(idx(i11));
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        unwrap()._setByte(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        unwrap()._setInt(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        unwrap()._setIntLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        unwrap()._setLong(idx(i11), j11);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        unwrap()._setLongLE(idx(i11), j11);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        unwrap()._setMedium(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        unwrap()._setMediumLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        unwrap()._setShort(idx(i11), i12);
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        unwrap()._setShortLE(idx(i11), i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return maxCapacity();
    }

    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.ByteBuf
    public AbstractByteBuf unwrap() {
        return (AbstractByteBuf) super.unwrap();
    }
}
