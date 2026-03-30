package com.tplinkra.common.json.util;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: Base16Codec.java */
/* JADX INFO: loaded from: classes7.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f72394a;

    /* JADX INFO: renamed from: com.tplinkra.common.json.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Base16Codec.java */
    private static class C0432a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f72395a = b();

        private static byte[] b() {
            byte[] bArr = new byte[103];
            for (int i11 = 0; i11 <= 102; i11++) {
                if (i11 >= 48 && i11 <= 57) {
                    bArr[i11] = (byte) (i11 - 48);
                } else if (i11 >= 65 && i11 <= 70) {
                    bArr[i11] = (byte) (i11 - 55);
                } else if (i11 < 97 || i11 > 102) {
                    bArr[i11] = -1;
                } else {
                    bArr[i11] = (byte) (i11 - 87);
                }
            }
            return bArr;
        }
    }

    a(boolean z11) {
        this.f72394a = z11 ? CodecUtils.toBytesDirect("0123456789ABCDEF") : CodecUtils.toBytesDirect("0123456789abcdef");
    }

    public byte[] a(byte[] bArr, int i11) {
        if (i11 % 2 != 0) {
            throw new IllegalArgumentException("Input is expected to be encoded in multiple of 2 bytes but found: " + i11);
        }
        int i12 = i11 / 2;
        byte[] bArr2 = new byte[i12];
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i14 + 1;
            bArr2[i13] = (byte) ((c(bArr[i14]) << 4) | c(bArr[i15]));
            i13++;
            i14 = i15 + 1;
        }
        return bArr2;
    }

    public byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            byte[] bArr3 = this.f72394a;
            bArr2[i11] = bArr3[(b11 >>> 4) & 15];
            i11 = i12 + 1;
            bArr2[i12] = bArr3[b11 & BinaryMemcacheOpcodes.PREPEND];
        }
        return bArr2;
    }

    protected int c(byte b11) {
        byte b12 = C0432a.f72395a[b11];
        if (b12 > -1) {
            return b12;
        }
        throw new IllegalArgumentException("Invalid base 16 character: '" + ((char) b11) + "'");
    }
}
