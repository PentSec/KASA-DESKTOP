package com.google.common.hash;

import com.google.common.base.l;
import com.google.common.primitives.Ints;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HashCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f7849a = "0123456789abcdef".toCharArray();

    private static final class BytesHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        final byte[] bytes;

        BytesHashCode(byte[] bytes) {
            this.bytes = (byte[]) l.r(bytes);
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            return (byte[]) this.bytes.clone();
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            byte[] bArr = this.bytes;
            l.y(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.bytes;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            byte[] bArr = this.bytes;
            l.y(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return padToLong();
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return this.bytes.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(HashCode that) {
            if (this.bytes.length != that.getBytesInternal().length) {
                return false;
            }
            boolean z11 = true;
            int i11 = 0;
            while (true) {
                byte[] bArr = this.bytes;
                if (i11 >= bArr.length) {
                    return z11;
                }
                z11 &= bArr[i11] == that.getBytesInternal()[i11];
                i11++;
            }
        }

        @Override // com.google.common.hash.HashCode
        byte[] getBytesInternal() {
            return this.bytes;
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            long j11 = this.bytes[0] & 255;
            for (int i11 = 1; i11 < Math.min(this.bytes.length, 8); i11++) {
                j11 |= (((long) this.bytes[i11]) & 255) << (i11 * 8);
            }
            return j11;
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            System.arraycopy(this.bytes, 0, dest, offset, maxLength);
        }
    }

    private static final class IntHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        final int hash;

        IntHashCode(int hash) {
            this.hash = hash;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            int i11 = this.hash;
            return new byte[]{(byte) i11, (byte) (i11 >> 8), (byte) (i11 >> 16), (byte) (i11 >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(HashCode that) {
            return this.hash == that.asInt();
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            return com.google.common.primitives.i.f(this.hash);
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            for (int i11 = 0; i11 < maxLength; i11++) {
                dest[offset + i11] = (byte) (this.hash >> (i11 * 8));
            }
        }
    }

    private static final class LongHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        final long hash;

        LongHashCode(long hash) {
            this.hash = hash;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            return new byte[]{(byte) this.hash, (byte) (r2 >> 8), (byte) (r2 >> 16), (byte) (r2 >> 24), (byte) (r2 >> 32), (byte) (r2 >> 40), (byte) (r2 >> 48), (byte) (r2 >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            return (int) this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(HashCode that) {
            return this.hash == that.asLong();
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            for (int i11 = 0; i11 < maxLength; i11++) {
                dest[offset + i11] = (byte) (this.hash >> (i11 * 8));
            }
        }
    }

    HashCode() {
    }

    private static int a(char ch2) {
        if (ch2 >= '0' && ch2 <= '9') {
            return ch2 - '0';
        }
        if (ch2 >= 'a' && ch2 <= 'f') {
            return (ch2 - 'a') + 10;
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + ch2);
    }

    public static HashCode fromBytes(byte[] bytes) {
        l.e(bytes.length >= 1, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[]) bytes.clone());
    }

    static HashCode fromBytesNoCopy(byte[] bytes) {
        return new BytesHashCode(bytes);
    }

    public static HashCode fromInt(int hash) {
        return new IntHashCode(hash);
    }

    public static HashCode fromLong(long hash) {
        return new LongHashCode(hash);
    }

    public static HashCode fromString(String string) {
        l.k(string.length() >= 2, "input string (%s) must have at least 2 characters", string);
        l.k(string.length() % 2 == 0, "input string (%s) must have an even number of characters", string);
        byte[] bArr = new byte[string.length() / 2];
        for (int i11 = 0; i11 < string.length(); i11 += 2) {
            bArr[i11 / 2] = (byte) ((a(string.charAt(i11)) << 4) + a(string.charAt(i11 + 1)));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object object) {
        if (!(object instanceof HashCode)) {
            return false;
        }
        HashCode hashCode = (HashCode) object;
        return bits() == hashCode.bits() && equalsSameBits(hashCode);
    }

    abstract boolean equalsSameBits(HashCode that);

    byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytesInternal = getBytesInternal();
        int i11 = bytesInternal[0] & 255;
        for (int i12 = 1; i12 < bytesInternal.length; i12++) {
            i11 |= (bytesInternal[i12] & 255) << (i12 * 8);
        }
        return i11;
    }

    public abstract long padToLong();

    public final String toString() {
        byte[] bytesInternal = getBytesInternal();
        StringBuilder sb2 = new StringBuilder(bytesInternal.length * 2);
        for (byte b11 : bytesInternal) {
            char[] cArr = f7849a;
            sb2.append(cArr[(b11 >> 4) & 15]);
            sb2.append(cArr[b11 & BinaryMemcacheOpcodes.PREPEND]);
        }
        return sb2.toString();
    }

    public int writeBytesTo(byte[] dest, int offset, int maxLength) {
        int iJ = Ints.j(maxLength, bits() / 8);
        l.v(offset, offset + iJ, dest.length);
        writeBytesToImpl(dest, offset, iJ);
        return iJ;
    }

    abstract void writeBytesToImpl(byte[] dest, int offset, int maxLength);
}
