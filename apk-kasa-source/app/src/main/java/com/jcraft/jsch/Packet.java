package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public class Packet {
    private static Random random;
    byte[] ba4 = new byte[4];
    Buffer buffer;

    public Packet(Buffer buffer) {
        this.buffer = buffer;
    }

    static void setRandom(Random random2) {
        random = random2;
    }

    Buffer getBuffer() {
        return this.buffer;
    }

    void padding(int i11) {
        Buffer buffer = this.buffer;
        int i12 = buffer.index;
        int i13 = (-i12) & (i11 - 1);
        if (i13 < i11) {
            i13 += i11;
        }
        int i14 = (i12 + i13) - 4;
        byte[] bArr = this.ba4;
        bArr[0] = (byte) (i14 >>> 24);
        bArr[1] = (byte) (i14 >>> 16);
        bArr[2] = (byte) (i14 >>> 8);
        bArr[3] = (byte) i14;
        System.arraycopy(bArr, 0, buffer.buffer, 0, 4);
        this.buffer.buffer[4] = (byte) i13;
        synchronized (random) {
            Random random2 = random;
            Buffer buffer2 = this.buffer;
            random2.fill(buffer2.buffer, buffer2.index, i13);
        }
        this.buffer.skip(i13);
    }

    public void reset() {
        this.buffer.index = 5;
    }

    int shift(int i11, int i12, int i13) {
        int i14 = i11 + 5 + 9;
        int i15 = (-i14) & (i12 - 1);
        if (i15 < i12) {
            i15 += i12;
        }
        int i16 = i15 + i14 + i13 + 32;
        Buffer buffer = this.buffer;
        byte[] bArr = buffer.buffer;
        int length = bArr.length;
        int i17 = buffer.index;
        if (length < (((i16 + i17) - 5) - 9) - i11) {
            byte[] bArr2 = new byte[(((i17 + i16) - 5) - 9) - i11];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.buffer.buffer = bArr2;
        }
        byte[] bArr3 = this.buffer.buffer;
        System.arraycopy(bArr3, i14, bArr3, i16, ((r6.index - 5) - 9) - i11);
        Buffer buffer2 = this.buffer;
        buffer2.index = 10;
        buffer2.putInt(i11);
        this.buffer.index = i14;
        return i16;
    }

    void unshift(byte b11, int i11, int i12, int i13) {
        byte[] bArr = this.buffer.buffer;
        System.arraycopy(bArr, i12, bArr, 14, i13);
        Buffer buffer = this.buffer;
        buffer.buffer[5] = b11;
        buffer.index = 6;
        buffer.putInt(i11);
        this.buffer.putInt(i13);
        this.buffer.index = i13 + 5 + 9;
    }
}
