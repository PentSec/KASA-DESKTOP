package gi0;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class c extends l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e f76658e = hi0.b.O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f76659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f76661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b[] f76662d;

    public c(e eVar, c cVar) {
        this.f76662d = cVar.f76662d;
        this.f76661c = eVar;
    }

    private b[] g(b[] bVarArr) {
        int length = bVarArr.length;
        b[] bVarArr2 = new b[length];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
        return bVarArr2;
    }

    public static c h(e eVar, Object obj) {
        if (obj instanceof c) {
            return new c(eVar, (c) obj);
        }
        if (obj != null) {
            return new c(eVar, q.n(obj));
        }
        return null;
    }

    public static c i(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(q.n(obj));
        }
        return null;
    }

    public static c j(w wVar, boolean z11) {
        return i(q.o(wVar, true));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return new z0(this.f76662d);
    }

    @Override // org.bouncycastle.asn1.l
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) && !(obj instanceof q)) {
            return false;
        }
        if (c().equals(((ASN1Encodable) obj).c())) {
            return true;
        }
        try {
            return this.f76661c.d(this, new c(q.n(((ASN1Encodable) obj).c())));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.asn1.l
    public int hashCode() {
        if (this.f76659a) {
            return this.f76660b;
        }
        this.f76659a = true;
        int iF = this.f76661c.f(this);
        this.f76660b = iF;
        return iF;
    }

    public b[] k() {
        b[] bVarArr = this.f76662d;
        int length = bVarArr.length;
        b[] bVarArr2 = new b[length];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
        return bVarArr2;
    }

    public String toString() {
        return this.f76661c.c(this);
    }

    public c(e eVar, String str) {
        this(eVar.a(str));
        this.f76661c = eVar;
    }

    private c(e eVar, q qVar) {
        this.f76661c = eVar;
        this.f76662d = new b[qVar.size()];
        Enumeration enumerationR = qVar.r();
        int i11 = 0;
        while (enumerationR.hasMoreElements()) {
            this.f76662d[i11] = b.h(enumerationR.nextElement());
            i11++;
        }
    }

    public c(e eVar, b[] bVarArr) {
        this.f76662d = g(bVarArr);
        this.f76661c = eVar;
    }

    public c(String str) {
        this(f76658e, str);
    }

    private c(q qVar) {
        this(f76658e, qVar);
    }

    public c(b[] bVarArr) {
        this(f76658e, bVarArr);
    }
}
