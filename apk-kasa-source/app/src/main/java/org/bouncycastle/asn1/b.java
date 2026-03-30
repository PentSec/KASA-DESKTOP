package org.bouncycastle.asn1;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f84861c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f84862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f84863b;

    public b(byte[] bArr, int i11) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i11 != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i11 > 7 || i11 < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f84862a = org.bouncycastle.util.a.g(bArr);
        this.f84863b = i11;
    }

    protected static byte[] n(byte[] bArr, int i11) {
        byte[] bArrG = org.bouncycastle.util.a.g(bArr);
        if (i11 > 0) {
            int length = bArr.length - 1;
            bArrG[length] = (byte) ((255 << i11) & bArrG[length]);
        }
        return bArrG;
    }

    static b o(int i11, InputStream inputStream) throws IOException {
        if (i11 < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int i12 = inputStream.read();
        int i13 = i11 - 1;
        byte[] bArr = new byte[i13];
        if (i13 != 0) {
            if (hk0.b.c(inputStream, bArr) != i13) {
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            if (i12 > 0 && i12 < 8) {
                byte b11 = bArr[i13 - 1];
                if (b11 != ((byte) ((255 << i12) & b11))) {
                    return new l1(bArr, i12);
                }
            }
        }
        return new l0(bArr, i12);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    protected boolean g(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof b)) {
            return false;
        }
        b bVar = (b) aSN1Primitive;
        return this.f84863b == bVar.f84863b && org.bouncycastle.util.a.c(p(), bVar.p());
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new p(byteArrayOutputStream).j(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i11 = 0; i11 != byteArray.length; i11++) {
                char[] cArr = f84861c;
                stringBuffer.append(cArr[(byteArray[i11] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i11] & BinaryMemcacheOpcodes.PREPEND]);
            }
            return stringBuffer.toString();
        } catch (IOException e11) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e11.getMessage(), e11);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return this.f84863b ^ org.bouncycastle.util.a.w(p());
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        return new l0(this.f84862a, this.f84863b);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive m() {
        return new l1(this.f84862a, this.f84863b);
    }

    public byte[] p() {
        return n(this.f84862a, this.f84863b);
    }

    public byte[] q() {
        if (this.f84863b == 0) {
            return org.bouncycastle.util.a.g(this.f84862a);
        }
        throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
    }

    public int r() {
        return this.f84863b;
    }

    public String toString() {
        return getString();
    }
}
