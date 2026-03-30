package io.netty.buffer;

import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Locale;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class ByteBufUtil {
    private static final FastThreadLocal<byte[]> BYTE_ARRAYS;
    static final ByteBufAllocator DEFAULT_ALLOCATOR;
    private static final ByteProcessor FIND_NON_ASCII;
    private static final int MAX_BYTES_PER_CHAR_UTF8;
    private static final int MAX_CHAR_BUFFER_SIZE;
    static final int MAX_TL_ARRAY_LEN = 1024;
    private static final int THREAD_LOCAL_BUFFER_SIZE;
    static final int WRITE_CHUNK_SIZE = 8192;
    private static final byte WRITE_UTF_UNKNOWN = 63;
    private static final InternalLogger logger;

    static final class ThreadLocalDirectByteBuf extends UnpooledDirectByteBuf {
        private static final ObjectPool<ThreadLocalDirectByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<ThreadLocalDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.internal.ObjectPool.ObjectCreator
            public ThreadLocalDirectByteBuf newObject(ObjectPool.Handle<ThreadLocalDirectByteBuf> handle) {
                return new ThreadLocalDirectByteBuf(handle);
            }
        });
        private final ObjectPool.Handle<ThreadLocalDirectByteBuf> handle;

        static ThreadLocalDirectByteBuf newInstance() {
            ThreadLocalDirectByteBuf threadLocalDirectByteBuf = RECYCLER.get();
            threadLocalDirectByteBuf.resetRefCnt();
            return threadLocalDirectByteBuf;
        }

        @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        protected void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }

        private ThreadLocalDirectByteBuf(ObjectPool.Handle<ThreadLocalDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }
    }

    static final class ThreadLocalUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
        private static final ObjectPool<ThreadLocalUnsafeDirectByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<ThreadLocalUnsafeDirectByteBuf>() { // from class: io.netty.buffer.ByteBufUtil.ThreadLocalUnsafeDirectByteBuf.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.netty.util.internal.ObjectPool.ObjectCreator
            public ThreadLocalUnsafeDirectByteBuf newObject(ObjectPool.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
                return new ThreadLocalUnsafeDirectByteBuf(handle);
            }
        });
        private final ObjectPool.Handle<ThreadLocalUnsafeDirectByteBuf> handle;

        static ThreadLocalUnsafeDirectByteBuf newInstance() {
            ThreadLocalUnsafeDirectByteBuf threadLocalUnsafeDirectByteBuf = RECYCLER.get();
            threadLocalUnsafeDirectByteBuf.resetRefCnt();
            return threadLocalUnsafeDirectByteBuf;
        }

        @Override // io.netty.buffer.UnpooledDirectByteBuf, io.netty.buffer.AbstractReferenceCountedByteBuf
        protected void deallocate() {
            if (capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
                super.deallocate();
            } else {
                clear();
                this.handle.recycle(this);
            }
        }

        private ThreadLocalUnsafeDirectByteBuf(ObjectPool.Handle<ThreadLocalUnsafeDirectByteBuf> handle) {
            super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
            this.handle = handle;
        }
    }

    static {
        ByteBufAllocator byteBufAllocator;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) ByteBufUtil.class);
        logger = internalLoggerFactory;
        BYTE_ARRAYS = new FastThreadLocal<byte[]>() { // from class: io.netty.buffer.ByteBufUtil.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.netty.util.concurrent.FastThreadLocal
            public byte[] initialValue() throws Exception {
                return PlatformDependent.allocateUninitializedArray(1024);
            }
        };
        MAX_BYTES_PER_CHAR_UTF8 = (int) CharsetUtil.encoder(CharsetUtil.UTF_8).maxBytesPerChar();
        String strTrim = SystemPropertyUtil.get("io.netty.allocator.type", PlatformDependent.isAndroid() ? "unpooled" : "pooled").toLowerCase(Locale.US).trim();
        if ("unpooled".equals(strTrim)) {
            byteBufAllocator = UnpooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else if ("pooled".equals(strTrim)) {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: {}", strTrim);
        } else {
            byteBufAllocator = PooledByteBufAllocator.DEFAULT;
            internalLoggerFactory.debug("-Dio.netty.allocator.type: pooled (unknown: {})", strTrim);
        }
        DEFAULT_ALLOCATOR = byteBufAllocator;
        int i11 = SystemPropertyUtil.getInt("io.netty.threadLocalDirectBufferSize", 0);
        THREAD_LOCAL_BUFFER_SIZE = i11;
        internalLoggerFactory.debug("-Dio.netty.threadLocalDirectBufferSize: {}", Integer.valueOf(i11));
        int i12 = SystemPropertyUtil.getInt("io.netty.maxThreadLocalCharBufferSize", 16384);
        MAX_CHAR_BUFFER_SIZE = i12;
        internalLoggerFactory.debug("-Dio.netty.maxThreadLocalCharBufferSize: {}", Integer.valueOf(i12));
        FIND_NON_ASCII = new ByteProcessor() { // from class: io.netty.buffer.ByteBufUtil.2
            @Override // io.netty.util.ByteProcessor
            public boolean process(byte b11) {
                return b11 >= 0;
            }
        };
    }

    private ByteBufUtil() {
    }

    public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf) {
        appendPrettyHexDump(sb2, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    private static CharSequence checkCharSequenceBounds(CharSequence charSequence, int i11, int i12) {
        if (!MathUtil.isOutOfBounds(i11, i12 - i11, charSequence.length())) {
            return charSequence;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= end (" + i12 + ") <= seq.length(" + charSequence.length() + ')');
    }

    public static int compare(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i11 = byteBuf.readableBytes();
        int i12 = byteBuf2.readableBytes();
        int iMin = Math.min(i11, i12);
        int i13 = iMin >>> 2;
        int i14 = iMin & 3;
        int i15 = byteBuf.readerIndex();
        int i16 = byteBuf2.readerIndex();
        if (i13 > 0) {
            boolean z11 = byteBuf.order() == ByteOrder.BIG_ENDIAN;
            int i17 = i13 << 2;
            long jCompareUintBigEndian = byteBuf.order() == byteBuf2.order() ? z11 ? compareUintBigEndian(byteBuf, byteBuf2, i15, i16, i17) : compareUintLittleEndian(byteBuf, byteBuf2, i15, i16, i17) : z11 ? compareUintBigEndianA(byteBuf, byteBuf2, i15, i16, i17) : compareUintBigEndianB(byteBuf, byteBuf2, i15, i16, i17);
            if (jCompareUintBigEndian != 0) {
                return (int) Math.min(2147483647L, Math.max(-2147483648L, jCompareUintBigEndian));
            }
            i15 += i17;
            i16 += i17;
        }
        int i18 = i14 + i15;
        while (i15 < i18) {
            int unsignedByte = byteBuf.getUnsignedByte(i15) - byteBuf2.getUnsignedByte(i16);
            if (unsignedByte != 0) {
                return unsignedByte;
            }
            i15++;
            i16++;
        }
        return i11 - i12;
    }

    private static long compareUintBigEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i11, int i12, int i13) {
        int i14 = i13 + i11;
        while (i11 < i14) {
            long unsignedInt = byteBuf.getUnsignedInt(i11) - byteBuf2.getUnsignedInt(i12);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i11 += 4;
            i12 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianA(ByteBuf byteBuf, ByteBuf byteBuf2, int i11, int i12, int i13) {
        int i14 = i13 + i11;
        while (i11 < i14) {
            long unsignedInt = byteBuf.getUnsignedInt(i11) - byteBuf2.getUnsignedIntLE(i12);
            if (unsignedInt != 0) {
                return unsignedInt;
            }
            i11 += 4;
            i12 += 4;
        }
        return 0L;
    }

    private static long compareUintBigEndianB(ByteBuf byteBuf, ByteBuf byteBuf2, int i11, int i12, int i13) {
        int i14 = i13 + i11;
        while (i11 < i14) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i11) - byteBuf2.getUnsignedInt(i12);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i11 += 4;
            i12 += 4;
        }
        return 0L;
    }

    private static long compareUintLittleEndian(ByteBuf byteBuf, ByteBuf byteBuf2, int i11, int i12, int i13) {
        int i14 = i13 + i11;
        while (i11 < i14) {
            long unsignedIntLE = byteBuf.getUnsignedIntLE(i11) - byteBuf2.getUnsignedIntLE(i12);
            if (unsignedIntLE != 0) {
                return unsignedIntLE;
            }
            i11 += 4;
            i12 += 4;
        }
        return 0L;
    }

    public static void copy(AsciiString asciiString, ByteBuf byteBuf) {
        copy(asciiString, 0, byteBuf, asciiString.length());
    }

    public static byte decodeHexByte(CharSequence charSequence, int i11) {
        return StringUtil.decodeHexByte(charSequence, i11);
    }

    public static byte[] decodeHexDump(CharSequence charSequence) {
        return StringUtil.decodeHexDump(charSequence, 0, charSequence.length());
    }

    static String decodeString(ByteBuf byteBuf, int i11, int i12, Charset charset) {
        byte[] bArrThreadLocalTempArray;
        int iArrayOffset;
        if (i12 == 0) {
            return "";
        }
        if (byteBuf.hasArray()) {
            bArrThreadLocalTempArray = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i11;
        } else {
            bArrThreadLocalTempArray = threadLocalTempArray(i12);
            byteBuf.getBytes(i11, bArrThreadLocalTempArray, 0, i12);
            iArrayOffset = 0;
        }
        return CharsetUtil.US_ASCII.equals(charset) ? new String(bArrThreadLocalTempArray, 0, iArrayOffset, i12) : new String(bArrThreadLocalTempArray, iArrayOffset, i12, charset);
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, 0);
    }

    static ByteBuf encodeString0(ByteBufAllocator byteBufAllocator, boolean z11, CharBuffer charBuffer, Charset charset, int i11) {
        CharsetEncoder charsetEncoderEncoder = CharsetUtil.encoder(charset);
        int iRemaining = ((int) (((double) charBuffer.remaining()) * ((double) charsetEncoderEncoder.maxBytesPerChar()))) + i11;
        ByteBuf byteBufHeapBuffer = z11 ? byteBufAllocator.heapBuffer(iRemaining) : byteBufAllocator.buffer(iRemaining);
        try {
            try {
                ByteBuffer byteBufferInternalNioBuffer = byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), iRemaining);
                int iPosition = byteBufferInternalNioBuffer.position();
                CoderResult coderResultEncode = charsetEncoderEncoder.encode(charBuffer, byteBufferInternalNioBuffer, true);
                if (!coderResultEncode.isUnderflow()) {
                    coderResultEncode.throwException();
                }
                CoderResult coderResultFlush = charsetEncoderEncoder.flush(byteBufferInternalNioBuffer);
                if (!coderResultFlush.isUnderflow()) {
                    coderResultFlush.throwException();
                }
                byteBufHeapBuffer.writerIndex((byteBufHeapBuffer.writerIndex() + byteBufferInternalNioBuffer.position()) - iPosition);
                return byteBufHeapBuffer;
            } catch (CharacterCodingException e11) {
                throw new IllegalStateException(e11);
            }
        } catch (Throwable th2) {
            byteBufHeapBuffer.release();
            throw th2;
        }
    }

    public static boolean ensureWritableSuccess(int i11) {
        return i11 == 0 || i11 == 2;
    }

    public static boolean equals(ByteBuf byteBuf, int i11, ByteBuf byteBuf2, int i12, int i13) {
        if (i11 < 0 || i12 < 0 || i13 < 0) {
            throw new IllegalArgumentException("All indexes and lengths must be non-negative");
        }
        if (byteBuf.writerIndex() - i13 < i11 || byteBuf2.writerIndex() - i13 < i12) {
            return false;
        }
        int i14 = i13 >>> 3;
        if (byteBuf.order() == byteBuf2.order()) {
            while (i14 > 0) {
                if (byteBuf.getLong(i11) != byteBuf2.getLong(i12)) {
                    return false;
                }
                i11 += 8;
                i12 += 8;
                i14--;
            }
        } else {
            while (i14 > 0) {
                if (byteBuf.getLong(i11) != swapLong(byteBuf2.getLong(i12))) {
                    return false;
                }
                i11 += 8;
                i12 += 8;
                i14--;
            }
        }
        for (int i15 = i13 & 7; i15 > 0; i15--) {
            if (byteBuf.getByte(i11) != byteBuf2.getByte(i12)) {
                return false;
            }
            i11++;
            i12++;
        }
        return true;
    }

    private static int firstIndexOf(ByteBuf byteBuf, int i11, int i12, byte b11) {
        int iMax = Math.max(i11, 0);
        if (iMax >= i12 || byteBuf.capacity() == 0) {
            return -1;
        }
        return byteBuf.forEachByte(iMax, i12 - iMax, new ByteProcessor.IndexOfProcessor(b11));
    }

    public static byte[] getBytes(ByteBuf byteBuf) {
        return getBytes(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static int hashCode(ByteBuf byteBuf) {
        int iSwapInt;
        int i11 = byteBuf.readableBytes();
        int i12 = i11 >>> 2;
        int i13 = i11 & 3;
        int i14 = byteBuf.readerIndex();
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            iSwapInt = 1;
            while (i12 > 0) {
                iSwapInt = (iSwapInt * 31) + byteBuf.getInt(i14);
                i14 += 4;
                i12--;
            }
        } else {
            iSwapInt = 1;
            while (i12 > 0) {
                iSwapInt = (iSwapInt * 31) + swapInt(byteBuf.getInt(i14));
                i14 += 4;
                i12--;
            }
        }
        while (i13 > 0) {
            iSwapInt = (iSwapInt * 31) + byteBuf.getByte(i14);
            i13--;
            i14++;
        }
        if (iSwapInt == 0) {
            return 1;
        }
        return iSwapInt;
    }

    public static String hexDump(ByteBuf byteBuf) {
        return hexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i11 = (byteBuf2.readableBytes() - byteBuf.readableBytes()) + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            if (equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex() + i12, byteBuf.readableBytes())) {
                return byteBuf2.readerIndex() + i12;
            }
        }
        return -1;
    }

    private static boolean isAscii(ByteBuf byteBuf, int i11, int i12) {
        return byteBuf.forEachByte(i11, i12, FIND_NON_ASCII) == -1;
    }

    public static boolean isText(ByteBuf byteBuf, Charset charset) {
        return isText(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), charset);
    }

    private static boolean isUtf8(ByteBuf byteBuf, int i11, int i12) {
        int i13;
        int i14 = i12 + i11;
        while (i11 < i14) {
            int i15 = i11 + 1;
            byte b11 = byteBuf.getByte(i11);
            if ((b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                i11 = i15;
            } else if ((b11 & 224) == 192) {
                if (i15 >= i14) {
                    return false;
                }
                int i16 = i15 + 1;
                if ((byteBuf.getByte(i15) & 192) != 128 || (b11 & 255) < 194) {
                    return false;
                }
                i11 = i16;
            } else if ((b11 & 240) == 224) {
                if (i15 > i14 - 2) {
                    return false;
                }
                int i17 = i15 + 1;
                byte b12 = byteBuf.getByte(i15);
                int i18 = i17 + 1;
                byte b13 = byteBuf.getByte(i17);
                if ((b12 & 192) != 128 || (b13 & 192) != 128) {
                    return false;
                }
                int i19 = b11 & BinaryMemcacheOpcodes.PREPEND;
                if (i19 == 0 && (b12 & 255) < 160) {
                    return false;
                }
                if (i19 == 13 && (b12 & 255) > 159) {
                    return false;
                }
                i11 = i18;
            } else {
                if ((b11 & 248) != 240 || i15 > i14 - 3) {
                    return false;
                }
                int i21 = i15 + 1;
                byte b14 = byteBuf.getByte(i15);
                int i22 = i21 + 1;
                byte b15 = byteBuf.getByte(i21);
                int i23 = i22 + 1;
                byte b16 = byteBuf.getByte(i22);
                if ((b14 & 192) != 128 || (b15 & 192) != 128 || (b16 & 192) != 128 || (i13 = b11 & 255) > 244 || ((i13 == 240 && (b14 & 255) < 144) || (i13 == 244 && (b14 & 255) > 143))) {
                    return false;
                }
                i11 = i23;
            }
        }
        return true;
    }

    private static int lastIndexOf(ByteBuf byteBuf, int i11, int i12, byte b11) {
        int iCapacity = byteBuf.capacity();
        int iMin = Math.min(i11, iCapacity);
        if (iMin < 0 || iCapacity == 0) {
            return -1;
        }
        return byteBuf.forEachByteDesc(i12, iMin - i12, new ByteProcessor.IndexOfProcessor(b11));
    }

    public static String prettyHexDump(ByteBuf byteBuf) {
        return prettyHexDump(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    public static ByteBuf readBytes(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, int i11) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(i11);
        try {
            byteBuf.readBytes(byteBufBuffer);
            return byteBufBuffer;
        } catch (Throwable th2) {
            byteBufBuffer.release();
            throw th2;
        }
    }

    public static int reserveAndWriteUtf8(ByteBuf byteBuf, CharSequence charSequence, int i11) {
        return reserveAndWriteUtf8Seq(byteBuf, charSequence, 0, charSequence.length(), i11);
    }

    private static int reserveAndWriteUtf8Seq(ByteBuf byteBuf, CharSequence charSequence, int i11, int i12, int i13) {
        while (true) {
            if (byteBuf instanceof WrappedCompositeByteBuf) {
                byteBuf = byteBuf.unwrap();
            } else {
                if (byteBuf instanceof AbstractByteBuf) {
                    AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
                    abstractByteBuf.ensureWritable0(i13);
                    int iWriteUtf8 = writeUtf8(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, i11, i12);
                    abstractByteBuf.writerIndex += iWriteUtf8;
                    return iWriteUtf8;
                }
                if (!(byteBuf instanceof WrappedByteBuf)) {
                    byte[] bytes = charSequence.subSequence(i11, i12).toString().getBytes(CharsetUtil.UTF_8);
                    byteBuf.writeBytes(bytes);
                    return bytes.length;
                }
                byteBuf = byteBuf.unwrap();
            }
        }
    }

    public static ByteBuf setShortBE(ByteBuf byteBuf, int i11, int i12) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.setShort(i11, i12) : byteBuf.setShortLE(i11, i12);
    }

    public static int swapInt(int i11) {
        return Integer.reverseBytes(i11);
    }

    public static long swapLong(long j11) {
        return Long.reverseBytes(j11);
    }

    public static int swapMedium(int i11) {
        int i12 = ((i11 >>> 16) & 255) | ((i11 << 16) & 16711680) | (65280 & i11);
        return (8388608 & i12) != 0 ? i12 | ViewCompat.MEASURED_STATE_MASK : i12;
    }

    public static short swapShort(short s11) {
        return Short.reverseBytes(s11);
    }

    public static ByteBuf threadLocalDirectBuffer() {
        if (THREAD_LOCAL_BUFFER_SIZE <= 0) {
            return null;
        }
        return PlatformDependent.hasUnsafe() ? ThreadLocalUnsafeDirectByteBuf.newInstance() : ThreadLocalDirectByteBuf.newInstance();
    }

    static byte[] threadLocalTempArray(int i11) {
        return i11 <= 1024 ? BYTE_ARRAYS.get() : PlatformDependent.allocateUninitializedArray(i11);
    }

    private static int utf8ByteCount(CharSequence charSequence, int i11, int i12) {
        if (charSequence instanceof AsciiString) {
            return i12 - i11;
        }
        int i13 = i11;
        while (i13 < i12 && charSequence.charAt(i13) < 128) {
            i13++;
        }
        int i14 = i13 - i11;
        return i13 < i12 ? i14 + utf8BytesNonAscii(charSequence, i13, i12) : i14;
    }

    public static int utf8Bytes(CharSequence charSequence) {
        return utf8ByteCount(charSequence, 0, charSequence.length());
    }

    private static int utf8BytesNonAscii(CharSequence charSequence, int i11, int i12) {
        int i13 = 0;
        while (i11 < i12) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 2048) {
                i13 += ((127 - cCharAt) >>> 31) + 1;
            } else if (!StringUtil.isSurrogate(cCharAt)) {
                i13 += 3;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i11++;
                if (i11 == i12) {
                    return i13 + 1;
                }
                i13 = !Character.isLowSurrogate(charSequence.charAt(i11)) ? i13 + 2 : i13 + 4;
            } else {
                i13++;
            }
            i11++;
        }
        return i13;
    }

    public static int utf8MaxBytes(int i11) {
        return i11 * MAX_BYTES_PER_CHAR_UTF8;
    }

    public static ByteBuf writeAscii(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(charSequence.length());
        writeAscii(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    public static ByteBuf writeMediumBE(ByteBuf byteBuf, int i11) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeMedium(i11) : byteBuf.writeMediumLE(i11);
    }

    public static ByteBuf writeShortBE(ByteBuf byteBuf, int i11) {
        return byteBuf.order() == ByteOrder.BIG_ENDIAN ? byteBuf.writeShort(i11) : byteBuf.writeShortLE(i11);
    }

    public static ByteBuf writeUtf8(ByteBufAllocator byteBufAllocator, CharSequence charSequence) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(utf8MaxBytes(charSequence));
        writeUtf8(byteBufBuffer, charSequence);
        return byteBufBuffer;
    }

    private static int writeUtf8Surrogate(AbstractByteBuf abstractByteBuf, int i11, char c11, char c12) {
        if (!Character.isLowSurrogate(c12)) {
            int i12 = i11 + 1;
            abstractByteBuf._setByte(i11, 63);
            int i13 = i12 + 1;
            if (Character.isHighSurrogate(c12)) {
                c12 = '?';
            }
            abstractByteBuf._setByte(i12, c12);
            return i13;
        }
        int codePoint = Character.toCodePoint(c11, c12);
        int i14 = i11 + 1;
        abstractByteBuf._setByte(i11, (byte) ((codePoint >> 18) | 240));
        int i15 = i14 + 1;
        abstractByteBuf._setByte(i14, (byte) (((codePoint >> 12) & 63) | 128));
        int i16 = i15 + 1;
        abstractByteBuf._setByte(i15, (byte) (((codePoint >> 6) & 63) | 128));
        int i17 = i16 + 1;
        abstractByteBuf._setByte(i16, (byte) ((codePoint & 63) | 128));
        return i17;
    }

    public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf, int i11, int i12) {
        HexUtil.appendPrettyHexDump(sb2, byteBuf, i11, i12);
    }

    public static void copy(AsciiString asciiString, int i11, ByteBuf byteBuf, int i12, int i13) {
        if (!MathUtil.isOutOfBounds(i11, i13, asciiString.length())) {
            ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).setBytes(i12, asciiString.array(), i11 + asciiString.arrayOffset(), i13);
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= srcIdx(" + i11 + ") <= srcIdx + length(" + i13 + ") <= srcLen(" + asciiString.length() + ')');
    }

    public static byte[] decodeHexDump(CharSequence charSequence, int i11, int i12) {
        return StringUtil.decodeHexDump(charSequence, i11, i12);
    }

    public static ByteBuf encodeString(ByteBufAllocator byteBufAllocator, CharBuffer charBuffer, Charset charset, int i11) {
        return encodeString0(byteBufAllocator, false, charBuffer, charset, i11);
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i11, int i12) {
        return getBytes(byteBuf, i11, i12, true);
    }

    public static String hexDump(ByteBuf byteBuf, int i11, int i12) {
        return HexUtil.hexDump(byteBuf, i11, i12);
    }

    public static boolean isText(ByteBuf byteBuf, int i11, int i12, Charset charset) {
        ObjectUtil.checkNotNull(byteBuf, "buf");
        ObjectUtil.checkNotNull(charset, "charset");
        int i13 = byteBuf.readerIndex() + byteBuf.readableBytes();
        if (i11 < 0 || i12 < 0 || i11 > i13 - i12) {
            throw new IndexOutOfBoundsException("index: " + i11 + " length: " + i12);
        }
        if (charset.equals(CharsetUtil.UTF_8)) {
            return isUtf8(byteBuf, i11, i12);
        }
        if (charset.equals(CharsetUtil.US_ASCII)) {
            return isAscii(byteBuf, i11, i12);
        }
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CharsetDecoder charsetDecoderDecoder = CharsetUtil.decoder(charset, codingErrorAction, codingErrorAction);
        try {
            if (byteBuf.nioBufferCount() == 1) {
                charsetDecoderDecoder.decode(byteBuf.nioBuffer(i11, i12));
            } else {
                ByteBuf byteBufHeapBuffer = byteBuf.alloc().heapBuffer(i12);
                try {
                    byteBufHeapBuffer.writeBytes(byteBuf, i11, i12);
                    charsetDecoderDecoder.decode(byteBufHeapBuffer.internalNioBuffer(byteBufHeapBuffer.readerIndex(), i12));
                } finally {
                    byteBufHeapBuffer.release();
                }
            }
            return true;
        } catch (CharacterCodingException unused) {
            return false;
        }
    }

    public static String prettyHexDump(ByteBuf byteBuf, int i11, int i12) {
        return HexUtil.prettyHexDump(byteBuf, i11, i12);
    }

    public static int reserveAndWriteUtf8(ByteBuf byteBuf, CharSequence charSequence, int i11, int i12, int i13) {
        return reserveAndWriteUtf8Seq(byteBuf, checkCharSequenceBounds(charSequence, i11, i12), i11, i12, i13);
    }

    public static int utf8Bytes(CharSequence charSequence, int i11, int i12) {
        return utf8ByteCount(checkCharSequenceBounds(charSequence, i11, i12), i11, i12);
    }

    public static int utf8MaxBytes(CharSequence charSequence) {
        return utf8MaxBytes(charSequence.length());
    }

    public static byte[] getBytes(ByteBuf byteBuf, int i11, int i12, boolean z11) {
        int iCapacity = byteBuf.capacity();
        if (!MathUtil.isOutOfBounds(i11, i12, iCapacity)) {
            if (!byteBuf.hasArray()) {
                byte[] bArrAllocateUninitializedArray = PlatformDependent.allocateUninitializedArray(i12);
                byteBuf.getBytes(i11, bArrAllocateUninitializedArray);
                return bArrAllocateUninitializedArray;
            }
            if (!z11 && i11 == 0 && i12 == iCapacity) {
                return byteBuf.array();
            }
            int iArrayOffset = byteBuf.arrayOffset() + i11;
            return Arrays.copyOfRange(byteBuf.array(), iArrayOffset, i12 + iArrayOffset);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i11 + ") <= start + length(" + i12 + ") <= buf.capacity(" + iCapacity + ')');
    }

    public static String hexDump(byte[] bArr) {
        return hexDump(bArr, 0, bArr.length);
    }

    public static int writeAscii(ByteBuf byteBuf, CharSequence charSequence) {
        int length = charSequence.length();
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            byteBuf.writeBytes(asciiString.array(), asciiString.arrayOffset(), length);
            return length;
        }
        while (true) {
            if (byteBuf instanceof WrappedCompositeByteBuf) {
                byteBuf = byteBuf.unwrap();
            } else {
                if (byteBuf instanceof AbstractByteBuf) {
                    AbstractByteBuf abstractByteBuf = (AbstractByteBuf) byteBuf;
                    abstractByteBuf.ensureWritable0(length);
                    int iWriteAscii = writeAscii(abstractByteBuf, abstractByteBuf.writerIndex, charSequence, length);
                    abstractByteBuf.writerIndex += iWriteAscii;
                    return iWriteAscii;
                }
                if (byteBuf instanceof WrappedByteBuf) {
                    byteBuf = byteBuf.unwrap();
                } else {
                    byte[] bytes = charSequence.toString().getBytes(CharsetUtil.US_ASCII);
                    byteBuf.writeBytes(bytes);
                    return bytes.length;
                }
            }
        }
    }

    public static int writeUtf8(ByteBuf byteBuf, CharSequence charSequence) {
        int length = charSequence.length();
        return reserveAndWriteUtf8Seq(byteBuf, charSequence, 0, length, utf8MaxBytes(length));
    }

    public static String hexDump(byte[] bArr, int i11, int i12) {
        return HexUtil.hexDump(bArr, i11, i12);
    }

    static void readBytes(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer, int i11, int i12, OutputStream outputStream) throws IOException {
        if (byteBuffer.hasArray()) {
            outputStream.write(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), i12);
            return;
        }
        int iMin = Math.min(i12, 8192);
        byteBuffer.clear().position(i11);
        if (i12 > 1024 && byteBufAllocator.isDirectBufferPooled()) {
            ByteBuf byteBufHeapBuffer = byteBufAllocator.heapBuffer(iMin);
            try {
                getBytes(byteBuffer, byteBufHeapBuffer.array(), byteBufHeapBuffer.arrayOffset(), iMin, outputStream, i12);
                return;
            } finally {
                byteBufHeapBuffer.release();
            }
        }
        getBytes(byteBuffer, threadLocalTempArray(iMin), 0, iMin, outputStream, i12);
    }

    public static int writeUtf8(ByteBuf byteBuf, CharSequence charSequence, int i11, int i12) {
        checkCharSequenceBounds(charSequence, i11, i12);
        return reserveAndWriteUtf8Seq(byteBuf, charSequence, i11, i12, utf8MaxBytes(i12 - i11));
    }

    private static final class HexUtil {
        private static final char[] BYTE2CHAR = new char[256];
        private static final char[] HEXDUMP_TABLE = new char[1024];
        private static final String[] HEXPADDING = new String[16];
        private static final String[] HEXDUMP_ROWPREFIXES = new String[4096];
        private static final String[] BYTE2HEX = new String[256];
        private static final String[] BYTEPADDING = new String[16];

        static {
            char[] charArray = "0123456789abcdef".toCharArray();
            int i11 = 0;
            for (int i12 = 0; i12 < 256; i12++) {
                char[] cArr = HEXDUMP_TABLE;
                int i13 = i12 << 1;
                cArr[i13] = charArray[(i12 >>> 4) & 15];
                cArr[i13 + 1] = charArray[i12 & 15];
            }
            int i14 = 0;
            while (true) {
                String[] strArr = HEXPADDING;
                if (i14 >= strArr.length) {
                    break;
                }
                int length = strArr.length - i14;
                StringBuilder sb2 = new StringBuilder(length * 3);
                for (int i15 = 0; i15 < length; i15++) {
                    sb2.append("   ");
                }
                HEXPADDING[i14] = sb2.toString();
                i14++;
            }
            int i16 = 0;
            while (true) {
                String[] strArr2 = HEXDUMP_ROWPREFIXES;
                if (i16 >= strArr2.length) {
                    break;
                }
                StringBuilder sb3 = new StringBuilder(12);
                sb3.append(StringUtil.NEWLINE);
                sb3.append(Long.toHexString((((long) (i16 << 4)) & 4294967295L) | 4294967296L));
                sb3.setCharAt(sb3.length() - 9, '|');
                sb3.append('|');
                strArr2[i16] = sb3.toString();
                i16++;
            }
            int i17 = 0;
            while (true) {
                String[] strArr3 = BYTE2HEX;
                if (i17 >= strArr3.length) {
                    break;
                }
                strArr3[i17] = ' ' + StringUtil.byteToHexStringPadded(i17);
                i17++;
            }
            int i18 = 0;
            while (true) {
                String[] strArr4 = BYTEPADDING;
                if (i18 >= strArr4.length) {
                    break;
                }
                int length2 = strArr4.length - i18;
                StringBuilder sb4 = new StringBuilder(length2);
                for (int i19 = 0; i19 < length2; i19++) {
                    sb4.append(' ');
                }
                BYTEPADDING[i18] = sb4.toString();
                i18++;
            }
            while (true) {
                char[] cArr2 = BYTE2CHAR;
                if (i11 >= cArr2.length) {
                    return;
                }
                if (i11 <= 31 || i11 >= 127) {
                    cArr2[i11] = '.';
                } else {
                    cArr2[i11] = (char) i11;
                }
                i11++;
            }
        }

        private HexUtil() {
        }

        private static void appendHexDumpRowPrefix(StringBuilder sb2, int i11, int i12) {
            String[] strArr = HEXDUMP_ROWPREFIXES;
            if (i11 < strArr.length) {
                sb2.append(strArr[i11]);
                return;
            }
            sb2.append(StringUtil.NEWLINE);
            sb2.append(Long.toHexString((((long) i12) & 4294967295L) | 4294967296L));
            sb2.setCharAt(sb2.length() - 9, '|');
            sb2.append('|');
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void appendPrettyHexDump(StringBuilder sb2, ByteBuf byteBuf, int i11, int i12) {
            if (MathUtil.isOutOfBounds(i11, i12, byteBuf.capacity())) {
                throw new IndexOutOfBoundsException("expected: 0 <= offset(" + i11 + ") <= offset + length(" + i12 + ") <= buf.capacity(" + byteBuf.capacity() + ')');
            }
            if (i12 == 0) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("         +-------------------------------------------------+");
            String str = StringUtil.NEWLINE;
            sb3.append(str);
            sb3.append("         |  0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f |");
            sb3.append(str);
            sb3.append("+--------+-------------------------------------------------+----------------+");
            sb2.append(sb3.toString());
            int i13 = i12 >>> 4;
            int i14 = i12 & 15;
            for (int i15 = 0; i15 < i13; i15++) {
                int i16 = (i15 << 4) + i11;
                appendHexDumpRowPrefix(sb2, i15, i16);
                int i17 = i16 + 16;
                for (int i18 = i16; i18 < i17; i18++) {
                    sb2.append(BYTE2HEX[byteBuf.getUnsignedByte(i18)]);
                }
                sb2.append(" |");
                while (i16 < i17) {
                    sb2.append(BYTE2CHAR[byteBuf.getUnsignedByte(i16)]);
                    i16++;
                }
                sb2.append('|');
            }
            if (i14 != 0) {
                int i19 = (i13 << 4) + i11;
                appendHexDumpRowPrefix(sb2, i13, i19);
                int i21 = i19 + i14;
                for (int i22 = i19; i22 < i21; i22++) {
                    sb2.append(BYTE2HEX[byteBuf.getUnsignedByte(i22)]);
                }
                sb2.append(HEXPADDING[i14]);
                sb2.append(" |");
                while (i19 < i21) {
                    sb2.append(BYTE2CHAR[byteBuf.getUnsignedByte(i19)]);
                    i19++;
                }
                sb2.append(BYTEPADDING[i14]);
                sb2.append('|');
            }
            sb2.append(StringUtil.NEWLINE + "+--------+-------------------------------------------------+----------------+");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(ByteBuf byteBuf, int i11, int i12) {
            ObjectUtil.checkPositiveOrZero(i12, Name.LENGTH);
            if (i12 == 0) {
                return "";
            }
            int i13 = i11 + i12;
            char[] cArr = new char[i12 << 1];
            int i14 = 0;
            while (i11 < i13) {
                System.arraycopy(HEXDUMP_TABLE, byteBuf.getUnsignedByte(i11) << 1, cArr, i14, 2);
                i11++;
                i14 += 2;
            }
            return new String(cArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String prettyHexDump(ByteBuf byteBuf, int i11, int i12) {
            if (i12 == 0) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder(((i12 / 16) + ((i12 & 15) == 0 ? 0 : 1) + 4) * 80);
            appendPrettyHexDump(sb2, byteBuf, i11, i12);
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String hexDump(byte[] bArr, int i11, int i12) {
            ObjectUtil.checkPositiveOrZero(i12, Name.LENGTH);
            if (i12 == 0) {
                return "";
            }
            int i13 = i11 + i12;
            char[] cArr = new char[i12 << 1];
            int i14 = 0;
            while (i11 < i13) {
                System.arraycopy(HEXDUMP_TABLE, (bArr[i11] & 255) << 1, cArr, i14, 2);
                i11++;
                i14 += 2;
            }
            return new String(cArr);
        }
    }

    public static void copy(AsciiString asciiString, int i11, ByteBuf byteBuf, int i12) {
        if (!MathUtil.isOutOfBounds(i11, i12, asciiString.length())) {
            ((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "dst")).writeBytes(asciiString.array(), i11 + asciiString.arrayOffset(), i12);
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= srcIdx(" + i11 + ") <= srcIdx + length(" + i12 + ") <= srcLen(" + asciiString.length() + ')');
    }

    public static boolean equals(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i11 = byteBuf.readableBytes();
        if (i11 != byteBuf2.readableBytes()) {
            return false;
        }
        return equals(byteBuf, byteBuf.readerIndex(), byteBuf2, byteBuf2.readerIndex(), i11);
    }

    public static int indexOf(ByteBuf byteBuf, int i11, int i12, byte b11) {
        if (i11 <= i12) {
            return firstIndexOf(byteBuf, i11, i12, b11);
        }
        return lastIndexOf(byteBuf, i11, i12, b11);
    }

    static int writeUtf8(AbstractByteBuf abstractByteBuf, int i11, CharSequence charSequence, int i12) {
        return writeUtf8(abstractByteBuf, i11, charSequence, 0, i12);
    }

    static int writeUtf8(AbstractByteBuf abstractByteBuf, int i11, CharSequence charSequence, int i12, int i13) {
        int iWriteUtf8Surrogate = i11;
        while (true) {
            if (i12 >= i13) {
                break;
            }
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt < 128) {
                abstractByteBuf._setByte(iWriteUtf8Surrogate, (byte) cCharAt);
                iWriteUtf8Surrogate++;
            } else if (cCharAt < 2048) {
                int i14 = iWriteUtf8Surrogate + 1;
                abstractByteBuf._setByte(iWriteUtf8Surrogate, (byte) ((cCharAt >> 6) | BR.speedTagValue));
                iWriteUtf8Surrogate = i14 + 1;
                abstractByteBuf._setByte(i14, (byte) ((cCharAt & '?') | 128));
            } else if (StringUtil.isSurrogate(cCharAt)) {
                if (Character.isHighSurrogate(cCharAt)) {
                    i12++;
                    if (i12 == i13) {
                        abstractByteBuf._setByte(iWriteUtf8Surrogate, 63);
                        iWriteUtf8Surrogate++;
                        break;
                    }
                    iWriteUtf8Surrogate = writeUtf8Surrogate(abstractByteBuf, iWriteUtf8Surrogate, cCharAt, charSequence.charAt(i12));
                } else {
                    abstractByteBuf._setByte(iWriteUtf8Surrogate, 63);
                    iWriteUtf8Surrogate++;
                }
            } else {
                int i15 = iWriteUtf8Surrogate + 1;
                abstractByteBuf._setByte(iWriteUtf8Surrogate, (byte) ((cCharAt >> '\f') | BR.visible));
                int i16 = i15 + 1;
                abstractByteBuf._setByte(i15, (byte) ((63 & (cCharAt >> 6)) | 128));
                abstractByteBuf._setByte(i16, (byte) ((cCharAt & '?') | 128));
                iWriteUtf8Surrogate = i16 + 1;
            }
            i12++;
        }
        return iWriteUtf8Surrogate - i11;
    }

    private static void getBytes(ByteBuffer byteBuffer, byte[] bArr, int i11, int i12, OutputStream outputStream, int i13) throws IOException {
        do {
            int iMin = Math.min(i12, i13);
            byteBuffer.get(bArr, i11, iMin);
            outputStream.write(bArr, i11, iMin);
            i13 -= iMin;
        } while (i13 > 0);
    }

    static int writeAscii(AbstractByteBuf abstractByteBuf, int i11, CharSequence charSequence, int i12) {
        int i13 = 0;
        while (i13 < i12) {
            abstractByteBuf._setByte(i11, AsciiString.c2b(charSequence.charAt(i13)));
            i13++;
            i11++;
        }
        return i12;
    }
}
