package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes8.dex */
public class m extends ASN1Primitive {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap<a, m> f84929c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f84931b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f84932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f84933b;

        a(byte[] bArr) {
            this.f84932a = org.bouncycastle.util.a.w(bArr);
            this.f84933b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return org.bouncycastle.util.a.c(this.f84933b, ((a) obj).f84933b);
            }
            return false;
        }

        public int hashCode() {
            return this.f84932a;
        }
    }

    public m(String str) {
        if (str == null) {
            throw new IllegalArgumentException("'identifier' cannot be null");
        }
        if (x(str)) {
            this.f84930a = str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not an OID");
    }

    private void A(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i11 = iBitLength - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            bArr[i12] = (byte) ((bigInteger.intValue() & BR.liveTagVisible) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i11] = (byte) (bArr[i11] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    private void o(ByteArrayOutputStream byteArrayOutputStream) {
        y1 y1Var = new y1(this.f84930a);
        int i11 = Integer.parseInt(y1Var.b()) * 40;
        String strB = y1Var.b();
        if (strB.length() <= 18) {
            z(byteArrayOutputStream, ((long) i11) + Long.parseLong(strB));
        } else {
            A(byteArrayOutputStream, new BigInteger(strB).add(BigInteger.valueOf(i11)));
        }
        while (y1Var.a()) {
            String strB2 = y1Var.b();
            if (strB2.length() <= 18) {
                z(byteArrayOutputStream, Long.parseLong(strB2));
            } else {
                A(byteArrayOutputStream, new BigInteger(strB2));
            }
        }
    }

    static m p(byte[] bArr) {
        m mVar = f84929c.get(new a(bArr));
        return mVar == null ? new m(bArr) : mVar;
    }

    private synchronized byte[] q() {
        if (this.f84931b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            o(byteArrayOutputStream);
            this.f84931b = byteArrayOutputStream.toByteArray();
        }
        return this.f84931b;
    }

    public static m s(Object obj) {
        if (obj == null || (obj instanceof m)) {
            return (m) obj;
        }
        if (obj instanceof ASN1Encodable) {
            ASN1Primitive aSN1PrimitiveC = ((ASN1Encodable) obj).c();
            if (aSN1PrimitiveC instanceof m) {
                return (m) aSN1PrimitiveC;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (m) ASN1Primitive.j((byte[]) obj);
        } catch (IOException e11) {
            throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e11.getMessage());
        }
    }

    public static m t(w wVar, boolean z11) {
        ASN1Primitive aSN1PrimitiveP = wVar.p();
        return (z11 || (aSN1PrimitiveP instanceof m)) ? s(aSN1PrimitiveP) : p(n.n(aSN1PrimitiveP).p());
    }

    private static boolean v(String str, int i11) {
        boolean z11;
        char cCharAt;
        int length = str.length();
        do {
            z11 = false;
            while (true) {
                length--;
                if (length < i11) {
                    return z11;
                }
                cCharAt = str.charAt(length);
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                z11 = true;
            }
            if (cCharAt != '.') {
                break;
            }
        } while (z11);
        return false;
    }

    private static boolean x(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2') {
            return false;
        }
        return v(str, 2);
    }

    private void z(ByteArrayOutputStream byteArrayOutputStream, long j11) {
        byte[] bArr = new byte[9];
        int i11 = 8;
        bArr[8] = (byte) (((int) j11) & BR.liveTagVisible);
        while (j11 >= 128) {
            j11 >>= 7;
            i11--;
            bArr[i11] = (byte) ((((int) j11) & BR.liveTagVisible) | 128);
        }
        byteArrayOutputStream.write(bArr, i11, 9 - i11);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive == this) {
            return true;
        }
        if (aSN1Primitive instanceof m) {
            return this.f84930a.equals(((m) aSN1Primitive).f84930a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        byte[] bArrQ = q();
        pVar.c(6);
        pVar.i(bArrQ.length);
        pVar.d(bArrQ);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return this.f84930a.hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int length = q().length;
        return z1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public m n(String str) {
        return new m(this, str);
    }

    public String r() {
        return this.f84930a;
    }

    public String toString() {
        return r();
    }

    public m u() {
        a aVar = new a(q());
        ConcurrentMap<a, m> concurrentMap = f84929c;
        m mVar = concurrentMap.get(aVar);
        if (mVar != null) {
            return mVar;
        }
        m mVarPutIfAbsent = concurrentMap.putIfAbsent(aVar, this);
        return mVarPutIfAbsent == null ? this : mVarPutIfAbsent;
    }

    public boolean y(m mVar) {
        String strR = r();
        String strR2 = mVar.r();
        return strR.length() > strR2.length() && strR.charAt(strR2.length()) == '.' && strR.startsWith(strR2);
    }

    m(m mVar, String str) {
        if (!v(str, 0)) {
            throw new IllegalArgumentException("string " + str + " not a valid OID branch");
        }
        this.f84930a = mVar.r() + "." + str;
    }

    m(byte[] bArr) {
        int i11;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        BigInteger bigIntegerShiftLeft = null;
        int i12 = 0;
        long j11 = 0;
        while (i12 != bArr.length) {
            int i13 = bArr[i12] & 255;
            if (j11 <= 72057594037927808L) {
                i11 = i12;
                long j12 = j11 + ((long) (i13 & BR.liveTagVisible));
                if ((i13 & 128) == 0) {
                    if (z11) {
                        if (j12 < 40) {
                            stringBuffer.append('0');
                        } else if (j12 < 80) {
                            stringBuffer.append('1');
                            j12 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j12 -= 80;
                        }
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j12);
                    j11 = 0;
                } else {
                    j11 = j12 << 7;
                }
            } else {
                i11 = i12;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j11) : bigIntegerShiftLeft).or(BigInteger.valueOf(i13 & BR.liveTagVisible));
                if ((i13 & 128) == 0) {
                    if (z11) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z11 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j11 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
            i12 = i11 + 1;
        }
        this.f84930a = stringBuffer.toString();
        this.f84931b = org.bouncycastle.util.a.g(bArr);
    }
}
