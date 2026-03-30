package io.netty.buffer;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: loaded from: classes7.dex */
final class UnsafeByteBufUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean UNALIGNED = PlatformDependent.isUnaligned();
    private static final byte ZERO = 0;

    private UnsafeByteBufUtil() {
    }

    static ByteBuf copy(AbstractByteBuf abstractByteBuf, long j11, int i11, int i12) {
        abstractByteBuf.checkIndex(i11, i12);
        ByteBuf byteBufDirectBuffer = abstractByteBuf.alloc().directBuffer(i12, abstractByteBuf.maxCapacity());
        if (i12 != 0) {
            if (byteBufDirectBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(j11, byteBufDirectBuffer.memoryAddress(), i12);
                byteBufDirectBuffer.setIndex(0, i12);
            } else {
                byteBufDirectBuffer.writeBytes(abstractByteBuf, i11, i12);
            }
        }
        return byteBufDirectBuffer;
    }

    static byte getByte(long j11) {
        return PlatformDependent.getByte(j11);
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, ByteBuf byteBuf, int i12, int i13) {
        abstractByteBuf.checkIndex(i11, i13);
        ObjectUtil.checkNotNull(byteBuf, "dst");
        if (MathUtil.isOutOfBounds(i12, i13, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException("dstIndex: " + i12);
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(j11, byteBuf.memoryAddress() + ((long) i12), i13);
        } else if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(j11, byteBuf.array(), byteBuf.arrayOffset() + i12, i13);
        } else {
            byteBuf.setBytes(i12, abstractByteBuf, i11, i13);
        }
    }

    static int getInt(long j11) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j11 + 3) & 255) | (PlatformDependent.getByte(j11) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(1 + j11) & 255) << 16) | ((PlatformDependent.getByte(2 + j11) & 255) << 8);
        }
        int i11 = PlatformDependent.getInt(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i11 : Integer.reverseBytes(i11);
    }

    static int getIntLE(long j11) {
        if (!UNALIGNED) {
            return (PlatformDependent.getByte(j11 + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(j11) & 255) | ((PlatformDependent.getByte(1 + j11) & 255) << 8) | ((PlatformDependent.getByte(2 + j11) & 255) << 16);
        }
        int i11 = PlatformDependent.getInt(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i11) : i11;
    }

    static long getLong(long j11) {
        if (!UNALIGNED) {
            return (((long) PlatformDependent.getByte(j11 + 7)) & 255) | (((long) PlatformDependent.getByte(j11)) << 56) | ((((long) PlatformDependent.getByte(1 + j11)) & 255) << 48) | ((((long) PlatformDependent.getByte(2 + j11)) & 255) << 40) | ((((long) PlatformDependent.getByte(3 + j11)) & 255) << 32) | ((((long) PlatformDependent.getByte(4 + j11)) & 255) << 24) | ((((long) PlatformDependent.getByte(5 + j11)) & 255) << 16) | ((((long) PlatformDependent.getByte(6 + j11)) & 255) << 8);
        }
        long j12 = PlatformDependent.getLong(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j12 : Long.reverseBytes(j12);
    }

    static long getLongLE(long j11) {
        if (!UNALIGNED) {
            return (((long) PlatformDependent.getByte(j11 + 7)) << 56) | (((long) PlatformDependent.getByte(j11)) & 255) | ((((long) PlatformDependent.getByte(1 + j11)) & 255) << 8) | ((((long) PlatformDependent.getByte(2 + j11)) & 255) << 16) | ((((long) PlatformDependent.getByte(3 + j11)) & 255) << 24) | ((((long) PlatformDependent.getByte(4 + j11)) & 255) << 32) | ((((long) PlatformDependent.getByte(5 + j11)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(6 + j11))) << 48);
        }
        long j12 = PlatformDependent.getLong(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j12) : j12;
    }

    static short getShort(long j11) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j11 + 1) & 255) | (PlatformDependent.getByte(j11) << 8));
        }
        short s11 = PlatformDependent.getShort(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s11 : Short.reverseBytes(s11);
    }

    static short getShortLE(long j11) {
        if (!UNALIGNED) {
            return (short) ((PlatformDependent.getByte(j11 + 1) << 8) | (PlatformDependent.getByte(j11) & 255));
        }
        short s11 = PlatformDependent.getShort(j11);
        return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s11) : s11;
    }

    static int getUnsignedMedium(long j11) {
        int i11;
        int i12;
        if (UNALIGNED) {
            i11 = (PlatformDependent.getByte(j11) & 255) << 16;
            i12 = (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? PlatformDependent.getShort(j11 + 1) : Short.reverseBytes(PlatformDependent.getShort(j11 + 1))) & 65535;
        } else {
            i11 = ((PlatformDependent.getByte(j11) & 255) << 16) | ((PlatformDependent.getByte(1 + j11) & 255) << 8);
            i12 = PlatformDependent.getByte(j11 + 2) & 255;
        }
        return i12 | i11;
    }

    static int getUnsignedMediumLE(long j11) {
        int i11;
        int iReverseBytes;
        if (UNALIGNED) {
            i11 = PlatformDependent.getByte(j11) & 255;
            iReverseBytes = ((PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(PlatformDependent.getShort(j11 + 1)) : PlatformDependent.getShort(j11 + 1)) & 65535) << 8;
        } else {
            i11 = (PlatformDependent.getByte(j11) & 255) | ((PlatformDependent.getByte(1 + j11) & 255) << 8);
            iReverseBytes = (PlatformDependent.getByte(j11 + 2) & 255) << 16;
        }
        return iReverseBytes | i11;
    }

    static UnpooledUnsafeDirectByteBuf newUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, int i11, int i12) {
        return PlatformDependent.useDirectBufferNoCleaner() ? new UnpooledUnsafeNoCleanerDirectByteBuf(byteBufAllocator, i11, i12) : new UnpooledUnsafeDirectByteBuf(byteBufAllocator, i11, i12);
    }

    static void setByte(long j11, int i11) {
        PlatformDependent.putByte(j11, (byte) i11);
    }

    static int setBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, InputStream inputStream, int i12) throws IOException {
        abstractByteBuf.checkIndex(i11, i12);
        ByteBuf byteBufHeapBuffer = abstractByteBuf.alloc().heapBuffer(i12);
        try {
            byte[] bArrArray = byteBufHeapBuffer.array();
            int iArrayOffset = byteBufHeapBuffer.arrayOffset();
            int i13 = inputStream.read(bArrArray, iArrayOffset, i12);
            if (i13 > 0) {
                PlatformDependent.copyMemory(bArrArray, iArrayOffset, j11, i13);
            }
            return i13;
        } finally {
            byteBufHeapBuffer.release();
        }
    }

    static void setInt(long j11, int i11) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i11 = Integer.reverseBytes(i11);
            }
            PlatformDependent.putInt(j11, i11);
        } else {
            PlatformDependent.putByte(j11, (byte) (i11 >>> 24));
            PlatformDependent.putByte(1 + j11, (byte) (i11 >>> 16));
            PlatformDependent.putByte(2 + j11, (byte) (i11 >>> 8));
            PlatformDependent.putByte(j11 + 3, (byte) i11);
        }
    }

    static void setIntLE(long j11, int i11) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i11 = Integer.reverseBytes(i11);
            }
            PlatformDependent.putInt(j11, i11);
        } else {
            PlatformDependent.putByte(j11, (byte) i11);
            PlatformDependent.putByte(1 + j11, (byte) (i11 >>> 8));
            PlatformDependent.putByte(2 + j11, (byte) (i11 >>> 16));
            PlatformDependent.putByte(j11 + 3, (byte) (i11 >>> 24));
        }
    }

    static void setLong(long j11, long j12) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j12 = Long.reverseBytes(j12);
            }
            PlatformDependent.putLong(j11, j12);
            return;
        }
        PlatformDependent.putByte(j11, (byte) (j12 >>> 56));
        PlatformDependent.putByte(1 + j11, (byte) (j12 >>> 48));
        PlatformDependent.putByte(2 + j11, (byte) (j12 >>> 40));
        PlatformDependent.putByte(3 + j11, (byte) (j12 >>> 32));
        PlatformDependent.putByte(4 + j11, (byte) (j12 >>> 24));
        PlatformDependent.putByte(5 + j11, (byte) (j12 >>> 16));
        PlatformDependent.putByte(6 + j11, (byte) (j12 >>> 8));
        PlatformDependent.putByte(j11 + 7, (byte) j12);
    }

    static void setLongLE(long j11, long j12) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j12 = Long.reverseBytes(j12);
            }
            PlatformDependent.putLong(j11, j12);
            return;
        }
        PlatformDependent.putByte(j11, (byte) j12);
        PlatformDependent.putByte(1 + j11, (byte) (j12 >>> 8));
        PlatformDependent.putByte(2 + j11, (byte) (j12 >>> 16));
        PlatformDependent.putByte(3 + j11, (byte) (j12 >>> 24));
        PlatformDependent.putByte(4 + j11, (byte) (j12 >>> 32));
        PlatformDependent.putByte(5 + j11, (byte) (j12 >>> 40));
        PlatformDependent.putByte(6 + j11, (byte) (j12 >>> 48));
        PlatformDependent.putByte(j11 + 7, (byte) (j12 >>> 56));
    }

    static void setMedium(long j11, int i11) {
        PlatformDependent.putByte(j11, (byte) (i11 >>> 16));
        if (!UNALIGNED) {
            PlatformDependent.putByte(1 + j11, (byte) (i11 >>> 8));
            PlatformDependent.putByte(j11 + 2, (byte) i11);
            return;
        }
        long j12 = j11 + 1;
        short sReverseBytes = (short) i11;
        if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        PlatformDependent.putShort(j12, sReverseBytes);
    }

    static void setMediumLE(long j11, int i11) {
        PlatformDependent.putByte(j11, (byte) i11);
        if (!UNALIGNED) {
            PlatformDependent.putByte(1 + j11, (byte) (i11 >>> 8));
            PlatformDependent.putByte(j11 + 2, (byte) (i11 >>> 16));
            return;
        }
        long j12 = j11 + 1;
        short sReverseBytes = (short) (i11 >>> 8);
        if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        PlatformDependent.putShort(j12, sReverseBytes);
    }

    static void setShort(long j11, int i11) {
        if (!UNALIGNED) {
            PlatformDependent.putByte(j11, (byte) (i11 >>> 8));
            PlatformDependent.putByte(j11 + 1, (byte) i11);
        } else {
            short sReverseBytes = (short) i11;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(j11, sReverseBytes);
        }
    }

    static void setShortLE(long j11, int i11) {
        if (UNALIGNED) {
            PlatformDependent.putShort(j11, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i11) : (short) i11);
        } else {
            PlatformDependent.putByte(j11, (byte) i11);
            PlatformDependent.putByte(j11 + 1, (byte) (i11 >>> 8));
        }
    }

    private static void setSingleBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, ByteBuffer byteBuffer, int i12) {
        abstractByteBuf.checkIndex(i11, i12);
        int iLimit = byteBuffer.limit();
        for (int iPosition = byteBuffer.position(); iPosition < iLimit; iPosition++) {
            PlatformDependent.putByte(j11, byteBuffer.get(iPosition));
            j11++;
        }
        byteBuffer.position(iLimit);
    }

    static void setZero(byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return;
        }
        PlatformDependent.setMemory(bArr, i11, i12, (byte) 0);
    }

    static byte getByte(byte[] bArr, int i11) {
        return PlatformDependent.getByte(bArr, i11);
    }

    static void setByte(byte[] bArr, int i11, int i12) {
        PlatformDependent.putByte(bArr, i11, (byte) i12);
    }

    static void setZero(long j11, int i11) {
        if (i11 == 0) {
            return;
        }
        PlatformDependent.setMemory(j11, i11, (byte) 0);
    }

    static short getShort(byte[] bArr, int i11) {
        if (UNALIGNED) {
            short s11 = PlatformDependent.getShort(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? s11 : Short.reverseBytes(s11);
        }
        return (short) ((PlatformDependent.getByte(bArr, i11 + 1) & 255) | (PlatformDependent.getByte(bArr, i11) << 8));
    }

    static short getShortLE(byte[] bArr, int i11) {
        if (UNALIGNED) {
            short s11 = PlatformDependent.getShort(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes(s11) : s11;
        }
        return (short) ((PlatformDependent.getByte(bArr, i11 + 1) << 8) | (PlatformDependent.getByte(bArr, i11) & 255));
    }

    static void setMediumLE(byte[] bArr, int i11, int i12) {
        PlatformDependent.putByte(bArr, i11, (byte) i12);
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i11 + 1, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) (i12 >>> 8)) : (short) (i12 >>> 8));
        } else {
            PlatformDependent.putByte(bArr, i11 + 1, (byte) (i12 >>> 8));
            PlatformDependent.putByte(bArr, i11 + 2, (byte) (i12 >>> 16));
        }
    }

    static void setInt(byte[] bArr, int i11, int i12) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i12 = Integer.reverseBytes(i12);
            }
            PlatformDependent.putInt(bArr, i11, i12);
        } else {
            PlatformDependent.putByte(bArr, i11, (byte) (i12 >>> 24));
            PlatformDependent.putByte(bArr, i11 + 1, (byte) (i12 >>> 16));
            PlatformDependent.putByte(bArr, i11 + 2, (byte) (i12 >>> 8));
            PlatformDependent.putByte(bArr, i11 + 3, (byte) i12);
        }
    }

    static void setIntLE(byte[] bArr, int i11, int i12) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                i12 = Integer.reverseBytes(i12);
            }
            PlatformDependent.putInt(bArr, i11, i12);
        } else {
            PlatformDependent.putByte(bArr, i11, (byte) i12);
            PlatformDependent.putByte(bArr, i11 + 1, (byte) (i12 >>> 8));
            PlatformDependent.putByte(bArr, i11 + 2, (byte) (i12 >>> 16));
            PlatformDependent.putByte(bArr, i11 + 3, (byte) (i12 >>> 24));
        }
    }

    static void setShort(byte[] bArr, int i11, int i12) {
        if (UNALIGNED) {
            short sReverseBytes = (short) i12;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(bArr, i11, sReverseBytes);
            return;
        }
        PlatformDependent.putByte(bArr, i11, (byte) (i12 >>> 8));
        PlatformDependent.putByte(bArr, i11 + 1, (byte) i12);
    }

    static void setShortLE(byte[] bArr, int i11, int i12) {
        if (UNALIGNED) {
            PlatformDependent.putShort(bArr, i11, PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Short.reverseBytes((short) i12) : (short) i12);
        } else {
            PlatformDependent.putByte(bArr, i11, (byte) i12);
            PlatformDependent.putByte(bArr, i11 + 1, (byte) (i12 >>> 8));
        }
    }

    static int getInt(byte[] bArr, int i11) {
        if (UNALIGNED) {
            int i12 = PlatformDependent.getInt(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? i12 : Integer.reverseBytes(i12);
        }
        return (PlatformDependent.getByte(bArr, i11 + 3) & 255) | (PlatformDependent.getByte(bArr, i11) << BinaryMemcacheOpcodes.FLUSHQ) | ((PlatformDependent.getByte(bArr, i11 + 1) & 255) << 16) | ((PlatformDependent.getByte(bArr, i11 + 2) & 255) << 8);
    }

    static int getIntLE(byte[] bArr, int i11) {
        if (UNALIGNED) {
            int i12 = PlatformDependent.getInt(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Integer.reverseBytes(i12) : i12;
        }
        return (PlatformDependent.getByte(bArr, i11 + 3) << BinaryMemcacheOpcodes.FLUSHQ) | (PlatformDependent.getByte(bArr, i11) & 255) | ((PlatformDependent.getByte(bArr, i11 + 1) & 255) << 8) | ((PlatformDependent.getByte(bArr, i11 + 2) & 255) << 16);
    }

    static int getUnsignedMedium(byte[] bArr, int i11) {
        int i12;
        int i13;
        short sReverseBytes;
        if (UNALIGNED) {
            i12 = (PlatformDependent.getByte(bArr, i11) & 255) << 16;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = PlatformDependent.getShort(bArr, i11 + 1);
            } else {
                sReverseBytes = Short.reverseBytes(PlatformDependent.getShort(bArr, i11 + 1));
            }
            i13 = sReverseBytes & 65535;
        } else {
            i12 = ((PlatformDependent.getByte(bArr, i11) & 255) << 16) | ((PlatformDependent.getByte(bArr, i11 + 1) & 255) << 8);
            i13 = PlatformDependent.getByte(bArr, i11 + 2) & 255;
        }
        return i13 | i12;
    }

    static int getUnsignedMediumLE(byte[] bArr, int i11) {
        int i12;
        int i13;
        short sReverseBytes;
        if (UNALIGNED) {
            i12 = PlatformDependent.getByte(bArr, i11) & 255;
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(PlatformDependent.getShort(bArr, i11 + 1));
            } else {
                sReverseBytes = PlatformDependent.getShort(bArr, i11 + 1);
            }
            i13 = (sReverseBytes & 65535) << 8;
        } else {
            i12 = (PlatformDependent.getByte(bArr, i11) & 255) | ((PlatformDependent.getByte(bArr, i11 + 1) & 255) << 8);
            i13 = (PlatformDependent.getByte(bArr, i11 + 2) & 255) << 16;
        }
        return i13 | i12;
    }

    static void setMedium(byte[] bArr, int i11, int i12) {
        PlatformDependent.putByte(bArr, i11, (byte) (i12 >>> 16));
        if (UNALIGNED) {
            int i13 = i11 + 1;
            short sReverseBytes = (short) i12;
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                sReverseBytes = Short.reverseBytes(sReverseBytes);
            }
            PlatformDependent.putShort(bArr, i13, sReverseBytes);
            return;
        }
        PlatformDependent.putByte(bArr, i11 + 1, (byte) (i12 >>> 8));
        PlatformDependent.putByte(bArr, i11 + 2, (byte) i12);
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, ByteBuf byteBuf, int i12, int i13) {
        abstractByteBuf.checkIndex(i11, i13);
        ObjectUtil.checkNotNull(byteBuf, "src");
        if (MathUtil.isOutOfBounds(i12, i13, byteBuf.capacity())) {
            throw new IndexOutOfBoundsException("srcIndex: " + i12);
        }
        if (i13 != 0) {
            if (byteBuf.hasMemoryAddress()) {
                PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i12), j11, i13);
            } else if (byteBuf.hasArray()) {
                PlatformDependent.copyMemory(byteBuf.array(), byteBuf.arrayOffset() + i12, j11, i13);
            } else {
                byteBuf.getBytes(i12, abstractByteBuf, i11, i13);
            }
        }
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, byte[] bArr, int i12, int i13) {
        abstractByteBuf.checkIndex(i11, i13);
        ObjectUtil.checkNotNull(bArr, "dst");
        if (MathUtil.isOutOfBounds(i12, i13, bArr.length)) {
            throw new IndexOutOfBoundsException("dstIndex: " + i12);
        }
        if (i13 != 0) {
            PlatformDependent.copyMemory(j11, bArr, i12, i13);
        }
    }

    static void setLong(byte[] bArr, int i11, long j11) {
        if (UNALIGNED) {
            if (!PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j11 = Long.reverseBytes(j11);
            }
            PlatformDependent.putLong(bArr, i11, j11);
            return;
        }
        PlatformDependent.putByte(bArr, i11, (byte) (j11 >>> 56));
        PlatformDependent.putByte(bArr, i11 + 1, (byte) (j11 >>> 48));
        PlatformDependent.putByte(bArr, i11 + 2, (byte) (j11 >>> 40));
        PlatformDependent.putByte(bArr, i11 + 3, (byte) (j11 >>> 32));
        PlatformDependent.putByte(bArr, i11 + 4, (byte) (j11 >>> 24));
        PlatformDependent.putByte(bArr, i11 + 5, (byte) (j11 >>> 16));
        PlatformDependent.putByte(bArr, i11 + 6, (byte) (j11 >>> 8));
        PlatformDependent.putByte(bArr, i11 + 7, (byte) j11);
    }

    static void setLongLE(byte[] bArr, int i11, long j11) {
        if (UNALIGNED) {
            if (PlatformDependent.BIG_ENDIAN_NATIVE_ORDER) {
                j11 = Long.reverseBytes(j11);
            }
            PlatformDependent.putLong(bArr, i11, j11);
            return;
        }
        PlatformDependent.putByte(bArr, i11, (byte) j11);
        PlatformDependent.putByte(bArr, i11 + 1, (byte) (j11 >>> 8));
        PlatformDependent.putByte(bArr, i11 + 2, (byte) (j11 >>> 16));
        PlatformDependent.putByte(bArr, i11 + 3, (byte) (j11 >>> 24));
        PlatformDependent.putByte(bArr, i11 + 4, (byte) (j11 >>> 32));
        PlatformDependent.putByte(bArr, i11 + 5, (byte) (j11 >>> 40));
        PlatformDependent.putByte(bArr, i11 + 6, (byte) (j11 >>> 48));
        PlatformDependent.putByte(bArr, i11 + 7, (byte) (j11 >>> 56));
    }

    static long getLong(byte[] bArr, int i11) {
        if (UNALIGNED) {
            long j11 = PlatformDependent.getLong(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? j11 : Long.reverseBytes(j11);
        }
        return (((long) PlatformDependent.getByte(bArr, i11 + 7)) & 255) | (((long) PlatformDependent.getByte(bArr, i11)) << 56) | ((((long) PlatformDependent.getByte(bArr, i11 + 1)) & 255) << 48) | ((((long) PlatformDependent.getByte(bArr, i11 + 2)) & 255) << 40) | ((((long) PlatformDependent.getByte(bArr, i11 + 3)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i11 + 4)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i11 + 5)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i11 + 6)) & 255) << 8);
    }

    static long getLongLE(byte[] bArr, int i11) {
        if (UNALIGNED) {
            long j11 = PlatformDependent.getLong(bArr, i11);
            return PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? Long.reverseBytes(j11) : j11;
        }
        return (((long) PlatformDependent.getByte(bArr, i11 + 7)) << 56) | (((long) PlatformDependent.getByte(bArr, i11)) & 255) | ((((long) PlatformDependent.getByte(bArr, i11 + 1)) & 255) << 8) | ((((long) PlatformDependent.getByte(bArr, i11 + 2)) & 255) << 16) | ((((long) PlatformDependent.getByte(bArr, i11 + 3)) & 255) << 24) | ((((long) PlatformDependent.getByte(bArr, i11 + 4)) & 255) << 32) | ((((long) PlatformDependent.getByte(bArr, i11 + 5)) & 255) << 40) | ((255 & ((long) PlatformDependent.getByte(bArr, i11 + 6))) << 48);
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, ByteBuffer byteBuffer) {
        abstractByteBuf.checkIndex(i11, byteBuffer.remaining());
        if (byteBuffer.remaining() == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            if (!byteBuffer.isReadOnly()) {
                PlatformDependent.copyMemory(j11, PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), byteBuffer.remaining());
                byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
                return;
            }
            throw new ReadOnlyBufferException();
        }
        if (byteBuffer.hasArray()) {
            PlatformDependent.copyMemory(j11, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        } else {
            byteBuffer.put(abstractByteBuf.nioBuffer());
        }
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, byte[] bArr, int i12, int i13) {
        abstractByteBuf.checkIndex(i11, i13);
        if (i13 != 0) {
            PlatformDependent.copyMemory(bArr, i12, j11, i13);
        }
    }

    static void setBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            abstractByteBuf.checkIndex(i11, iRemaining);
            PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) byteBuffer.position()), j11, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else if (byteBuffer.hasArray()) {
            abstractByteBuf.checkIndex(i11, iRemaining);
            PlatformDependent.copyMemory(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), j11, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else if (iRemaining < 8) {
            setSingleBytes(abstractByteBuf, j11, i11, byteBuffer, iRemaining);
        } else {
            abstractByteBuf.internalNioBuffer(i11, iRemaining).put(byteBuffer);
        }
    }

    static void getBytes(AbstractByteBuf abstractByteBuf, long j11, int i11, OutputStream outputStream, int i12) throws IOException {
        abstractByteBuf.checkIndex(i11, i12);
        if (i12 != 0) {
            int iMin = Math.min(i12, 8192);
            if (iMin > 1024 && abstractByteBuf.alloc().isDirectBufferPooled()) {
                ByteBuf byteBufHeapBuffer = abstractByteBuf.alloc().heapBuffer(iMin);
                try {
                    getBytes(j11, byteBufHeapBuffer.array(), byteBufHeapBuffer.arrayOffset(), iMin, outputStream, i12);
                    return;
                } finally {
                    byteBufHeapBuffer.release();
                }
            }
            getBytes(j11, ByteBufUtil.threadLocalTempArray(iMin), 0, iMin, outputStream, i12);
        }
    }

    private static void getBytes(long j11, byte[] bArr, int i11, int i12, OutputStream outputStream, int i13) throws IOException {
        do {
            int iMin = Math.min(i12, i13);
            long j12 = iMin;
            PlatformDependent.copyMemory(j11, bArr, i11, j12);
            outputStream.write(bArr, i11, iMin);
            i13 -= iMin;
            j11 += j12;
        } while (i13 > 0);
    }
}
