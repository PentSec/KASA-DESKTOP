package ii0;

import com.tplink.libtpmediastatistics.SSLClient;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;

/* JADX INFO: loaded from: classes8.dex */
public class s extends org.bouncycastle.asn1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f78532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f78535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f78536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private org.bouncycastle.asn1.q f78538g;

    private s(org.bouncycastle.asn1.q qVar) {
        this.f78538g = qVar;
        for (int i11 = 0; i11 != qVar.size(); i11++) {
            org.bouncycastle.asn1.w wVarN = org.bouncycastle.asn1.w.n(qVar.q(i11));
            int iQ = wVarN.q();
            if (iQ == 0) {
                this.f78532a = k.i(wVarN, true);
            } else if (iQ == 1) {
                this.f78533b = org.bouncycastle.asn1.c.p(wVarN, false).r();
            } else if (iQ == 2) {
                this.f78534c = org.bouncycastle.asn1.c.p(wVarN, false).r();
            } else if (iQ == 3) {
                this.f78535d = new v(l0.u(wVarN, false));
            } else if (iQ == 4) {
                this.f78536e = org.bouncycastle.asn1.c.p(wVarN, false).r();
            } else {
                if (iQ != 5) {
                    throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                }
                this.f78537f = org.bouncycastle.asn1.c.p(wVarN, false).r();
            }
        }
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

    private String h(boolean z11) {
        return z11 ? "true" : "false";
    }

    public static s i(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj != null) {
            return new s(org.bouncycastle.asn1.q.n(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        return this.f78538g;
    }

    public boolean j() {
        return this.f78536e;
    }

    public String toString() {
        String strD = org.bouncycastle.util.i.d();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(strD);
        k kVar = this.f78532a;
        if (kVar != null) {
            g(stringBuffer, strD, "distributionPoint", kVar.toString());
        }
        boolean z11 = this.f78533b;
        if (z11) {
            g(stringBuffer, strD, "onlyContainsUserCerts", h(z11));
        }
        boolean z12 = this.f78534c;
        if (z12) {
            g(stringBuffer, strD, "onlyContainsCACerts", h(z12));
        }
        v vVar = this.f78535d;
        if (vVar != null) {
            g(stringBuffer, strD, "onlySomeReasons", vVar.toString());
        }
        boolean z13 = this.f78537f;
        if (z13) {
            g(stringBuffer, strD, "onlyContainsAttributeCerts", h(z13));
        }
        boolean z14 = this.f78536e;
        if (z14) {
            g(stringBuffer, strD, "indirectCRL", h(z14));
        }
        stringBuffer.append("]");
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
