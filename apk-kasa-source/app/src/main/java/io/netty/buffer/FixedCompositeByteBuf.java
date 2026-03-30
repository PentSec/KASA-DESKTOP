package io.netty.buffer;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
    private static final ByteBuf[] EMPTY = {Unpooled.EMPTY_BUFFER};
    private final ByteBufAllocator allocator;
    private final ByteBuf[] buffers;
    private final int capacity;
    private final boolean direct;
    private final int nioBufferCount;
    private final ByteOrder order;

    private static final class Component extends WrappedByteBuf {
        private final int endOffset;
        private final int index;
        private final int offset;

        Component(int i11, int i12, ByteBuf byteBuf) {
            super(byteBuf);
            this.index = i11;
            this.offset = i12;
            this.endOffset = i12 + byteBuf.readableBytes();
        }
    }

    FixedCompositeByteBuf(ByteBufAllocator byteBufAllocator, ByteBuf... byteBufArr) {
        super(Integer.MAX_VALUE);
        if (byteBufArr.length == 0) {
            this.buffers = EMPTY;
            this.order = ByteOrder.BIG_ENDIAN;
            this.nioBufferCount = 1;
            this.capacity = 0;
            this.direct = Unpooled.EMPTY_BUFFER.isDirect();
        } else {
            ByteBuf byteBuf = byteBufArr[0];
            this.buffers = byteBufArr;
            int iNioBufferCount = byteBuf.nioBufferCount();
            int i11 = byteBuf.readableBytes();
            this.order = byteBuf.order();
            boolean z11 = true;
            for (int i12 = 1; i12 < byteBufArr.length; i12++) {
                ByteBuf byteBuf2 = byteBufArr[i12];
                if (byteBuf2.order() != this.order) {
                    throw new IllegalArgumentException("All ByteBufs need to have same ByteOrder");
                }
                iNioBufferCount += byteBuf2.nioBufferCount();
                i11 += byteBuf2.readableBytes();
                if (!byteBuf2.isDirect()) {
                    z11 = false;
                }
            }
            this.nioBufferCount = iNioBufferCount;
            this.capacity = i11;
            this.direct = z11;
        }
        setIndex(0, capacity());
        this.allocator = byteBufAllocator;
    }

    private ByteBuf buffer(int i11) {
        ByteBuf byteBuf = this.buffers[i11];
        return byteBuf instanceof Component ? ((Component) byteBuf).buf : byteBuf;
    }

    private Component findComponent(int i11) {
        Component component;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            ByteBuf[] byteBufArr = this.buffers;
            if (i12 >= byteBufArr.length) {
                throw new IllegalStateException();
            }
            ByteBuf byteBuf = byteBufArr[i12];
            if (byteBuf instanceof Component) {
                Component component2 = (Component) byteBuf;
                component = component2;
                byteBuf = component2.buf;
            } else {
                component = null;
            }
            i13 += byteBuf.readableBytes();
            if (i11 < i13) {
                if (component != null) {
                    return component;
                }
                Component component3 = new Component(i12, i13 - byteBuf.readableBytes(), byteBuf);
                this.buffers[i12] = component3;
                return component3;
            }
            i12++;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        Component componentFindComponent = findComponent(i11);
        return componentFindComponent.buf.getByte(i11 - componentFindComponent.offset);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getInt(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i11 + 2) & 65535) | ((_getShort(i11) & 65535) << 16);
        }
        return ((_getShort(i11 + 2) & 65535) << 16) | (_getShort(i11) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 4 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getIntLE(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i11 + 2) & 65535) << 16) | (_getShortLE(i11) & 65535);
        }
        return (_getShortLE(i11 + 2) & 65535) | ((_getShortLE(i11) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        Component componentFindComponent = findComponent(i11);
        return i11 + 8 <= componentFindComponent.endOffset ? componentFindComponent.buf.getLong(i11 - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i11)) & 4294967295L) << 32) | (((long) _getInt(i11 + 4)) & 4294967295L) : (((long) _getInt(i11)) & 4294967295L) | ((4294967295L & ((long) _getInt(i11 + 4))) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        Component componentFindComponent = findComponent(i11);
        return i11 + 8 <= componentFindComponent.endOffset ? componentFindComponent.buf.getLongLE(i11 - componentFindComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i11)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i11 + 4))) << 32) : ((((long) _getIntLE(i11)) & 4294967295L) << 32) | (((long) _getIntLE(i11 + 4)) & 4294967295L);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShort(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i11 + 1) & 255) | ((_getByte(i11) & 255) << 8));
        }
        return (short) (((_getByte(i11 + 1) & 255) << 8) | (_getByte(i11) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 2 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getShortLE(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i11 + 1) & 255) << 8) | (_getByte(i11) & 255));
        }
        return (short) ((_getByte(i11 + 1) & 255) | ((_getByte(i11) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMedium(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i11 + 2) & 255) | ((_getShort(i11) & 65535) << 8);
        }
        return ((_getByte(i11 + 2) & 255) << 16) | (_getShort(i11) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        Component componentFindComponent = findComponent(i11);
        if (i11 + 3 <= componentFindComponent.endOffset) {
            return componentFindComponent.buf.getUnsignedMediumLE(i11 - componentFindComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i11 + 2) & 255) << 16) | (_getShortLE(i11) & 65535);
        }
        return (_getByte(i11 + 2) & 255) | ((_getShortLE(i11) & 65535) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int length = this.buffers.length;
        if (length == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (length == 1) {
            return buffer(0).array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int length = this.buffers.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return buffer(0).arrayOffset();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        checkIndex(i11, i12);
        ByteBuf byteBufBuffer = alloc().buffer(i12);
        try {
            byteBufBuffer.writeBytes(this, i11, i12);
            return byteBufBuffer;
        } catch (Throwable th2) {
            byteBufBuffer.release();
            throw th2;
        }
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    protected void deallocate() {
        for (int i11 = 0; i11 < this.buffers.length; i11++) {
            buffer(i11).release();
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        return _getByte(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, byte[] bArr, int i12, int i13) {
        checkDstIndex(i11, i13, i12, bArr.length);
        if (i13 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i11);
        int i14 = componentFindComponent.index;
        int i15 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            int i16 = i11 - i15;
            int iMin = Math.min(i13, byteBufBuffer.readableBytes() - i16);
            byteBufBuffer.getBytes(i16, bArr, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            i15 += byteBufBuffer.readableBytes();
            if (i13 <= 0) {
                return this;
            }
            i14++;
            byteBufBuffer = buffer(i14);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int length = this.buffers.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasMemoryAddress();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i11, int i12) {
        if (this.buffers.length == 1) {
            return buffer(0).internalNioBuffer(i11, i12);
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return this.direct;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return false;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (length == 1) {
            return buffer(0).memoryAddress();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        if (this.buffers.length == 1) {
            ByteBuf byteBufBuffer = buffer(0);
            if (byteBufBuffer.nioBufferCount() == 1) {
                return byteBufBuffer.nioBuffer(i11, i12);
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i12).order(order());
        for (ByteBuffer byteBuffer : nioBuffers(i11, i12)) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i11, int i12) {
        checkIndex(i11, i12);
        if (i12 == 0) {
            return EmptyArrays.EMPTY_BYTE_BUFFERS;
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.buffers.length);
        try {
            Component componentFindComponent = findComponent(i11);
            int i13 = componentFindComponent.index;
            int i14 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i15 = i11 - i14;
                int iMin = Math.min(i12, byteBufBuffer.readableBytes() - i15);
                int iNioBufferCount = byteBufBuffer.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBufBuffer.nioBuffers(i15, iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBufBuffer.nioBuffer(i15, iMin));
                }
                i11 += iMin;
                i12 -= iMin;
                i14 += byteBufBuffer.readableBytes();
                if (i12 <= 0) {
                    return (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
                }
                i13++;
                byteBufBuffer = buffer(i13);
            }
        } finally {
            recyclableArrayListNewInstance.recycle();
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return this.order;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        return super.toString().substring(0, r0.length() - 1) + ", components=" + this.buffers.length + ')';
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i11) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public boolean isWritable(int i11) {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, InputStream inputStream, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, FileChannel fileChannel, long j11, int i12) {
        throw new ReadOnlyBufferException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i11, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        try {
            Component componentFindComponent = findComponent(i11);
            int i12 = componentFindComponent.index;
            int i13 = componentFindComponent.offset;
            ByteBuf byteBufBuffer = componentFindComponent.buf;
            while (true) {
                int i14 = i11 - i13;
                int iMin = Math.min(iRemaining, byteBufBuffer.readableBytes() - i14);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBufBuffer.getBytes(i14, byteBuffer);
                i11 += iMin;
                iRemaining -= iMin;
                i13 += byteBufBuffer.readableBytes();
                if (iRemaining <= 0) {
                    return this;
                }
                i12++;
                byteBufBuffer = buffer(i12);
            }
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkDstIndex(i11, i13, i12, byteBuf.capacity());
        if (i13 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i11);
        int i14 = componentFindComponent.index;
        int i15 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            int i16 = i11 - i15;
            int iMin = Math.min(i13, byteBufBuffer.readableBytes() - i16);
            byteBufBuffer.getBytes(i16, byteBuf, i12, iMin);
            i11 += iMin;
            i12 += iMin;
            i13 -= iMin;
            i15 += byteBufBuffer.readableBytes();
            if (i13 <= 0) {
                return this;
            }
            i14++;
            byteBufBuffer = buffer(i14);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i11, i12));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i11, i12));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i11, i12), j11);
        }
        long jWrite = 0;
        for (ByteBuffer byteBuffer : nioBuffers(i11, i12)) {
            jWrite += (long) fileChannel.write(byteBuffer, j11 + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException {
        checkIndex(i11, i12);
        if (i12 == 0) {
            return this;
        }
        Component componentFindComponent = findComponent(i11);
        int i13 = componentFindComponent.index;
        int i14 = componentFindComponent.offset;
        ByteBuf byteBufBuffer = componentFindComponent.buf;
        while (true) {
            int i15 = i11 - i14;
            int iMin = Math.min(i12, byteBufBuffer.readableBytes() - i15);
            byteBufBuffer.getBytes(i15, outputStream, iMin);
            i11 += iMin;
            i12 -= iMin;
            i14 += byteBufBuffer.readableBytes();
            if (i12 <= 0) {
                return this;
            }
            i13++;
            byteBufBuffer = buffer(i13);
        }
    }
}
