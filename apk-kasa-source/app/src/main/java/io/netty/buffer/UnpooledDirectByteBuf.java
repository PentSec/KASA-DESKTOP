package io.netty.buffer;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: loaded from: classes7.dex */
public class UnpooledDirectByteBuf extends AbstractReferenceCountedByteBuf {
    private final ByteBufAllocator alloc;
    ByteBuffer buffer;
    private int capacity;
    private boolean doNotFree;
    private ByteBuffer tmpNioBuf;

    public UnpooledDirectByteBuf(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        super(i12);
        ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        ObjectUtil.checkPositiveOrZero(i11, "initialCapacity");
        ObjectUtil.checkPositiveOrZero(i12, "maxCapacity");
        if (i11 > i12) {
            throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        this.alloc = byteBufAllocator;
        setByteBuffer(allocateDirect(i11), false);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i11) {
        return this.buffer.get(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i11) {
        return this.buffer.getInt(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getIntLE(int i11) {
        return ByteBufUtil.swapInt(this.buffer.getInt(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i11) {
        return this.buffer.getLong(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected long _getLongLE(int i11) {
        return ByteBufUtil.swapLong(this.buffer.getLong(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i11) {
        return this.buffer.getShort(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected short _getShortLE(int i11) {
        return ByteBufUtil.swapShort(this.buffer.getShort(i11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i11) {
        return (getByte(i11 + 2) & 255) | ((getByte(i11) & 255) << 16) | ((getByte(i11 + 1) & 255) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMediumLE(int i11) {
        return ((getByte(i11 + 2) & 255) << 16) | (getByte(i11) & 255) | ((getByte(i11 + 1) & 255) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setByte(int i11, int i12) {
        this.buffer.put(i11, (byte) i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setInt(int i11, int i12) {
        this.buffer.putInt(i11, i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setIntLE(int i11, int i12) {
        this.buffer.putInt(i11, ByteBufUtil.swapInt(i12));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLong(int i11, long j11) {
        this.buffer.putLong(i11, j11);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setLongLE(int i11, long j11) {
        this.buffer.putLong(i11, ByteBufUtil.swapLong(j11));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMedium(int i11, int i12) {
        setByte(i11, (byte) (i12 >>> 16));
        setByte(i11 + 1, (byte) (i12 >>> 8));
        setByte(i11 + 2, (byte) i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setMediumLE(int i11, int i12) {
        setByte(i11, (byte) i12);
        setByte(i11 + 1, (byte) (i12 >>> 8));
        setByte(i11 + 2, (byte) (i12 >>> 16));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShort(int i11, int i12) {
        this.buffer.putShort(i11, (short) i12);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    protected void _setShortLE(int i11, int i12) {
        this.buffer.putShort(i11, ByteBufUtil.swapShort((short) i12));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    protected ByteBuffer allocateDirect(int i11) {
        return ByteBuffer.allocateDirect(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        return this.capacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i11, int i12) {
        ensureAccessible();
        try {
            return alloc().directBuffer(i12, maxCapacity()).writeBytes((ByteBuffer) this.buffer.duplicate().clear().position(i11).limit(i11 + i12));
        } catch (IllegalArgumentException unused) {
            throw new IndexOutOfBoundsException("Too many bytes to read - Need " + (i11 + i12));
        }
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    protected void deallocate() {
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null) {
            return;
        }
        this.buffer = null;
        if (this.doNotFree) {
            return;
        }
        freeDirect(byteBuffer);
    }

    protected void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectBuffer(byteBuffer);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        ensureAccessible();
        return _getByte(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkDstIndex(i11, i13, i12, byteBuf.capacity());
        if (byteBuf.hasArray()) {
            getBytes(i11, byteBuf.array(), byteBuf.arrayOffset() + i12, i13);
        } else if (byteBuf.nioBufferCount() > 0) {
            ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i12, i13);
            for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
                int iRemaining = byteBuffer.remaining();
                getBytes(i11, byteBuffer);
                i11 += iRemaining;
            }
        } else {
            byteBuf.setBytes(i12, this, i11, i13);
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getInt(int i11) {
        ensureAccessible();
        return _getInt(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public long getLong(int i11) {
        ensureAccessible();
        return _getLong(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public short getShort(int i11) {
        ensureAccessible();
        return _getShort(i11);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i11) {
        ensureAccessible();
        return _getUnsignedMedium(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        return (ByteBuffer) internalNioBuffer().clear().position(i11).limit(i11 + i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public final boolean isContiguous() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i11, int i12) {
        checkIndex(i11, i12);
        return ((ByteBuffer) this.buffer.duplicate().position(i11).limit(i11 + i12)).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return 1;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i11, int i12) {
        return new ByteBuffer[]{nioBuffer(i11, i12)};
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr, int i11, int i12) {
        checkReadableBytes(i12);
        getBytes(this.readerIndex, bArr, i11, i12, true);
        this.readerIndex += i12;
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        ensureAccessible();
        _setByte(i11, i12);
        return this;
    }

    void setByteBuffer(ByteBuffer byteBuffer, boolean z11) {
        ByteBuffer byteBuffer2;
        if (z11 && (byteBuffer2 = this.buffer) != null) {
            if (this.doNotFree) {
                this.doNotFree = false;
            } else {
                freeDirect(byteBuffer2);
            }
        }
        this.buffer = byteBuffer;
        this.tmpNioBuf = null;
        this.capacity = byteBuffer.remaining();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12, int i13) {
        checkSrcIndex(i11, i13, i12, byteBuf.capacity());
        if (byteBuf.nioBufferCount() > 0) {
            ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i12, i13);
            for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
                int iRemaining = byteBuffer.remaining();
                setBytes(i11, byteBuffer);
                i11 += iRemaining;
            }
        } else {
            byteBuf.getBytes(i12, this, i11, i13);
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        ensureAccessible();
        _setInt(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        ensureAccessible();
        _setLong(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        ensureAccessible();
        _setMedium(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        ensureAccessible();
        _setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i11) {
        checkNewCapacity(i11);
        int i12 = this.capacity;
        if (i11 == i12) {
            return this;
        }
        if (i11 <= i12) {
            trimIndicesToCapacity(i11);
            i12 = i11;
        }
        ByteBuffer byteBuffer = this.buffer;
        ByteBuffer byteBufferAllocateDirect = allocateDirect(i11);
        byteBuffer.position(0).limit(i12);
        byteBufferAllocateDirect.position(0).limit(i12);
        byteBufferAllocateDirect.put(byteBuffer).clear();
        setByteBuffer(byteBufferAllocateDirect, true);
        return this;
    }

    private ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        this.tmpNioBuf = byteBufferDuplicate;
        return byteBufferDuplicate;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer, true);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr, int i12, int i13) {
        checkSrcIndex(i11, i13, i12, bArr.length);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i11).limit(i11 + i13);
        byteBufferInternalNioBuffer.put(bArr, i12, i13);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf readBytes(OutputStream outputStream, int i11) throws IOException {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, outputStream, i11, true);
        this.readerIndex += i11;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, byte[] bArr, int i12, int i13) {
        getBytes(i11, bArr, i12, i13, false);
        return this;
    }

    protected UnpooledDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i11) {
        this(byteBufAllocator, byteBuffer, i11, false, true);
    }

    void getBytes(int i11, byte[] bArr, int i12, int i13, boolean z11) {
        ByteBuffer byteBufferDuplicate;
        checkDstIndex(i11, i13, i12, bArr.length);
        if (z11) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i11).limit(i11 + i13);
        byteBufferDuplicate.get(bArr, i12, i13);
    }

    UnpooledDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i11, boolean z11, boolean z12) {
        super(i11);
        ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        ObjectUtil.checkNotNull(byteBuffer, "initialBuffer");
        if (byteBuffer.isDirect()) {
            if (!byteBuffer.isReadOnly()) {
                int iRemaining = byteBuffer.remaining();
                if (iRemaining <= i11) {
                    this.alloc = byteBufAllocator;
                    this.doNotFree = !z11;
                    setByteBuffer((z12 ? byteBuffer.slice() : byteBuffer).order(ByteOrder.BIG_ENDIAN), false);
                    writerIndex(iRemaining);
                    return;
                }
                throw new IllegalArgumentException(String.format("initialCapacity(%d) > maxCapacity(%d)", Integer.valueOf(iRemaining), Integer.valueOf(i11)));
            }
            throw new IllegalArgumentException("initialBuffer is a read-only buffer.");
        }
        throw new IllegalArgumentException("initialBuffer is not a direct buffer.");
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        checkReadableBytes(i11);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i11, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuffer byteBuffer) {
        ensureAccessible();
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        if (byteBuffer == byteBufferInternalNioBuffer) {
            byteBuffer = byteBuffer.duplicate();
        }
        byteBufferInternalNioBuffer.clear().position(i11).limit(i11 + byteBuffer.remaining());
        byteBufferInternalNioBuffer.put(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j11, int i11) throws IOException {
        checkReadableBytes(i11);
        int bytes = getBytes(this.readerIndex, fileChannel, j11, i11, true);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuffer byteBuffer) {
        getBytes(i11, byteBuffer, false);
        return this;
    }

    void getBytes(int i11, ByteBuffer byteBuffer, boolean z11) {
        ByteBuffer byteBufferDuplicate;
        checkIndex(i11, byteBuffer.remaining());
        if (z11) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i11).limit(i11 + byteBuffer.remaining());
        byteBuffer.put(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, InputStream inputStream, int i12) throws IOException {
        ensureAccessible();
        if (this.buffer.hasArray()) {
            return inputStream.read(this.buffer.array(), this.buffer.arrayOffset() + i11, i12);
        }
        byte[] bArrThreadLocalTempArray = ByteBufUtil.threadLocalTempArray(i12);
        int i13 = inputStream.read(bArrThreadLocalTempArray, 0, i12);
        if (i13 <= 0) {
            return i13;
        }
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i11);
        byteBufferInternalNioBuffer.put(bArrThreadLocalTempArray, 0, i13);
        return i13;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, OutputStream outputStream, int i12) throws IOException {
        getBytes(i11, outputStream, i12, false);
        return this;
    }

    void getBytes(int i11, OutputStream outputStream, int i12, boolean z11) throws IOException {
        ensureAccessible();
        if (i12 == 0) {
            return;
        }
        ByteBufUtil.readBytes(alloc(), z11 ? internalNioBuffer() : this.buffer.duplicate(), i11, i12, outputStream);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12) throws IOException {
        return getBytes(i11, gatheringByteChannel, i12, false);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, ScatteringByteChannel scatteringByteChannel, int i12) throws IOException {
        ensureAccessible();
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i11).limit(i11 + i12);
        try {
            return scatteringByteChannel.read(byteBufferInternalNioBuffer);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    private int getBytes(int i11, GatheringByteChannel gatheringByteChannel, int i12, boolean z11) throws IOException {
        ByteBuffer byteBufferDuplicate;
        ensureAccessible();
        if (i12 == 0) {
            return 0;
        }
        if (z11) {
            byteBufferDuplicate = internalNioBuffer();
        } else {
            byteBufferDuplicate = this.buffer.duplicate();
        }
        byteBufferDuplicate.clear().position(i11).limit(i11 + i12);
        return gatheringByteChannel.write(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        ensureAccessible();
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i11).limit(i11 + i12);
        try {
            return fileChannel.read(byteBufferInternalNioBuffer, j11);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i11, FileChannel fileChannel, long j11, int i12) throws IOException {
        return getBytes(i11, fileChannel, j11, i12, false);
    }

    private int getBytes(int i11, FileChannel fileChannel, long j11, int i12, boolean z11) throws IOException {
        ensureAccessible();
        if (i12 == 0) {
            return 0;
        }
        ByteBuffer byteBufferInternalNioBuffer = z11 ? internalNioBuffer() : this.buffer.duplicate();
        byteBufferInternalNioBuffer.clear().position(i11).limit(i11 + i12);
        return fileChannel.write(byteBufferInternalNioBuffer, j11);
    }
}
