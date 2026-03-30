package io.netty.buffer;

import io.netty.util.ByteProcessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class DuplicatedByteBuf extends AbstractDerivedByteBuf {
    private final ByteBuf buffer;

    public DuplicatedByteBuf(ByteBuf byteBuf) {
        this(byteBuf, byteBuf.readerIndex(), byteBuf.writerIndex());
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        return unwrap().getByte(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        return unwrap().getInt(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        return unwrap().getIntLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        return unwrap().getLong(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        return unwrap().getLongLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        return unwrap().getShort(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        return unwrap().getShortLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        return unwrap().getUnsignedMedium(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        return unwrap().getUnsignedMediumLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        unwrap().setByte(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        unwrap().setInt(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        unwrap().setIntLE(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        unwrap().setLong(i11, j11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        unwrap().setLongLE(i11, j11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        unwrap().setMedium(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        unwrap().setMediumLE(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        unwrap().setShort(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        unwrap().setShortLE(i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return unwrap().alloc();
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        return unwrap().array();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        return unwrap().arrayOffset();
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return unwrap().capacity();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        return unwrap().copy(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByte(int i11, int i12, ByteProcessor byteProcessor) {
        return unwrap().forEachByte(i11, i12, byteProcessor);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i11, int i12, ByteProcessor byteProcessor) {
        return unwrap().forEachByteDesc(i11, i12, byteProcessor);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        return unwrap().getByte(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        unwrap().getBytes(i11, byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i11) {
        return unwrap().getInt(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getIntLE(int i11) {
        return unwrap().getIntLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i11) {
        return unwrap().getLong(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLongLE(int i11) {
        return unwrap().getLongLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i11) {
        return unwrap().getShort(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShortLE(int i11) {
        return unwrap().getShortLE(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i11) {
        return unwrap().getUnsignedMedium(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i11) {
        return unwrap().getUnsignedMediumLE(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        return unwrap().hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return unwrap().hasMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return unwrap().isDirect();
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        return unwrap().memoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i11, int i12) {
        return unwrap().nioBuffers(i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    @Deprecated
    public ByteOrder order() {
        return unwrap().order();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        unwrap().setByte(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        unwrap().setBytes(i11, bArr, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        unwrap().setInt(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i11, int i12) {
        unwrap().setIntLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        unwrap().setLong(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i11, long j11) {
        unwrap().setLongLE(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        unwrap().setMedium(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i11, int i12) {
        unwrap().setMediumLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        unwrap().setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i11, int i12) {
        unwrap().setShortLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf slice(int i11, int i12) {
        return unwrap().slice(i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return this.buffer;
    }

    DuplicatedByteBuf(ByteBuf byteBuf, int i11, int i12) {
        super(byteBuf.maxCapacity());
        if (byteBuf instanceof DuplicatedByteBuf) {
            this.buffer = ((DuplicatedByteBuf) byteBuf).buffer;
        } else if (byteBuf instanceof AbstractPooledDerivedByteBuf) {
            this.buffer = byteBuf.unwrap();
        } else {
            this.buffer = byteBuf;
        }
        setIndex(i11, i12);
        markReaderIndex();
        markWriterIndex();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i11) {
        unwrap().capacity(i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, byte[] bArr, int i12, int i13) {
        unwrap().getBytes(i11, bArr, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        unwrap().setBytes(i11, byteBuf, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuffer byteBuffer) {
        unwrap().getBytes(i11, byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        unwrap().setBytes(i11, byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException {
        unwrap().getBytes(i11, outputStream, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, InputStream inputStream, int i12) throws IOException {
        return unwrap().setBytes(i11, inputStream, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        return unwrap().getBytes(i11, gatheringByteChannel, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) throws IOException {
        return unwrap().setBytes(i11, scatteringByteChannel, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        return unwrap().getBytes(i11, fileChannel, j11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        return unwrap().setBytes(i11, fileChannel, j11, i12);
    }
}
