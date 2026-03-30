package io.netty.handler.codec.base64;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class Base64 {
    private static final byte EQUALS_SIGN = 61;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte NEW_LINE = 10;
    private static final byte WHITE_SPACE_ENC = -5;

    private static final class Decoder implements ByteProcessor {

        /* JADX INFO: renamed from: b4, reason: collision with root package name */
        private final byte[] f78725b4;
        private int b4Posn;
        private byte[] decodabet;
        private ByteBuf dest;
        private int outBuffPosn;

        private Decoder() {
            this.f78725b4 = new byte[4];
        }

        private static int decode4to3(byte[] bArr, ByteBuf byteBuf, int i11, byte[] bArr2) {
            int i12;
            int i13;
            int i14;
            byte b11 = bArr[0];
            byte b12 = bArr[1];
            byte b13 = bArr[2];
            if (b13 == 61) {
                try {
                    byteBuf.setByte(i11, ((bArr2[b11] & 255) << 2) | ((bArr2[b12] & 255) >>> 4));
                    return 1;
                } catch (IndexOutOfBoundsException unused) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            byte b14 = bArr[3];
            if (b14 == 61) {
                byte b15 = bArr2[b12];
                try {
                    if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                        i14 = ((b15 & BinaryMemcacheOpcodes.PREPEND) << 4) | ((((bArr2[b11] & 63) << 2) | ((b15 & 240) >> 4)) << 8) | ((bArr2[b13] & 252) >>> 2);
                    } else {
                        i14 = ((((b15 & BinaryMemcacheOpcodes.PREPEND) << 4) | ((bArr2[b13] & 252) >>> 2)) << 8) | ((bArr2[b11] & 63) << 2) | ((b15 & 240) >> 4);
                    }
                    byteBuf.setShort(i11, i14);
                    return 2;
                } catch (IndexOutOfBoundsException unused2) {
                    throw new IllegalArgumentException("not encoded in Base64");
                }
            }
            try {
                if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
                    i12 = ((bArr2[b11] & 63) << 18) | ((bArr2[b12] & 255) << 12) | ((bArr2[b13] & 255) << 6);
                    i13 = bArr2[b14] & 255;
                } else {
                    byte b16 = bArr2[b12];
                    byte b17 = bArr2[b13];
                    i12 = ((bArr2[b11] & 63) << 2) | ((b16 & BinaryMemcacheOpcodes.PREPEND) << 12) | ((b16 & 240) >>> 4) | ((b17 & 3) << 22) | ((b17 & 252) << 6);
                    i13 = (bArr2[b14] & 255) << 16;
                }
                byteBuf.setMedium(i11, i13 | i12);
                return 3;
            } catch (IndexOutOfBoundsException unused3) {
                throw new IllegalArgumentException("not encoded in Base64");
            }
        }

        ByteBuf decode(ByteBuf byteBuf, int i11, int i12, ByteBufAllocator byteBufAllocator, Base64Dialect base64Dialect) {
            this.dest = byteBufAllocator.buffer(Base64.decodedBufferSize(i12)).order(byteBuf.order());
            this.decodabet = Base64.decodabet(base64Dialect);
            try {
                byteBuf.forEachByte(i11, i12, this);
                return this.dest.slice(0, this.outBuffPosn);
            } catch (Throwable th2) {
                this.dest.release();
                PlatformDependent.throwException(th2);
                return null;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) throws Exception {
            byte[] bArr;
            byte b12;
            if (b11 <= 0 || (b12 = (bArr = this.decodabet)[b11]) < -5) {
                throw new IllegalArgumentException("invalid Base64 input character: " + ((int) ((short) (b11 & 255))) + " (decimal)");
            }
            if (b12 < -1) {
                return true;
            }
            byte[] bArr2 = this.f78725b4;
            int i11 = this.b4Posn;
            int i12 = i11 + 1;
            this.b4Posn = i12;
            bArr2[i11] = b11;
            if (i12 <= 3) {
                return true;
            }
            int i13 = this.outBuffPosn;
            this.outBuffPosn = i13 + decode4to3(bArr2, this.dest, i13, bArr);
            this.b4Posn = 0;
            return b11 != 61;
        }
    }

    private Base64() {
    }

    private static byte[] alphabet(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).alphabet;
    }

    private static boolean breakLines(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).breakLinesByDefault;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] decodabet(Base64Dialect base64Dialect) {
        return ((Base64Dialect) ObjectUtil.checkNotNull(base64Dialect, "dialect")).decodabet;
    }

    public static ByteBuf decode(ByteBuf byteBuf) {
        return decode(byteBuf, Base64Dialect.STANDARD);
    }

    static int decodedBufferSize(int i11) {
        return i11 - (i11 >>> 2);
    }

    public static ByteBuf encode(ByteBuf byteBuf) {
        return encode(byteBuf, Base64Dialect.STANDARD);
    }

    private static void encode3to4(ByteBuf byteBuf, int i11, int i12, ByteBuf byteBuf2, int i13, byte[] bArr) {
        int intLE = 0;
        if (byteBuf.order() == ByteOrder.BIG_ENDIAN) {
            if (i12 == 1) {
                intLE = toInt(byteBuf.getByte(i11));
            } else if (i12 == 2) {
                intLE = toIntBE(byteBuf.getShort(i11));
            } else if (i12 > 0) {
                intLE = toIntBE(byteBuf.getMedium(i11));
            }
            encode3to4BigEndian(intLE, i12, byteBuf2, i13, bArr);
            return;
        }
        if (i12 == 1) {
            intLE = toInt(byteBuf.getByte(i11));
        } else if (i12 == 2) {
            intLE = toIntLE(byteBuf.getShort(i11));
        } else if (i12 > 0) {
            intLE = toIntLE(byteBuf.getMedium(i11));
        }
        encode3to4LittleEndian(intLE, i12, byteBuf2, i13, bArr);
    }

    private static void encode3to4BigEndian(int i11, int i12, ByteBuf byteBuf, int i13, byte[] bArr) {
        if (i12 == 1) {
            byteBuf.setInt(i13, (bArr[(i11 >>> 12) & 63] << 16) | (bArr[i11 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | 15616 | 61);
        } else if (i12 == 2) {
            byteBuf.setInt(i13, (bArr[(i11 >>> 6) & 63] << 8) | (bArr[i11 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i11 >>> 12) & 63] << 16) | 61);
        } else {
            if (i12 != 3) {
                return;
            }
            byteBuf.setInt(i13, bArr[i11 & 63] | (bArr[i11 >>> 18] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[(i11 >>> 12) & 63] << 16) | (bArr[(i11 >>> 6) & 63] << 8));
        }
    }

    private static void encode3to4LittleEndian(int i11, int i12, ByteBuf byteBuf, int i13, byte[] bArr) {
        if (i12 == 1) {
            byteBuf.setInt(i13, (bArr[(i11 >>> 12) & 63] << 8) | bArr[i11 >>> 18] | 3997696 | 1023410176);
        } else if (i12 == 2) {
            byteBuf.setInt(i13, (bArr[(i11 >>> 6) & 63] << 16) | bArr[i11 >>> 18] | (bArr[(i11 >>> 12) & 63] << 8) | 1023410176);
        } else {
            if (i12 != 3) {
                return;
            }
            byteBuf.setInt(i13, (bArr[i11 & 63] << BinaryMemcacheOpcodes.FLUSHQ) | bArr[i11 >>> 18] | (bArr[(i11 >>> 12) & 63] << 8) | (bArr[(i11 >>> 6) & 63] << 16));
        }
    }

    static int encodedBufferSize(int i11, boolean z11) {
        long j11 = (((long) i11) << 2) / 3;
        long j12 = (3 + j11) & (-4);
        if (z11) {
            j12 += j11 / 76;
        }
        if (j12 < 2147483647L) {
            return (int) j12;
        }
        return Integer.MAX_VALUE;
    }

    private static int toInt(byte b11) {
        return (b11 & 255) << 16;
    }

    private static int toIntBE(int i11) {
        return (i11 & 255) | (16711680 & i11) | (65280 & i11);
    }

    private static int toIntLE(int i11) {
        return ((i11 & 16711680) >>> 16) | ((i11 & 255) << 16) | (65280 & i11);
    }

    public static ByteBuf decode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ByteBuf byteBufDecode = decode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufDecode;
    }

    public static ByteBuf encode(ByteBuf byteBuf, Base64Dialect base64Dialect) {
        return encode(byteBuf, breakLines(base64Dialect), base64Dialect);
    }

    private static int toIntBE(short s11) {
        return ((s11 & 255) << 8) | ((65280 & s11) << 8);
    }

    private static int toIntLE(short s11) {
        return (s11 & 65280) | ((s11 & 255) << 16);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z11) {
        return encode(byteBuf, z11, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, boolean z11, Base64Dialect base64Dialect) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ByteBuf byteBufEncode = encode(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), z11, base64Dialect);
        byteBuf.readerIndex(byteBuf.writerIndex());
        return byteBufEncode;
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i11, int i12) {
        return decode(byteBuf, i11, i12, Base64Dialect.STANDARD);
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i11, int i12, Base64Dialect base64Dialect) {
        return decode(byteBuf, i11, i12, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf decode(ByteBuf byteBuf, int i11, int i12, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ObjectUtil.checkNotNull(base64Dialect, "dialect");
        return new Decoder().decode(byteBuf, i11, i12, byteBufAllocator, base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i11, int i12) {
        return encode(byteBuf, i11, i12, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i11, int i12, Base64Dialect base64Dialect) {
        return encode(byteBuf, i11, i12, breakLines(base64Dialect), base64Dialect);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i11, int i12, boolean z11) {
        return encode(byteBuf, i11, i12, z11, Base64Dialect.STANDARD);
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i11, int i12, boolean z11, Base64Dialect base64Dialect) {
        return encode(byteBuf, i11, i12, z11, base64Dialect, byteBuf.alloc());
    }

    public static ByteBuf encode(ByteBuf byteBuf, int i11, int i12, boolean z11, Base64Dialect base64Dialect, ByteBufAllocator byteBufAllocator) {
        ObjectUtil.checkNotNull(byteBuf, "src");
        ObjectUtil.checkNotNull(base64Dialect, "dialect");
        ByteBuf byteBufOrder = byteBufAllocator.buffer(encodedBufferSize(i12, z11)).order(byteBuf.order());
        byte[] bArrAlphabet = alphabet(base64Dialect);
        int i13 = i12 - 2;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i13) {
            encode3to4(byteBuf, i14 + i11, 3, byteBufOrder, i15, bArrAlphabet);
            i16 += 4;
            if (z11 && i16 == 76) {
                byteBufOrder.setByte(i15 + 4, 10);
                i15++;
                i16 = 0;
            }
            i14 += 3;
            i15 += 4;
        }
        if (i14 < i12) {
            encode3to4(byteBuf, i14 + i11, i12 - i14, byteBufOrder, i15, bArrAlphabet);
            i15 += 4;
        }
        if (i15 > 1 && byteBufOrder.getByte(i15 - 1) == 10) {
            i15--;
        }
        return byteBufOrder.slice(0, i15);
    }
}
