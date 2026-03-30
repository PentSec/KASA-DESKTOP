package io.netty.buffer;

import androidx.core.view.ViewCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractByteBuf extends ByteBuf {
    private static final String LEGACY_PROP_CHECK_ACCESSIBLE = "io.netty.buffer.bytebuf.checkAccessible";
    private static final String PROP_CHECK_ACCESSIBLE = "io.netty.buffer.checkAccessible";
    private static final String PROP_CHECK_BOUNDS = "io.netty.buffer.checkBounds";
    static final boolean checkAccessible;
    private static final boolean checkBounds;
    static final ResourceLeakDetector<ByteBuf> leakDetector;
    private static final InternalLogger logger;
    private int markedReaderIndex;
    private int markedWriterIndex;
    private int maxCapacity;
    int readerIndex;
    int writerIndex;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) AbstractByteBuf.class);
        logger = internalLoggerFactory;
        if (SystemPropertyUtil.contains(PROP_CHECK_ACCESSIBLE)) {
            checkAccessible = SystemPropertyUtil.getBoolean(PROP_CHECK_ACCESSIBLE, true);
        } else {
            checkAccessible = SystemPropertyUtil.getBoolean(LEGACY_PROP_CHECK_ACCESSIBLE, true);
        }
        boolean z11 = SystemPropertyUtil.getBoolean(PROP_CHECK_BOUNDS, true);
        checkBounds = z11;
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-D{}: {}", PROP_CHECK_ACCESSIBLE, Boolean.valueOf(checkAccessible));
            internalLoggerFactory.debug("-D{}: {}", PROP_CHECK_BOUNDS, Boolean.valueOf(z11));
        }
        leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ByteBuf.class);
    }

    protected AbstractByteBuf(int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "maxCapacity");
        this.maxCapacity = i11;
    }

    private static void checkIndexBounds(int i11, int i12, int i13) {
        if (i11 < 0 || i11 > i12 || i12 > i13) {
            throw new IndexOutOfBoundsException(String.format("readerIndex: %d, writerIndex: %d (expected: 0 <= readerIndex <= writerIndex <= capacity(%d))", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)));
        }
    }

    private static void checkRangeBounds(String str, int i11, int i12, int i13) {
        if (MathUtil.isOutOfBounds(i11, i12, i13)) {
            throw new IndexOutOfBoundsException(String.format("%s: %d, length: %d (expected: range(0, %d))", str, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)));
        }
    }

    private static void checkReadableBounds(ByteBuf byteBuf, int i11) {
        if (i11 > byteBuf.readableBytes()) {
            throw new IndexOutOfBoundsException(String.format("length(%d) exceeds src.readableBytes(%d) where src is: %s", Integer.valueOf(i11), Integer.valueOf(byteBuf.readableBytes()), byteBuf));
        }
    }

    private void checkReadableBytes0(int i11) {
        ensureAccessible();
        if (checkBounds && this.readerIndex > this.writerIndex - i11) {
            throw new IndexOutOfBoundsException(String.format("readerIndex(%d) + length(%d) exceeds writerIndex(%d): %s", Integer.valueOf(this.readerIndex), Integer.valueOf(i11), Integer.valueOf(this.writerIndex), this));
        }
    }

    private int firstIndexOf(int i11, int i12, byte b11) {
        int iMax = Math.max(i11, 0);
        if (iMax < i12 && capacity() != 0) {
            checkIndex(iMax, i12 - iMax);
            while (iMax < i12) {
                if (_getByte(iMax) == b11) {
                    return iMax;
                }
                iMax++;
            }
        }
        return -1;
    }

    private int lastIndexOf(int i11, int i12, byte b11) {
        int iMin = Math.min(i11, capacity());
        if (iMin >= 0 && capacity() != 0) {
            checkIndex(i12, iMin - i12);
            for (int i13 = iMin - 1; i13 >= i12; i13--) {
                if (_getByte(i13) == b11) {
                    return i13;
                }
            }
        }
        return -1;
    }

    private int setCharSequence0(int i11, CharSequence charSequence, Charset charset, boolean z11) {
        if (charset.equals(CharsetUtil.UTF_8)) {
            int iUtf8MaxBytes = ByteBufUtil.utf8MaxBytes(charSequence);
            if (z11) {
                ensureWritable0(iUtf8MaxBytes);
                checkIndex0(i11, iUtf8MaxBytes);
            } else {
                checkIndex(i11, iUtf8MaxBytes);
            }
            return ByteBufUtil.writeUtf8(this, i11, charSequence, charSequence.length());
        }
        if (!charset.equals(CharsetUtil.US_ASCII) && !charset.equals(CharsetUtil.ISO_8859_1)) {
            byte[] bytes = charSequence.toString().getBytes(charset);
            if (z11) {
                ensureWritable0(bytes.length);
            }
            setBytes(i11, bytes);
            return bytes.length;
        }
        int length = charSequence.length();
        if (z11) {
            ensureWritable0(length);
            checkIndex0(i11, length);
        } else {
            checkIndex(i11, length);
        }
        return ByteBufUtil.writeAscii(this, i11, charSequence, length);
    }

    protected abstract byte _getByte(int i11);

    protected abstract int _getInt(int i11);

    protected abstract int _getIntLE(int i11);

    protected abstract long _getLong(int i11);

    protected abstract long _getLongLE(int i11);

    protected abstract short _getShort(int i11);

    protected abstract short _getShortLE(int i11);

    protected abstract int _getUnsignedMedium(int i11);

    protected abstract int _getUnsignedMediumLE(int i11);

    protected abstract void _setByte(int i11, int i12);

    protected abstract void _setInt(int i11, int i12);

    protected abstract void _setIntLE(int i11, int i12);

    protected abstract void _setLong(int i11, long j11);

    protected abstract void _setLongLE(int i11, long j11);

    protected abstract void _setMedium(int i11, int i12);

    protected abstract void _setMediumLE(int i11, int i12);

    protected abstract void _setShort(int i11, int i12);

    protected abstract void _setShortLE(int i11, int i12);

    protected final void adjustMarkers(int i11) {
        int i12 = this.markedReaderIndex;
        if (i12 > i11) {
            this.markedReaderIndex = i12 - i11;
            this.markedWriterIndex -= i11;
            return;
        }
        this.markedReaderIndex = 0;
        int i13 = this.markedWriterIndex;
        if (i13 <= i11) {
            this.markedWriterIndex = 0;
        } else {
            this.markedWriterIndex = i13 - i11;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf asReadOnly() {
        return isReadOnly() ? this : Unpooled.unmodifiableBuffer(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(byte b11) {
        return bytesBefore(readerIndex(), readableBytes(), b11);
    }

    protected final void checkDstIndex(int i11, int i12, int i13, int i14) {
        checkIndex(i11, i12);
        if (checkBounds) {
            checkRangeBounds("dstIndex", i13, i12, i14);
        }
    }

    protected final void checkIndex(int i11) {
        checkIndex(i11, 1);
    }

    final void checkIndex0(int i11, int i12) {
        if (checkBounds) {
            checkRangeBounds(FirebaseAnalytics.Param.INDEX, i11, i12, capacity());
        }
    }

    protected final void checkNewCapacity(int i11) {
        ensureAccessible();
        if (checkBounds) {
            if (i11 < 0 || i11 > maxCapacity()) {
                throw new IllegalArgumentException("newCapacity: " + i11 + " (expected: 0-" + maxCapacity() + ')');
            }
        }
    }

    protected final void checkReadableBytes(int i11) {
        checkReadableBytes0(ObjectUtil.checkPositiveOrZero(i11, "minimumReadableBytes"));
    }

    protected final void checkSrcIndex(int i11, int i12, int i13, int i14) {
        checkIndex(i11, i12);
        if (checkBounds) {
            checkRangeBounds("srcIndex", i13, i12, i14);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf clear() {
        this.writerIndex = 0;
        this.readerIndex = 0;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy() {
        return copy(this.readerIndex, readableBytes());
    }

    final void discardMarks() {
        this.markedWriterIndex = 0;
        this.markedReaderIndex = 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        int i11 = this.readerIndex;
        if (i11 == 0) {
            ensureAccessible();
            return this;
        }
        int i12 = this.writerIndex;
        if (i11 != i12) {
            setBytes(0, this, i11, i12 - i11);
            int i13 = this.writerIndex;
            int i14 = this.readerIndex;
            this.writerIndex = i13 - i14;
            adjustMarkers(i14);
            this.readerIndex = 0;
        } else {
            ensureAccessible();
            adjustMarkers(this.readerIndex);
            this.readerIndex = 0;
            this.writerIndex = 0;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardSomeReadBytes() {
        int i11 = this.readerIndex;
        if (i11 > 0) {
            if (i11 == this.writerIndex) {
                ensureAccessible();
                adjustMarkers(this.readerIndex);
                this.readerIndex = 0;
                this.writerIndex = 0;
                return this;
            }
            if (i11 >= (capacity() >>> 1)) {
                int i12 = this.readerIndex;
                setBytes(0, this, i12, this.writerIndex - i12);
                int i13 = this.writerIndex;
                int i14 = this.readerIndex;
                this.writerIndex = i13 - i14;
                adjustMarkers(i14);
                this.readerIndex = 0;
                return this;
            }
        }
        ensureAccessible();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        ensureAccessible();
        return new UnpooledDuplicatedByteBuf(this);
    }

    protected final void ensureAccessible() {
        if (checkAccessible && !isAccessible()) {
            throw new IllegalReferenceCountException(0);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf ensureWritable(int i11) {
        ensureWritable0(ObjectUtil.checkPositiveOrZero(i11, "minWritableBytes"));
        return this;
    }

    final void ensureWritable0(int i11) {
        int iWriterIndex = writerIndex();
        int i12 = iWriterIndex + i11;
        if (i12 <= capacity()) {
            ensureAccessible();
        } else {
            if (checkBounds && i12 > this.maxCapacity) {
                ensureAccessible();
                throw new IndexOutOfBoundsException(String.format("writerIndex(%d) + minWritableBytes(%d) exceeds maxCapacity(%d): %s", Integer.valueOf(iWriterIndex), Integer.valueOf(i11), Integer.valueOf(this.maxCapacity), this));
            }
            int iMaxFastWritableBytes = maxFastWritableBytes();
            capacity(iMaxFastWritableBytes >= i11 ? iWriterIndex + iMaxFastWritableBytes : alloc().calculateNewCapacity(i12, this.maxCapacity));
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ByteBuf) && ByteBufUtil.equals(this, (ByteBuf) obj));
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteAsc0(this.readerIndex, this.writerIndex, byteProcessor);
        } catch (Exception e11) {
            PlatformDependent.throwException(e11);
            return -1;
        }
    }

    int forEachByteAsc0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        while (i11 < i12) {
            if (!byteProcessor.process(_getByte(i11))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteDesc0(this.writerIndex - 1, this.readerIndex, byteProcessor);
        } catch (Exception e11) {
            PlatformDependent.throwException(e11);
            return -1;
        }
    }

    int forEachByteDesc0(int i11, int i12, ByteProcessor byteProcessor) throws Exception {
        while (i11 >= i12) {
            if (!byteProcessor.process(_getByte(i11))) {
                return i11;
            }
            i11--;
        }
        return -1;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean getBoolean(int i11) {
        return getByte(i11) != 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte getByte(int i11) {
        checkIndex(i11);
        return _getByte(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, byte[] bArr) {
        getBytes(i11, bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public char getChar(int i11) {
        return (char) getShort(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public CharSequence getCharSequence(int i11, int i12, Charset charset) {
        return (CharsetUtil.US_ASCII.equals(charset) || CharsetUtil.ISO_8859_1.equals(charset)) ? new AsciiString(ByteBufUtil.getBytes(this, i11, i12, true), false) : toString(i11, i12, charset);
    }

    @Override // io.netty.buffer.ByteBuf
    public double getDouble(int i11) {
        return Double.longBitsToDouble(getLong(i11));
    }

    @Override // io.netty.buffer.ByteBuf
    public float getFloat(int i11) {
        return Float.intBitsToFloat(getInt(i11));
    }

    @Override // io.netty.buffer.ByteBuf
    public int getInt(int i11) {
        checkIndex(i11, 4);
        return _getInt(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getIntLE(int i11) {
        checkIndex(i11, 4);
        return _getIntLE(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getLong(int i11) {
        checkIndex(i11, 8);
        return _getLong(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getLongLE(int i11) {
        checkIndex(i11, 8);
        return _getLongLE(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getMedium(int i11) {
        int unsignedMedium = getUnsignedMedium(i11);
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | ViewCompat.MEASURED_STATE_MASK : unsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getMediumLE(int i11) {
        int unsignedMediumLE = getUnsignedMediumLE(i11);
        return (8388608 & unsignedMediumLE) != 0 ? unsignedMediumLE | ViewCompat.MEASURED_STATE_MASK : unsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public short getShort(int i11) {
        checkIndex(i11, 2);
        return _getShort(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public short getShortLE(int i11) {
        checkIndex(i11, 2);
        return _getShortLE(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public short getUnsignedByte(int i11) {
        return (short) (getByte(i11) & 255);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedInt(int i11) {
        return ((long) getInt(i11)) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedIntLE(int i11) {
        return ((long) getIntLE(i11)) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i11) {
        checkIndex(i11, 3);
        return _getUnsignedMedium(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i11) {
        checkIndex(i11, 3);
        return _getUnsignedMediumLE(i11);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShort(int i11) {
        return getShort(i11) & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShortLE(int i11) {
        return getShortLE(i11) & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int hashCode() {
        return ByteBufUtil.hashCode(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public int indexOf(int i11, int i12, byte b11) {
        return i11 <= i12 ? firstIndexOf(i11, i12, b11) : lastIndexOf(i11, i12, b11);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadOnly() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable() {
        return this.writerIndex > this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return capacity() > this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markReaderIndex() {
        this.markedReaderIndex = this.readerIndex;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markWriterIndex() {
        this.markedWriterIndex = this.writerIndex;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return this.maxCapacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxWritableBytes() {
        return maxCapacity() - this.writerIndex;
    }

    protected SwappedByteBuf newSwappedByteBuf() {
        return new SwappedByteBuf(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer() {
        return nioBuffer(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf order(ByteOrder byteOrder) {
        if (byteOrder == order()) {
            return this;
        }
        ObjectUtil.checkNotNull(byteOrder, "endianness");
        return newSwappedByteBuf();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean readBoolean() {
        return readByte() != 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte readByte() {
        checkReadableBytes0(1);
        int i11 = this.readerIndex;
        byte b_getByte = _getByte(i11);
        this.readerIndex = i11 + 1;
        return b_getByte;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(int i11) {
        checkReadableBytes(i11);
        if (i11 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBuf byteBufBuffer = alloc().buffer(i11, this.maxCapacity);
        byteBufBuffer.writeBytes(this, this.readerIndex, i11);
        this.readerIndex += i11;
        return byteBufBuffer;
    }

    @Override // io.netty.buffer.ByteBuf
    public char readChar() {
        return (char) readShort();
    }

    @Override // io.netty.buffer.ByteBuf
    public CharSequence readCharSequence(int i11, Charset charset) {
        CharSequence charSequence = getCharSequence(this.readerIndex, i11, charset);
        this.readerIndex += i11;
        return charSequence;
    }

    @Override // io.netty.buffer.ByteBuf
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // io.netty.buffer.ByteBuf
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // io.netty.buffer.ByteBuf
    public int readInt() {
        checkReadableBytes0(4);
        int i_getInt = _getInt(this.readerIndex);
        this.readerIndex += 4;
        return i_getInt;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readIntLE() {
        checkReadableBytes0(4);
        int i_getIntLE = _getIntLE(this.readerIndex);
        this.readerIndex += 4;
        return i_getIntLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readLong() {
        checkReadableBytes0(8);
        long j_getLong = _getLong(this.readerIndex);
        this.readerIndex += 8;
        return j_getLong;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readLongLE() {
        checkReadableBytes0(8);
        long j_getLongLE = _getLongLE(this.readerIndex);
        this.readerIndex += 8;
        return j_getLongLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readMedium() {
        int unsignedMedium = readUnsignedMedium();
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | ViewCompat.MEASURED_STATE_MASK : unsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readMediumLE() {
        int unsignedMediumLE = readUnsignedMediumLE();
        return (8388608 & unsignedMediumLE) != 0 ? unsignedMediumLE | ViewCompat.MEASURED_STATE_MASK : unsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readRetainedSlice(int i11) {
        checkReadableBytes(i11);
        ByteBuf byteBufRetainedSlice = retainedSlice(this.readerIndex, i11);
        this.readerIndex += i11;
        return byteBufRetainedSlice;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readShort() {
        checkReadableBytes0(2);
        short s_getShort = _getShort(this.readerIndex);
        this.readerIndex += 2;
        return s_getShort;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readShortLE() {
        checkReadableBytes0(2);
        short s_getShortLE = _getShortLE(this.readerIndex);
        this.readerIndex += 2;
        return s_getShortLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readSlice(int i11) {
        checkReadableBytes(i11);
        ByteBuf byteBufSlice = slice(this.readerIndex, i11);
        this.readerIndex += i11;
        return byteBufSlice;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readUnsignedByte() {
        return (short) (readByte() & 255);
    }

    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedInt() {
        return ((long) readInt()) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedIntLE() {
        return ((long) readIntLE()) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMedium() {
        checkReadableBytes0(3);
        int i_getUnsignedMedium = _getUnsignedMedium(this.readerIndex);
        this.readerIndex += 3;
        return i_getUnsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMediumLE() {
        checkReadableBytes0(3);
        int i_getUnsignedMediumLE = _getUnsignedMediumLE(this.readerIndex);
        this.readerIndex += 3;
        return i_getUnsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShort() {
        return readShort() & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShortLE() {
        return readShortLE() & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readableBytes() {
        return this.writerIndex - this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readerIndex() {
        return this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetReaderIndex() {
        readerIndex(this.markedReaderIndex);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetWriterIndex() {
        writerIndex(this.markedWriterIndex);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return duplicate().retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice() {
        return slice().retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBoolean(int i11, boolean z11) {
        setByte(i11, z11 ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i11, int i12) {
        checkIndex(i11);
        _setByte(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, byte[] bArr) {
        setBytes(i11, bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setChar(int i11, int i12) {
        setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setCharSequence(int i11, CharSequence charSequence, Charset charset) {
        return setCharSequence0(i11, charSequence, charset, false);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setDouble(int i11, double d11) {
        setLong(i11, Double.doubleToRawLongBits(d11));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setFloat(int i11, float f11) {
        setInt(i11, Float.floatToRawIntBits(f11));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIndex(int i11, int i12) {
        if (checkBounds) {
            checkIndexBounds(i11, i12, capacity());
        }
        setIndex0(i11, i12);
        return this;
    }

    final void setIndex0(int i11, int i12) {
        this.readerIndex = i11;
        this.writerIndex = i12;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i11, int i12) {
        checkIndex(i11, 4);
        _setInt(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i11, int i12) {
        checkIndex(i11, 4);
        _setIntLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i11, long j11) {
        checkIndex(i11, 8);
        _setLong(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i11, long j11) {
        checkIndex(i11, 8);
        _setLongLE(i11, j11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i11, int i12) {
        checkIndex(i11, 3);
        _setMedium(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i11, int i12) {
        checkIndex(i11, 3);
        _setMediumLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i11, int i12) {
        checkIndex(i11, 2);
        _setShort(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i11, int i12) {
        checkIndex(i11, 2);
        _setShortLE(i11, i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setZero(int i11, int i12) {
        if (i12 == 0) {
            return this;
        }
        checkIndex(i11, i12);
        int i13 = i12 & 7;
        for (int i14 = i12 >>> 3; i14 > 0; i14--) {
            _setLong(i11, 0L);
            i11 += 8;
        }
        if (i13 == 4) {
            _setInt(i11, 0);
        } else if (i13 < 4) {
            while (i13 > 0) {
                _setByte(i11, 0);
                i11++;
                i13--;
            }
        } else {
            _setInt(i11, 0);
            int i15 = i11 + 4;
            for (int i16 = i13 - 4; i16 > 0; i16--) {
                _setByte(i15, 0);
                i15++;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf skipBytes(int i11) {
        checkReadableBytes(i11);
        this.readerIndex += i11;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice() {
        return slice(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString(Charset charset) {
        return toString(this.readerIndex, readableBytes(), charset);
    }

    protected final void trimIndicesToCapacity(int i11) {
        if (writerIndex() > i11) {
            setIndex0(Math.min(readerIndex(), i11), i11);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int writableBytes() {
        return capacity() - this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBoolean(boolean z11) {
        writeByte(z11 ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeByte(int i11) {
        ensureWritable0(1);
        int i12 = this.writerIndex;
        this.writerIndex = i12 + 1;
        _setByte(i12, i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr, int i11, int i12) {
        ensureWritable(i12);
        setBytes(this.writerIndex, bArr, i11, i12);
        this.writerIndex += i12;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeChar(int i11) {
        writeShort(i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        int charSequence0 = setCharSequence0(this.writerIndex, charSequence, charset, true);
        this.writerIndex += charSequence0;
        return charSequence0;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeDouble(double d11) {
        writeLong(Double.doubleToRawLongBits(d11));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeFloat(float f11) {
        writeInt(Float.floatToRawIntBits(f11));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeInt(int i11) {
        ensureWritable0(4);
        _setInt(this.writerIndex, i11);
        this.writerIndex += 4;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeIntLE(int i11) {
        ensureWritable0(4);
        _setIntLE(this.writerIndex, i11);
        this.writerIndex += 4;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLong(long j11) {
        ensureWritable0(8);
        _setLong(this.writerIndex, j11);
        this.writerIndex += 8;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLongLE(long j11) {
        ensureWritable0(8);
        _setLongLE(this.writerIndex, j11);
        this.writerIndex += 8;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMedium(int i11) {
        ensureWritable0(3);
        _setMedium(this.writerIndex, i11);
        this.writerIndex += 3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMediumLE(int i11) {
        ensureWritable0(3);
        _setMediumLE(this.writerIndex, i11);
        this.writerIndex += 3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShort(int i11) {
        ensureWritable0(2);
        _setShort(this.writerIndex, i11);
        this.writerIndex += 2;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShortLE(int i11) {
        ensureWritable0(2);
        _setShortLE(this.writerIndex, i11);
        this.writerIndex += 2;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeZero(int i11) {
        if (i11 == 0) {
            return this;
        }
        ensureWritable(i11);
        int i12 = this.writerIndex;
        checkIndex0(i12, i11);
        int i13 = i11 & 7;
        for (int i14 = i11 >>> 3; i14 > 0; i14--) {
            _setLong(i12, 0L);
            i12 += 8;
        }
        if (i13 == 4) {
            _setInt(i12, 0);
            i12 += 4;
        } else if (i13 < 4) {
            while (i13 > 0) {
                _setByte(i12, 0);
                i12++;
                i13--;
            }
        } else {
            _setInt(i12, 0);
            i12 += 4;
            for (int i15 = i13 - 4; i15 > 0; i15--) {
                _setByte(i12, 0);
                i12++;
            }
        }
        this.writerIndex = i12;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writerIndex() {
        return this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i11, byte b11) {
        checkReadableBytes(i11);
        return bytesBefore(readerIndex(), i11, b11);
    }

    protected final void checkIndex(int i11, int i12) {
        ensureAccessible();
        checkIndex0(i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf, java.lang.Comparable
    public int compareTo(ByteBuf byteBuf) {
        return ByteBufUtil.compare(this, byteBuf);
    }

    @Override // io.netty.buffer.ByteBuf
    public int ensureWritable(int i11, boolean z11) {
        ensureAccessible();
        ObjectUtil.checkPositiveOrZero(i11, "minWritableBytes");
        if (i11 <= writableBytes()) {
            return 0;
        }
        int iMaxCapacity = maxCapacity();
        int iWriterIndex = writerIndex();
        if (i11 <= iMaxCapacity - iWriterIndex) {
            int iMaxFastWritableBytes = maxFastWritableBytes();
            capacity(iMaxFastWritableBytes >= i11 ? iWriterIndex + iMaxFastWritableBytes : alloc().calculateNewCapacity(iWriterIndex + i11, iMaxCapacity));
            return 2;
        }
        if (!z11 || capacity() == iMaxCapacity) {
            return 1;
        }
        capacity(iMaxCapacity);
        return 3;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf) {
        getBytes(i11, byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable(int i11) {
        return this.writerIndex - this.readerIndex >= i11;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable(int i11) {
        return capacity() - this.writerIndex >= i11;
    }

    protected final void maxCapacity(int i11) {
        this.maxCapacity = i11;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readerIndex(int i11) {
        if (checkBounds) {
            checkIndexBounds(i11, this.writerIndex, capacity());
        }
        this.readerIndex = i11;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i11, int i12) {
        return slice(i11, i12).retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf) {
        setBytes(i11, byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice(int i11, int i12) {
        ensureAccessible();
        return new UnpooledSlicedByteBuf(this, i11, i12);
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString(int i11, int i12, Charset charset) {
        return ByteBufUtil.decodeString(this, i11, i12, charset);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writerIndex(int i11) {
        if (checkBounds) {
            checkIndexBounds(this.readerIndex, i11, capacity());
        }
        this.writerIndex = i11;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i11, ByteBuf byteBuf, int i12) {
        getBytes(i11, byteBuf, byteBuf.writerIndex(), i12);
        byteBuf.writerIndex(byteBuf.writerIndex() + i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i11, ByteBuf byteBuf, int i12) {
        checkIndex(i11, i12);
        ObjectUtil.checkNotNull(byteBuf, "src");
        if (checkBounds) {
            checkReadableBounds(byteBuf, i12);
        }
        setBytes(i11, byteBuf, byteBuf.readerIndex(), i12);
        byteBuf.readerIndex(byteBuf.readerIndex() + i12);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString() {
        if (refCnt() == 0) {
            return StringUtil.simpleClassName(this) + "(freed)";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append("(ridx: ");
        sb2.append(this.readerIndex);
        sb2.append(", widx: ");
        sb2.append(this.writerIndex);
        sb2.append(", cap: ");
        sb2.append(capacity());
        if (this.maxCapacity != Integer.MAX_VALUE) {
            sb2.append('/');
            sb2.append(this.maxCapacity);
        }
        ByteBuf byteBufUnwrap = unwrap();
        if (byteBufUnwrap != null) {
            sb2.append(", unwrapped: ");
            sb2.append(byteBufUnwrap);
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i11, int i12, byte b11) {
        int iIndexOf = indexOf(i11, i12 + i11, b11);
        if (iIndexOf < 0) {
            return -1;
        }
        return iIndexOf - i11;
    }

    protected final void checkDstIndex(int i11, int i12, int i13) {
        checkReadableBytes(i11);
        if (checkBounds) {
            checkRangeBounds("dstIndex", i12, i11, i13);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(int i11, int i12, ByteProcessor byteProcessor) {
        checkIndex(i11, i12);
        try {
            return forEachByteAsc0(i11, i12 + i11, byteProcessor);
        } catch (Exception e11) {
            PlatformDependent.throwException(e11);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i11, int i12, ByteProcessor byteProcessor) {
        checkIndex(i11, i12);
        try {
            return forEachByteDesc0((i12 + i11) - 1, i11, byteProcessor);
        } catch (Exception e11) {
            PlatformDependent.throwException(e11);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf) {
        writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr, int i11, int i12) {
        checkReadableBytes(i12);
        getBytes(this.readerIndex, bArr, i11, i12);
        this.readerIndex += i12;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i11) {
        if (checkBounds) {
            checkReadableBounds(byteBuf, i11);
        }
        writeBytes(byteBuf, byteBuf.readerIndex(), i11);
        byteBuf.readerIndex(byteBuf.readerIndex() + i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr) {
        readBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf) {
        readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i11, int i12) {
        ensureWritable(i12);
        setBytes(this.writerIndex, byteBuf, i11, i12);
        this.writerIndex += i12;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i11) {
        if (checkBounds && i11 > byteBuf.writableBytes()) {
            throw new IndexOutOfBoundsException(String.format("length(%d) exceeds dst.writableBytes(%d) where dst is: %s", Integer.valueOf(i11), Integer.valueOf(byteBuf.writableBytes()), byteBuf));
        }
        readBytes(byteBuf, byteBuf.writerIndex(), i11);
        byteBuf.writerIndex(byteBuf.writerIndex() + i11);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        ensureWritable0(iRemaining);
        setBytes(this.writerIndex, byteBuffer);
        this.writerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(InputStream inputStream, int i11) throws IOException {
        ensureWritable(i11);
        int bytes = setBytes(this.writerIndex, inputStream, i11);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i11, int i12) {
        checkReadableBytes(i12);
        getBytes(this.readerIndex, byteBuf, i11, i12);
        this.readerIndex += i12;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        ensureWritable(i11);
        int bytes = setBytes(this.writerIndex, scatteringByteChannel, i11);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(FileChannel fileChannel, long j11, int i11) throws IOException {
        ensureWritable(i11);
        int bytes = setBytes(this.writerIndex, fileChannel, j11, i11);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        checkReadableBytes(i11);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i11);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j11, int i11) throws IOException {
        checkReadableBytes(i11);
        int bytes = getBytes(this.readerIndex, fileChannel, j11, i11);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(OutputStream outputStream, int i11) throws IOException {
        checkReadableBytes(i11);
        getBytes(this.readerIndex, outputStream, i11);
        this.readerIndex += i11;
        return this;
    }
}
