package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f85084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Vector f85085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected n0 f85086c;

    protected d(int i11, Vector vector) {
        this.f85084a = i11;
        this.f85085b = vector;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    @Override // org.bouncycastle.crypto.tls.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(org.bouncycastle.crypto.tls.n0 r4) {
        /*
            r3 = this;
            r3.f85086c = r4
            org.bouncycastle.crypto.tls.w r4 = r4.a()
            boolean r0 = org.bouncycastle.crypto.tls.i1.K(r4)
            if (r0 == 0) goto L41
            java.util.Vector r4 = r3.f85085b
            if (r4 != 0) goto L45
            int r4 = r3.f85084a
            r0 = 1
            if (r4 == r0) goto L3a
            r0 = 3
            if (r4 == r0) goto L35
            r0 = 5
            if (r4 == r0) goto L3a
            r0 = 7
            if (r4 == r0) goto L35
            r0 = 9
            if (r4 == r0) goto L3a
            switch(r4) {
                case 13: goto L45;
                case 14: goto L45;
                case 15: goto L3a;
                case 16: goto L30;
                case 17: goto L30;
                case 18: goto L3a;
                case 19: goto L3a;
                default: goto L25;
            }
        L25:
            switch(r4) {
                case 21: goto L45;
                case 22: goto L35;
                case 23: goto L3a;
                case 24: goto L45;
                default: goto L28;
            }
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "unsupported key exchange algorithm"
            r4.<init>(r0)
            throw r4
        L30:
            java.util.Vector r4 = org.bouncycastle.crypto.tls.i1.x()
            goto L3e
        L35:
            java.util.Vector r4 = org.bouncycastle.crypto.tls.i1.w()
            goto L3e
        L3a:
            java.util.Vector r4 = org.bouncycastle.crypto.tls.i1.y()
        L3e:
            r3.f85085b = r4
            goto L45
        L41:
            java.util.Vector r0 = r3.f85085b
            if (r0 != 0) goto L46
        L45:
            return
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "supported_signature_algorithms not allowed for "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.tls.d.a(org.bouncycastle.crypto.tls.n0):void");
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public void h() throws IOException {
        if (i()) {
            throw new TlsFatalAlert((short) 10);
        }
    }

    public abstract boolean i();

    @Override // org.bouncycastle.crypto.tls.u0
    public void b() throws IOException {
    }

    @Override // org.bouncycastle.crypto.tls.u0
    public void d(h hVar) throws IOException {
    }
}
