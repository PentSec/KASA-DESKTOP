package ii0;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public class o extends org.bouncycastle.asn1.l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ASN1Encodable f78522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78523b;

    public o(int i11, ASN1Encodable aSN1Encodable) {
        this.f78522a = aSN1Encodable;
        this.f78523b = i11;
    }

    public static o g(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (obj instanceof org.bouncycastle.asn1.w) {
            org.bouncycastle.asn1.w wVar = (org.bouncycastle.asn1.w) obj;
            int iQ = wVar.q();
            switch (iQ) {
                case 0:
                    return new o(iQ, org.bouncycastle.asn1.q.o(wVar, false));
                case 1:
                    return new o(iQ, s0.o(wVar, false));
                case 2:
                    return new o(iQ, s0.o(wVar, false));
                case 3:
                    throw new IllegalArgumentException("unknown tag: " + iQ);
                case 4:
                    return new o(iQ, gi0.c.j(wVar, true));
                case 5:
                    return new o(iQ, org.bouncycastle.asn1.q.o(wVar, false));
                case 6:
                    return new o(iQ, s0.o(wVar, false));
                case 7:
                    return new o(iQ, org.bouncycastle.asn1.n.o(wVar, false));
                case 8:
                    return new o(iQ, org.bouncycastle.asn1.m.t(wVar, false));
            }
        }
        if (obj instanceof byte[]) {
            try {
                return g(ASN1Primitive.j((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78523b == 4 ? new e1(true, this.f78523b, this.f78522a) : new e1(false, this.f78523b, this.f78522a);
    }

    public ASN1Encodable h() {
        return this.f78522a;
    }

    public int i() {
        return this.f78523b;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r3 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            int r1 = r3.f78523b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            int r1 = r3.f78523b
            r2 = 1
            if (r1 == r2) goto L2f
            r2 = 2
            if (r1 == r2) goto L2f
            r2 = 4
            if (r1 == r2) goto L24
            r2 = 6
            if (r1 == r2) goto L2f
            org.bouncycastle.asn1.ASN1Encodable r1 = r3.f78522a
            java.lang.String r1 = r1.toString()
            goto L39
        L24:
            org.bouncycastle.asn1.ASN1Encodable r1 = r3.f78522a
            gi0.c r1 = gi0.c.i(r1)
            java.lang.String r1 = r1.toString()
            goto L39
        L2f:
            org.bouncycastle.asn1.ASN1Encodable r1 = r3.f78522a
            org.bouncycastle.asn1.s0 r1 = org.bouncycastle.asn1.s0.n(r1)
            java.lang.String r1 = r1.getString()
        L39:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ii0.o.toString():java.lang.String");
    }

    public o(gi0.c cVar) {
        this.f78522a = cVar;
        this.f78523b = 4;
    }
}
