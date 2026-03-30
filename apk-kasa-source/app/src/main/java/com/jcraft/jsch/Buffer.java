package com.jcraft.jsch;

import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: loaded from: classes2.dex */
public class Buffer {
    byte[] buffer;
    int index;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f9661s;
    final byte[] tmp;

    public Buffer(int i11) {
        this.tmp = new byte[4];
        this.buffer = new byte[i11];
        this.index = 0;
        this.f9661s = 0;
    }

    static Buffer fromBytes(byte[][] bArr) {
        int length = bArr.length * 4;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        Buffer buffer = new Buffer(length);
        for (byte[] bArr3 : bArr) {
            buffer.putString(bArr3);
        }
        return buffer;
    }

    void checkFreeSize(int i11) {
        int i12 = this.index;
        int i13 = i11 + i12 + 128;
        byte[] bArr = this.buffer;
        if (bArr.length < i13) {
            int length = bArr.length * 2;
            if (length >= i13) {
                i13 = length;
            }
            byte[] bArr2 = new byte[i13];
            System.arraycopy(bArr, 0, bArr2, 0, i12);
            this.buffer = bArr2;
        }
    }

    public int getByte() {
        byte[] bArr = this.buffer;
        int i11 = this.f9661s;
        this.f9661s = i11 + 1;
        return bArr[i11] & 255;
    }

    byte[][] getBytes(int i11, String str) throws JSchException {
        byte[][] bArr = new byte[i11][];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = getInt();
            if (getLength() < i13) {
                throw new JSchException(str);
            }
            byte[] bArr2 = new byte[i13];
            bArr[i12] = bArr2;
            getByte(bArr2);
        }
        return bArr;
    }

    byte getCommand() {
        return this.buffer[5];
    }

    public int getInt() {
        return ((getShort() << 16) & SupportMenu.CATEGORY_MASK) | (getShort() & 65535);
    }

    public int getLength() {
        return this.index - this.f9661s;
    }

    public long getLong() {
        return ((((long) getInt()) & 4294967295L) << 32) | (4294967295L & ((long) getInt()));
    }

    public byte[] getMPInt() {
        int i11 = getInt();
        if (i11 < 0 || i11 > 8192) {
            i11 = 8192;
        }
        byte[] bArr = new byte[i11];
        getByte(bArr, 0, i11);
        return bArr;
    }

    public byte[] getMPIntBits() {
        int i11 = (getInt() + 7) / 8;
        byte[] bArr = new byte[i11];
        getByte(bArr, 0, i11);
        if ((bArr[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11 + 1];
        bArr2[0] = 0;
        System.arraycopy(bArr, 0, bArr2, 1, i11);
        return bArr2;
    }

    public int getOffSet() {
        return this.f9661s;
    }

    int getShort() {
        return ((getByte() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (getByte() & 255);
    }

    public byte[] getString() {
        int i11 = getInt();
        if (i11 < 0 || i11 > 262144) {
            i11 = 262144;
        }
        byte[] bArr = new byte[i11];
        getByte(bArr, 0, i11);
        return bArr;
    }

    public long getUInt() {
        return (((((((long) getByte()) << 8) & 65280) | ((long) (getByte() & 255))) << 16) & (-65536)) | ((((((long) getByte()) << 8) & 65280) | ((long) (getByte() & 255))) & 65535);
    }

    public void putByte(byte b11) {
        byte[] bArr = this.buffer;
        int i11 = this.index;
        this.index = i11 + 1;
        bArr[i11] = b11;
    }

    public void putInt(int i11) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
        System.arraycopy(bArr, 0, this.buffer, this.index, 4);
        this.index += 4;
    }

    public void putLong(long j11) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (j11 >>> 56);
        bArr[1] = (byte) (j11 >>> 48);
        bArr[2] = (byte) (j11 >>> 40);
        bArr[3] = (byte) (j11 >>> 32);
        System.arraycopy(bArr, 0, this.buffer, this.index, 4);
        byte[] bArr2 = this.tmp;
        bArr2[0] = (byte) (j11 >>> 24);
        bArr2[1] = (byte) (j11 >>> 16);
        bArr2[2] = (byte) (j11 >>> 8);
        bArr2[3] = (byte) j11;
        System.arraycopy(bArr2, 0, this.buffer, this.index + 4, 4);
        this.index += 8;
    }

    public void putMPInt(byte[] bArr) {
        int length = bArr.length;
        if ((bArr[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0) {
            putInt(length + 1);
            putByte((byte) 0);
        } else {
            putInt(length);
        }
        putByte(bArr);
    }

    void putPad(int i11) {
        while (i11 > 0) {
            byte[] bArr = this.buffer;
            int i12 = this.index;
            this.index = i12 + 1;
            bArr[i12] = 0;
            i11--;
        }
    }

    public void putString(byte[] bArr) {
        putString(bArr, 0, bArr.length);
    }

    public void reset() {
        this.index = 0;
        this.f9661s = 0;
    }

    void rewind() {
        this.f9661s = 0;
    }

    public void setOffSet(int i11) {
        this.f9661s = i11;
    }

    public void shift() {
        int i11 = this.f9661s;
        if (i11 == 0) {
            return;
        }
        byte[] bArr = this.buffer;
        System.arraycopy(bArr, i11, bArr, 0, this.index - i11);
        this.index -= this.f9661s;
        this.f9661s = 0;
    }

    void skip(int i11) {
        this.index += i11;
    }

    public void getByte(byte[] bArr) {
        getByte(bArr, 0, bArr.length);
    }

    public void putByte(byte[] bArr) {
        putByte(bArr, 0, bArr.length);
    }

    public void putString(byte[] bArr, int i11, int i12) {
        putInt(i12);
        putByte(bArr, i11, i12);
    }

    void getByte(byte[] bArr, int i11, int i12) {
        System.arraycopy(this.buffer, this.f9661s, bArr, i11, i12);
        this.f9661s += i12;
    }

    public void putByte(byte[] bArr, int i11, int i12) {
        System.arraycopy(bArr, i11, this.buffer, this.index, i12);
        this.index += i12;
    }

    byte[] getString(int[] iArr, int[] iArr2) {
        int i11 = getInt();
        iArr[0] = getByte(i11);
        iArr2[0] = i11;
        return this.buffer;
    }

    public int getByte(int i11) {
        int i12 = this.f9661s;
        this.f9661s = i11 + i12;
        return i12;
    }

    public Buffer(byte[] bArr) {
        this.tmp = new byte[4];
        this.buffer = bArr;
        this.index = 0;
        this.f9661s = 0;
    }

    public Buffer() {
        this(20480);
    }
}
