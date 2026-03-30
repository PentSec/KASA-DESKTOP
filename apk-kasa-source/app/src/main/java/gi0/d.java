package gi0;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.m;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f76663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f76664b = new Vector();

    public d(e eVar) {
        this.f76663a = eVar;
    }

    public d a(a[] aVarArr) {
        this.f76664b.addElement(new b(aVarArr));
        return this;
    }

    public d b(m[] mVarArr, String[] strArr) {
        int length = strArr.length;
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[length];
        for (int i11 = 0; i11 != length; i11++) {
            aSN1EncodableArr[i11] = this.f76663a.b(mVarArr[i11], strArr[i11]);
        }
        return c(mVarArr, aSN1EncodableArr);
    }

    public d c(m[] mVarArr, ASN1Encodable[] aSN1EncodableArr) {
        a[] aVarArr = new a[mVarArr.length];
        for (int i11 = 0; i11 != mVarArr.length; i11++) {
            aVarArr[i11] = new a(mVarArr[i11], aSN1EncodableArr[i11]);
        }
        return a(aVarArr);
    }

    public d d(m mVar, String str) {
        e(mVar, this.f76663a.b(mVar, str));
        return this;
    }

    public d e(m mVar, ASN1Encodable aSN1Encodable) {
        this.f76664b.addElement(new b(mVar, aSN1Encodable));
        return this;
    }

    public c f() {
        int size = this.f76664b.size();
        b[] bVarArr = new b[size];
        for (int i11 = 0; i11 != size; i11++) {
            bVarArr[i11] = (b) this.f76664b.elementAt(i11);
        }
        return new c(this.f76663a, bVarArr);
    }
}
