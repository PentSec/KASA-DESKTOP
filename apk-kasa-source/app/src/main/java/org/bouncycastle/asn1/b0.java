package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n[] f84865c;

    class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f84866a = 0;

        a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f84866a < b0.this.f84865c.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            n[] nVarArr = b0.this.f84865c;
            int i11 = this.f84866a;
            this.f84866a = i11 + 1;
            return nVarArr[i11];
        }
    }

    public b0(byte[] bArr) {
        this(bArr, 1000);
    }

    static b0 r(q qVar) {
        n[] nVarArr = new n[qVar.size()];
        Enumeration enumerationR = qVar.r();
        int i11 = 0;
        while (enumerationR.hasMoreElements()) {
            nVarArr[i11] = (n) enumerationR.nextElement();
            i11++;
        }
        return new b0(nVarArr);
    }

    private Vector s() {
        Vector vector = new Vector();
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f84934a;
            if (i11 >= bArr.length) {
                return vector;
            }
            int i12 = this.f84864b;
            int length = (i11 + i12 > bArr.length ? bArr.length : i12 + i11) - i11;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i11, bArr2, 0, length);
            vector.addElement(new v0(bArr2));
            i11 += this.f84864b;
        }
    }

    private static byte[] u(n[] nVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i11 = 0; i11 != nVarArr.length; i11++) {
            try {
                byteArrayOutputStream.write(((v0) nVarArr[i11]).p());
            } catch (IOException e11) {
                throw new IllegalArgumentException("exception converting octets " + e11.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(nVarArr[i11].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public void h(p pVar) throws IOException {
        pVar.c(36);
        pVar.c(128);
        Enumeration enumerationT = t();
        while (enumerationT.hasMoreElements()) {
            pVar.j((ASN1Encodable) enumerationT.nextElement());
        }
        pVar.c(0);
        pVar.c(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        Enumeration enumerationT = t();
        int i11 = 0;
        while (enumerationT.hasMoreElements()) {
            i11 += ((ASN1Encodable) enumerationT.nextElement()).c().i();
        }
        return i11 + 2 + 2;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return true;
    }

    @Override // org.bouncycastle.asn1.n
    public byte[] p() {
        return this.f84934a;
    }

    public Enumeration t() {
        return this.f84865c == null ? s().elements() : new a();
    }

    public b0(byte[] bArr, int i11) {
        this(bArr, null, i11);
    }

    private b0(byte[] bArr, n[] nVarArr, int i11) {
        super(bArr);
        this.f84865c = nVarArr;
        this.f84864b = i11;
    }

    public b0(n[] nVarArr) {
        this(nVarArr, 1000);
    }

    public b0(n[] nVarArr, int i11) {
        this(u(nVarArr), nVarArr, i11);
    }
}
