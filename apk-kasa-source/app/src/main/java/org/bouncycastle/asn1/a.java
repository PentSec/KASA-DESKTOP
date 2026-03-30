package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final boolean f84855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f84856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f84857c;

    a(boolean z11, int i11, byte[] bArr) {
        this.f84855a = z11;
        this.f84856b = i11;
        this.f84857c = org.bouncycastle.util.a.g(bArr);
    }

    public static a p(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        try {
            return p(ASN1Primitive.j((byte[]) obj));
        } catch (IOException e11) {
            throw new IllegalArgumentException("Failed to construct object from byte[]: " + e11.getMessage());
        }
    }

    private byte[] r(int i11, byte[] bArr) throws IOException {
        int i12;
        if ((bArr[0] & 31) == 31) {
            int i13 = bArr[1] & 255;
            if ((i13 & BR.liveTagVisible) == 0) {
                throw new IOException("corrupted stream - invalid high tag number found");
            }
            i12 = 2;
            while ((i13 & 128) != 0) {
                int i14 = i12 + 1;
                int i15 = bArr[i12] & 255;
                i12 = i14;
                i13 = i15;
            }
        } else {
            i12 = 1;
        }
        int length = (bArr.length - i12) + 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i12, bArr2, 1, length - 1);
        bArr2[0] = (byte) i11;
        return bArr2;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof a)) {
            return false;
        }
        a aVar = (a) aSN1Primitive;
        return this.f84855a == aVar.f84855a && this.f84856b == aVar.f84856b && org.bouncycastle.util.a.c(this.f84857c, aVar.f84857c);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.f(this.f84855a ? 96 : 64, this.f84856b, this.f84857c);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        boolean z11 = this.f84855a;
        return ((z11 ? 1 : 0) ^ this.f84856b) ^ org.bouncycastle.util.a.w(this.f84857c);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        return z1.b(this.f84856b) + z1.a(this.f84857c.length) + this.f84857c.length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean k() {
        return this.f84855a;
    }

    public int n() {
        return this.f84856b;
    }

    public byte[] o() {
        return org.bouncycastle.util.a.g(this.f84857c);
    }

    public ASN1Primitive q(int i11) throws IOException {
        if (i11 >= 31) {
            throw new IOException("unsupported tag number");
        }
        byte[] bArrE = e();
        byte[] bArrR = r(i11, bArrE);
        if ((bArrE[0] & 32) != 0) {
            bArrR[0] = (byte) (bArrR[0] | 32);
        }
        return ASN1Primitive.j(bArrR);
    }

    public String toString() {
        String strD;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        if (k()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(n()));
        stringBuffer.append("]");
        if (this.f84857c != null) {
            stringBuffer.append(" #");
            strD = org.bouncycastle.util.encoders.d.d(this.f84857c);
        } else {
            strD = " #null";
        }
        stringBuffer.append(strD);
        stringBuffer.append(SSLClient.WHITE_SPACE);
        return stringBuffer.toString();
    }
}
