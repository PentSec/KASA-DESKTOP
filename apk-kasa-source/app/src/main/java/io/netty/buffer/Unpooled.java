package io.netty.buffer;

import io.netty.buffer.CompositeByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class Unpooled {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final ByteBufAllocator ALLOC;
    public static final ByteOrder BIG_ENDIAN;
    public static final ByteBuf EMPTY_BUFFER;
    public static final ByteOrder LITTLE_ENDIAN;

    static {
        UnpooledByteBufAllocator unpooledByteBufAllocator = UnpooledByteBufAllocator.DEFAULT;
        ALLOC = unpooledByteBufAllocator;
        BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
        LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
        EMPTY_BUFFER = unpooledByteBufAllocator.buffer(0, 0);
    }

    private Unpooled() {
    }

    public static ByteBuf buffer() {
        return ALLOC.heapBuffer();
    }

    public static CompositeByteBuf compositeBuffer() {
        return compositeBuffer(16);
    }

    public static ByteBuf copiedBuffer(byte[] bArr) {
        return bArr.length == 0 ? EMPTY_BUFFER : wrappedBuffer((byte[]) bArr.clone());
    }

    private static ByteBuf copiedBufferAscii(CharSequence charSequence) {
        ByteBuf byteBufHeapBuffer = ALLOC.heapBuffer(charSequence.length());
        try {
            ByteBufUtil.writeAscii(byteBufHeapBuffer, charSequence);
            return byteBufHeapBuffer;
        } catch (Throwable th2) {
            byteBufHeapBuffer.release();
            throw th2;
        }
    }

    private static ByteBuf copiedBufferUtf8(CharSequence charSequence) {
        ByteBuf byteBufHeapBuffer = ALLOC.heapBuffer(ByteBufUtil.utf8Bytes(charSequence));
        try {
            ByteBufUtil.writeUtf8(byteBufHeapBuffer, charSequence);
            return byteBufHeapBuffer;
        } catch (Throwable th2) {
            byteBufHeapBuffer.release();
            throw th2;
        }
    }

    public static ByteBuf copyBoolean(boolean z11) {
        ByteBuf byteBufBuffer = buffer(1);
        byteBufBuffer.writeBoolean(z11);
        return byteBufBuffer;
    }

    public static ByteBuf copyDouble(double d11) {
        ByteBuf byteBufBuffer = buffer(8);
        byteBufBuffer.writeDouble(d11);
        return byteBufBuffer;
    }

    public static ByteBuf copyFloat(float f11) {
        ByteBuf byteBufBuffer = buffer(4);
        byteBufBuffer.writeFloat(f11);
        return byteBufBuffer;
    }

    public static ByteBuf copyInt(int i11) {
        ByteBuf byteBufBuffer = buffer(4);
        byteBufBuffer.writeInt(i11);
        return byteBufBuffer;
    }

    public static ByteBuf copyLong(long j11) {
        ByteBuf byteBufBuffer = buffer(8);
        byteBufBuffer.writeLong(j11);
        return byteBufBuffer;
    }

    public static ByteBuf copyMedium(int i11) {
        ByteBuf byteBufBuffer = buffer(3);
        byteBufBuffer.writeMedium(i11);
        return byteBufBuffer;
    }

    public static ByteBuf copyShort(int i11) {
        ByteBuf byteBufBuffer = buffer(2);
        byteBufBuffer.writeShort(i11);
        return byteBufBuffer;
    }

    public static ByteBuf directBuffer() {
        return ALLOC.directBuffer();
    }

    @Deprecated
    public static ByteBuf unmodifiableBuffer(ByteBuf byteBuf) {
        ByteOrder byteOrderOrder = byteBuf.order();
        ByteOrder byteOrder = BIG_ENDIAN;
        return byteOrderOrder == byteOrder ? new ReadOnlyByteBuf(byteBuf) : new ReadOnlyByteBuf(byteBuf.order(byteOrder)).order(LITTLE_ENDIAN);
    }

    public static ByteBuf unreleasableBuffer(ByteBuf byteBuf) {
        return new UnreleasableByteBuf(byteBuf);
    }

    public static ByteBuf wrappedBuffer(byte[] bArr) {
        return bArr.length == 0 ? EMPTY_BUFFER : new UnpooledHeapByteBuf(ALLOC, bArr, bArr.length);
    }

    public static ByteBuf wrappedUnmodifiableBuffer(ByteBuf... byteBufArr) {
        return wrappedUnmodifiableBuffer(false, byteBufArr);
    }

    public static ByteBuf buffer(int i11) {
        return ALLOC.heapBuffer(i11);
    }

    public static CompositeByteBuf compositeBuffer(int i11) {
        return new CompositeByteBuf(ALLOC, false, i11);
    }

    public static ByteBuf directBuffer(int i11) {
        return ALLOC.directBuffer(i11);
    }

    private static ByteBuf wrappedUnmodifiableBuffer(boolean z11, ByteBuf... byteBufArr) {
        int length = byteBufArr.length;
        if (length == 0) {
            return EMPTY_BUFFER;
        }
        if (length == 1) {
            return byteBufArr[0].asReadOnly();
        }
        if (z11) {
            byteBufArr = (ByteBuf[]) Arrays.copyOf(byteBufArr, byteBufArr.length, ByteBuf[].class);
        }
        return new FixedCompositeByteBuf(ALLOC, byteBufArr);
    }

    public static ByteBuf buffer(int i11, int i12) {
        return ALLOC.heapBuffer(i11, i12);
    }

    public static ByteBuf copyBoolean(boolean... zArr) {
        if (zArr != null && zArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(zArr.length);
            for (boolean z11 : zArr) {
                byteBufBuffer.writeBoolean(z11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyDouble(double... dArr) {
        if (dArr != null && dArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(dArr.length * 8);
            for (double d11 : dArr) {
                byteBufBuffer.writeDouble(d11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyFloat(float... fArr) {
        if (fArr != null && fArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(fArr.length * 4);
            for (float f11 : fArr) {
                byteBufBuffer.writeFloat(f11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyInt(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(iArr.length * 4);
            for (int i11 : iArr) {
                byteBufBuffer.writeInt(i11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyLong(long... jArr) {
        if (jArr != null && jArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(jArr.length * 8);
            for (long j11 : jArr) {
                byteBufBuffer.writeLong(j11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyMedium(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(iArr.length * 3);
            for (int i11 : iArr) {
                byteBufBuffer.writeMedium(i11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copyShort(short... sArr) {
        if (sArr != null && sArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(sArr.length * 2);
            for (short s11 : sArr) {
                byteBufBuffer.writeShort(s11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf directBuffer(int i11, int i12) {
        return ALLOC.directBuffer(i11, i12);
    }

    public static ByteBuf copiedBuffer(byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return EMPTY_BUFFER;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i12);
        System.arraycopy(bArr, i11, bArrAllocateUninitializedArray, 0, i12);
        return wrappedBuffer(bArrAllocateUninitializedArray);
    }

    public static ByteBuf wrappedBuffer(byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return EMPTY_BUFFER;
        }
        if (i11 == 0 && i12 == bArr.length) {
            return wrappedBuffer(bArr);
        }
        return wrappedBuffer(bArr).slice(i11, i12);
    }

    @Deprecated
    public static ByteBuf unmodifiableBuffer(ByteBuf... byteBufArr) {
        return wrappedUnmodifiableBuffer(true, byteBufArr);
    }

    public static ByteBuf copiedBuffer(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return EMPTY_BUFFER;
        }
        byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(iRemaining);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.get(bArrAllocateUninitializedArray);
        return wrappedBuffer(bArrAllocateUninitializedArray).order(byteBufferDuplicate.order());
    }

    public static ByteBuf copyShort(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            ByteBuf byteBufBuffer = buffer(iArr.length * 2);
            for (int i11 : iArr) {
                byteBufBuffer.writeShort(i11);
            }
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf wrappedBuffer(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return EMPTY_BUFFER;
        }
        if (!byteBuffer.isDirect() && byteBuffer.hasArray()) {
            return wrappedBuffer(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()).order(byteBuffer.order());
        }
        if (PlatformDependent.hasUnsafe()) {
            if (byteBuffer.isReadOnly()) {
                if (byteBuffer.isDirect()) {
                    return new ReadOnlyUnsafeDirectByteBuf(ALLOC, byteBuffer);
                }
                return new ReadOnlyByteBufferBuf(ALLOC, byteBuffer);
            }
            return new UnpooledUnsafeDirectByteBuf(ALLOC, byteBuffer, byteBuffer.remaining());
        }
        if (byteBuffer.isReadOnly()) {
            return new ReadOnlyByteBufferBuf(ALLOC, byteBuffer);
        }
        return new UnpooledDirectByteBuf(ALLOC, byteBuffer, byteBuffer.remaining());
    }

    public static ByteBuf copiedBuffer(ByteBuf byteBuf) {
        int i11 = byteBuf.readableBytes();
        if (i11 > 0) {
            ByteBuf byteBufBuffer = buffer(i11);
            byteBufBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), i11);
            return byteBufBuffer;
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copiedBuffer(byte[]... bArr) {
        int length = bArr.length;
        if (length == 0) {
            return EMPTY_BUFFER;
        }
        if (length != 1) {
            int length2 = 0;
            for (byte[] bArr2 : bArr) {
                if (Integer.MAX_VALUE - length2 >= bArr2.length) {
                    length2 += bArr2.length;
                } else {
                    throw new IllegalArgumentException("The total length of the specified arrays is too big.");
                }
            }
            if (length2 == 0) {
                return EMPTY_BUFFER;
            }
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(length2);
            int length3 = 0;
            for (byte[] bArr3 : bArr) {
                System.arraycopy(bArr3, 0, bArrAllocateUninitializedArray, length3, bArr3.length);
                length3 += bArr3.length;
            }
            return wrappedBuffer(bArrAllocateUninitializedArray);
        }
        byte[] bArr4 = bArr[0];
        if (bArr4.length == 0) {
            return EMPTY_BUFFER;
        }
        return copiedBuffer(bArr4);
    }

    public static ByteBuf wrappedBuffer(long j11, int i11, boolean z11) {
        return new WrappedUnpooledUnsafeDirectByteBuf(ALLOC, j11, i11, z11);
    }

    public static ByteBuf wrappedBuffer(ByteBuf byteBuf) {
        if (byteBuf.isReadable()) {
            return byteBuf.slice();
        }
        byteBuf.release();
        return EMPTY_BUFFER;
    }

    public static ByteBuf wrappedBuffer(byte[]... bArr) {
        return wrappedBuffer(bArr.length, bArr);
    }

    public static ByteBuf wrappedBuffer(ByteBuf... byteBufArr) {
        return wrappedBuffer(byteBufArr.length, byteBufArr);
    }

    public static ByteBuf wrappedBuffer(ByteBuffer... byteBufferArr) {
        return wrappedBuffer(byteBufferArr.length, byteBufferArr);
    }

    static <T> ByteBuf wrappedBuffer(int i11, CompositeByteBuf.ByteWrapper<T> byteWrapper, T[] tArr) {
        int length = tArr.length;
        if (length != 0) {
            if (length != 1) {
                int length2 = tArr.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    T t11 = tArr[i12];
                    if (t11 == null) {
                        return EMPTY_BUFFER;
                    }
                    if (!byteWrapper.isEmpty(t11)) {
                        return new CompositeByteBuf(ALLOC, false, i11, byteWrapper, tArr, i12);
                    }
                }
            } else if (!byteWrapper.isEmpty(tArr[0])) {
                return byteWrapper.wrap(tArr[0]);
            }
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copiedBuffer(ByteBuf... byteBufArr) {
        int length = byteBufArr.length;
        if (length == 0) {
            return EMPTY_BUFFER;
        }
        if (length != 1) {
            ByteOrder byteOrderOrder = null;
            int i11 = 0;
            for (ByteBuf byteBuf : byteBufArr) {
                int i12 = byteBuf.readableBytes();
                if (i12 > 0) {
                    if (Integer.MAX_VALUE - i11 < i12) {
                        throw new IllegalArgumentException("The total length of the specified buffers is too big.");
                    }
                    i11 += i12;
                    if (byteOrderOrder != null) {
                        if (!byteOrderOrder.equals(byteBuf.order())) {
                            throw new IllegalArgumentException("inconsistent byte order");
                        }
                    } else {
                        byteOrderOrder = byteBuf.order();
                    }
                }
            }
            if (i11 == 0) {
                return EMPTY_BUFFER;
            }
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i11);
            int i13 = 0;
            for (ByteBuf byteBuf2 : byteBufArr) {
                int i14 = byteBuf2.readableBytes();
                byteBuf2.getBytes(byteBuf2.readerIndex(), bArrAllocateUninitializedArray, i13, i14);
                i13 += i14;
            }
            return wrappedBuffer(bArrAllocateUninitializedArray).order(byteOrderOrder);
        }
        return copiedBuffer(byteBufArr[0]);
    }

    public static ByteBuf wrappedBuffer(int i11, byte[]... bArr) {
        return wrappedBuffer(i11, CompositeByteBuf.BYTE_ARRAY_WRAPPER, bArr);
    }

    public static ByteBuf wrappedBuffer(int i11, ByteBuf... byteBufArr) {
        int length = byteBufArr.length;
        if (length != 0) {
            if (length != 1) {
                for (int i12 = 0; i12 < byteBufArr.length; i12++) {
                    ByteBuf byteBuf = byteBufArr[i12];
                    if (byteBuf.isReadable()) {
                        return new CompositeByteBuf(ALLOC, false, i11, byteBufArr, i12);
                    }
                    byteBuf.release();
                }
            } else {
                ByteBuf byteBuf2 = byteBufArr[0];
                if (byteBuf2.isReadable()) {
                    return wrappedBuffer(byteBuf2.order(BIG_ENDIAN));
                }
                byteBuf2.release();
            }
        }
        return EMPTY_BUFFER;
    }

    public static ByteBuf copiedBuffer(ByteBuffer... byteBufferArr) {
        int length = byteBufferArr.length;
        if (length == 0) {
            return EMPTY_BUFFER;
        }
        if (length != 1) {
            ByteOrder byteOrderOrder = null;
            int i11 = 0;
            for (ByteBuffer byteBuffer : byteBufferArr) {
                int iRemaining = byteBuffer.remaining();
                if (iRemaining > 0) {
                    if (Integer.MAX_VALUE - i11 < iRemaining) {
                        throw new IllegalArgumentException("The total length of the specified buffers is too big.");
                    }
                    i11 += iRemaining;
                    if (byteOrderOrder != null) {
                        if (!byteOrderOrder.equals(byteBuffer.order())) {
                            throw new IllegalArgumentException("inconsistent byte order");
                        }
                    } else {
                        byteOrderOrder = byteBuffer.order();
                    }
                }
            }
            if (i11 == 0) {
                return EMPTY_BUFFER;
            }
            byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i11);
            int i12 = 0;
            for (ByteBuffer byteBuffer2 : byteBufferArr) {
                ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
                int iRemaining2 = byteBufferDuplicate.remaining();
                byteBufferDuplicate.get(bArrAllocateUninitializedArray, i12, iRemaining2);
                i12 += iRemaining2;
            }
            return wrappedBuffer(bArrAllocateUninitializedArray).order(byteOrderOrder);
        }
        return copiedBuffer(byteBufferArr[0]);
    }

    public static ByteBuf wrappedBuffer(int i11, ByteBuffer... byteBufferArr) {
        return wrappedBuffer(i11, CompositeByteBuf.BYTE_BUFFER_WRAPPER, byteBufferArr);
    }

    public static ByteBuf copiedBuffer(CharSequence charSequence, Charset charset) {
        ObjectUtil.checkNotNull(charSequence, "string");
        if (CharsetUtil.UTF_8.equals(charset)) {
            return copiedBufferUtf8(charSequence);
        }
        if (CharsetUtil.US_ASCII.equals(charset)) {
            return copiedBufferAscii(charSequence);
        }
        if (charSequence instanceof CharBuffer) {
            return copiedBuffer((CharBuffer) charSequence, charset);
        }
        return copiedBuffer(CharBuffer.wrap(charSequence), charset);
    }

    public static ByteBuf copiedBuffer(CharSequence charSequence, int i11, int i12, Charset charset) {
        ObjectUtil.checkNotNull(charSequence, "string");
        if (i12 == 0) {
            return EMPTY_BUFFER;
        }
        if (charSequence instanceof CharBuffer) {
            CharBuffer charBuffer = (CharBuffer) charSequence;
            if (charBuffer.hasArray()) {
                return copiedBuffer(charBuffer.array(), charBuffer.arrayOffset() + charBuffer.position() + i11, i12, charset);
            }
            CharBuffer charBufferSlice = charBuffer.slice();
            charBufferSlice.limit(i12);
            charBufferSlice.position(i11);
            return copiedBuffer(charBufferSlice, charset);
        }
        return copiedBuffer(CharBuffer.wrap(charSequence, i11, i12 + i11), charset);
    }

    public static ByteBuf copiedBuffer(char[] cArr, Charset charset) {
        ObjectUtil.checkNotNull(cArr, "array");
        return copiedBuffer(cArr, 0, cArr.length, charset);
    }

    public static ByteBuf copiedBuffer(char[] cArr, int i11, int i12, Charset charset) {
        ObjectUtil.checkNotNull(cArr, "array");
        if (i12 == 0) {
            return EMPTY_BUFFER;
        }
        return copiedBuffer(CharBuffer.wrap(cArr, i11, i12), charset);
    }

    private static ByteBuf copiedBuffer(CharBuffer charBuffer, Charset charset) {
        return ByteBufUtil.encodeString0(ALLOC, true, charBuffer, charset, 0);
    }
}
