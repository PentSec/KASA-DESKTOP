package org.bouncycastle.util.test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.util.encoders.d;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes8.dex */
public class FixedSecureRandom extends SecureRandom {
    private static final boolean isAndroidStyle;
    private static final boolean isClasspathStyle;
    private static final boolean isRegularStyle;
    private byte[] _data;
    private int _index;
    private static BigInteger REGULAR = new BigInteger("01020304ffffffff0506070811111111", 16);
    private static BigInteger ANDROID = new BigInteger("1111111105060708ffffffff01020304", 16);
    private static BigInteger CLASSPATH = new BigInteger("3020104ffffffff05060708111111", 16);

    private static class DummyProvider extends Provider {
        DummyProvider() {
            super("BCFIPS_FIXED_RNG", 1.0d, "BCFIPS Fixed Secure Random Provider");
        }
    }

    private static class RandomChecker extends SecureRandom {
        byte[] data;
        int index;

        RandomChecker() {
            super(null, new DummyProvider());
            this.data = d.a("01020304ffffffff0506070811111111");
            this.index = 0;
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void nextBytes(byte[] bArr) {
            System.arraycopy(this.data, this.index, bArr, 0, bArr.length);
            this.index += bArr.length;
        }
    }

    public static class a extends c {
        public a(int i11, byte[] bArr) {
            super(FixedSecureRandom.expandToBitLength(i11, bArr));
        }

        public a(byte[] bArr) {
            super(bArr);
        }
    }

    public static class b extends c {
        public b(byte[] bArr) {
            super(bArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte[] f85494a;

        c(byte[] bArr) {
            this.f85494a = bArr;
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(128, new RandomChecker());
        BigInteger bigInteger2 = new BigInteger(120, new RandomChecker());
        isAndroidStyle = bigInteger.equals(ANDROID);
        isRegularStyle = bigInteger.equals(REGULAR);
        isClasspathStyle = bigInteger2.equals(CLASSPATH);
    }

    public FixedSecureRandom(byte[] bArr) {
        this(new c[]{new b(bArr)});
    }

    private static b[] buildDataArray(byte[][] bArr) {
        b[] bVarArr = new b[bArr.length];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bVarArr[i11] = new b(bArr[i11]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] expandToBitLength(int i11, byte[] bArr) {
        int i12;
        int i13;
        int i14 = (i11 + 7) / 8;
        if (i14 <= bArr.length) {
            if (isAndroidStyle && i11 < bArr.length * 8 && (i12 = i11 % 8) != 0) {
                f.d(f.a(bArr, 0) << (8 - i12), bArr, 0);
            }
            return bArr;
        }
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArr, 0, bArr2, i14 - bArr.length, bArr.length);
        if (isAndroidStyle && (i13 = i11 % 8) != 0) {
            f.d(f.a(bArr2, 0) << (8 - i13), bArr2, 0);
        }
        return bArr2;
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i11 = this._index;
        this._index = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i11) {
        byte[] bArr = new byte[i11];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    @Override // java.util.Random
    public int nextInt() {
        return (nextValue() << 24) | 0 | (nextValue() << 16) | (nextValue() << 8) | nextValue();
    }

    @Override // java.util.Random
    public long nextLong() {
        return (((long) nextValue()) << 56) | 0 | (((long) nextValue()) << 48) | (((long) nextValue()) << 40) | (((long) nextValue()) << 32) | (((long) nextValue()) << 24) | (((long) nextValue()) << 16) | (((long) nextValue()) << 8) | ((long) nextValue());
    }

    public FixedSecureRandom(c[] cVarArr) {
        super(null, new DummyProvider());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        if (!isRegularStyle) {
            if (!isAndroidStyle) {
                throw new IllegalStateException("Unrecognized BigInteger implementation");
            }
            for (int i12 = 0; i12 != cVarArr.length; i12++) {
                try {
                    c cVar = cVarArr[i12];
                    if (cVar instanceof a) {
                        byte[] bArr = cVar.f85494a;
                        int length = bArr.length - (bArr.length % 4);
                        int i13 = 0;
                        while (i13 < length) {
                            i13 += 4;
                            byteArrayOutputStream.write(bArr, bArr.length - i13, 4);
                        }
                        if (bArr.length - length != 0) {
                            for (int i14 = 0; i14 != 4 - (bArr.length - length); i14++) {
                                byteArrayOutputStream.write(0);
                            }
                        }
                        for (int i15 = 0; i15 != bArr.length - length; i15++) {
                            byteArrayOutputStream.write(bArr[length + i15]);
                        }
                    } else {
                        byteArrayOutputStream.write(cVar.f85494a);
                    }
                } catch (IOException unused) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else if (isClasspathStyle) {
            while (i11 != cVarArr.length) {
                try {
                    c cVar2 = cVarArr[i11];
                    if (cVar2 instanceof a) {
                        byte[] bArr2 = cVar2.f85494a;
                        int length2 = bArr2.length - (bArr2.length % 4);
                        for (int length3 = (bArr2.length - length2) - 1; length3 >= 0; length3--) {
                            byteArrayOutputStream.write(bArr2[length3]);
                        }
                        for (int length4 = bArr2.length - length2; length4 < bArr2.length; length4 += 4) {
                            byteArrayOutputStream.write(bArr2, length4, 4);
                        }
                    } else {
                        byteArrayOutputStream.write(cVar2.f85494a);
                    }
                    i11++;
                } catch (IOException unused2) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        } else {
            while (i11 != cVarArr.length) {
                try {
                    byteArrayOutputStream.write(cVarArr[i11].f85494a);
                    i11++;
                } catch (IOException unused3) {
                    throw new IllegalArgumentException("can't save value source.");
                }
            }
        }
        this._data = byteArrayOutputStream.toByteArray();
    }

    public FixedSecureRandom(byte[][] bArr) {
        this(buildDataArray(bArr));
    }
}
