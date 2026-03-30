package ii0;

import com.tplink.libtpmediastatistics.SSLClient;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.e1;

/* JADX INFO: loaded from: classes8.dex */
public class k extends org.bouncycastle.asn1.l implements org.bouncycastle.asn1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ASN1Encodable f78493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f78494b;

    public k(org.bouncycastle.asn1.w wVar) {
        int iQ = wVar.q();
        this.f78494b = iQ;
        this.f78493a = iQ == 0 ? p.h(wVar, false) : org.bouncycastle.asn1.s.p(wVar, false);
    }

    private void g(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(SSLClient.COLON);
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public static k h(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (obj instanceof org.bouncycastle.asn1.w) {
            return new k((org.bouncycastle.asn1.w) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static k i(org.bouncycastle.asn1.w wVar, boolean z11) {
        return h(org.bouncycastle.asn1.w.o(wVar, true));
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return new e1(false, this.f78494b, this.f78493a);
    }

    public String toString() {
        String string;
        String str;
        String strD = org.bouncycastle.util.i.d();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(strD);
        if (this.f78494b == 0) {
            string = this.f78493a.toString();
            str = "fullName";
        } else {
            string = this.f78493a.toString();
            str = "nameRelativeToCRLIssuer";
        }
        g(stringBuffer, strD, str, string);
        stringBuffer.append("]");
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
