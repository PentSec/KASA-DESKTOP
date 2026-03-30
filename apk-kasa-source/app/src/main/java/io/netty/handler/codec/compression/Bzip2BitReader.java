package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

/* JADX INFO: loaded from: classes7.dex */
class Bzip2BitReader {
    private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
    private long bitBuffer;
    private int bitCount;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private ByteBuf f78726in;

    Bzip2BitReader() {
    }

    boolean hasReadableBits(int i11) {
        if (i11 >= 0) {
            return this.bitCount >= i11 || ((this.f78726in.readableBytes() << 3) & Integer.MAX_VALUE) >= i11 - this.bitCount;
        }
        throw new IllegalArgumentException("count: " + i11 + " (expected value greater than 0)");
    }

    boolean hasReadableBytes(int i11) {
        if (i11 >= 0 && i11 <= 268435455) {
            return hasReadableBits(i11 << 3);
        }
        throw new IllegalArgumentException("count: " + i11 + " (expected: 0-268435455)");
    }

    boolean isReadable() {
        return this.bitCount > 0 || this.f78726in.isReadable();
    }

    int readBits(int i11) {
        long unsignedByte;
        int i12;
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("count: " + i11 + " (expected: 0-32 )");
        }
        int i13 = this.bitCount;
        long j11 = this.bitBuffer;
        if (i13 < i11) {
            int i14 = this.f78726in.readableBytes();
            if (i14 == 1) {
                unsignedByte = this.f78726in.readUnsignedByte();
                i12 = 8;
            } else if (i14 == 2) {
                unsignedByte = this.f78726in.readUnsignedShort();
                i12 = 16;
            } else if (i14 != 3) {
                unsignedByte = this.f78726in.readUnsignedInt();
                i12 = 32;
            } else {
                unsignedByte = this.f78726in.readUnsignedMedium();
                i12 = 24;
            }
            j11 = (j11 << i12) | unsignedByte;
            i13 += i12;
            this.bitBuffer = j11;
        }
        int i15 = i13 - i11;
        this.bitCount = i15;
        return (int) ((j11 >>> i15) & (i11 != 32 ? (1 << i11) - 1 : 4294967295L));
    }

    boolean readBoolean() {
        return readBits(1) != 0;
    }

    int readInt() {
        return readBits(32);
    }

    void refill() {
        this.bitBuffer = (this.bitBuffer << 8) | ((long) this.f78726in.readUnsignedByte());
        this.bitCount += 8;
    }

    void setByteBuf(ByteBuf byteBuf) {
        this.f78726in = byteBuf;
    }
}
