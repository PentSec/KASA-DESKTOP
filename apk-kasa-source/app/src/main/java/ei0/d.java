package ei0;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f75227d = {-87, -42, -21, 69, -15, 60, 112, -126, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE, -60, -106, 123, BinaryMemcacheOpcodes.GATK, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, BinaryMemcacheOpcodes.GAT, 56, -39, 107, -16, 37, -54, 78, BinaryMemcacheOpcodes.QUITQ, -8, -23, 114, 13, -58, BinaryMemcacheOpcodes.INCREMENTQ, -76, HttpConstants.COLON, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, HttpConstants.COMMA, BinaryMemcacheOpcodes.QUITQ, -97, -48, BinaryMemcacheOpcodes.ADDQ, 62, 109, -72, -6, -59, 121, 4};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f75228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f75229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f75230c = f75227d;

    public d(b bVar) {
        this.f75229b = bVar;
    }

    public static byte[] h() {
        return org.bouncycastle.util.a.g(f75227d);
    }

    public static d j(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj == null) {
            throw new IllegalArgumentException("object parse error");
        }
        q qVarN = q.n(obj);
        d dVar = qVarN.q(0) instanceof m ? new d(m.s(qVarN.q(0))) : new d(b.k(qVarN.q(0)));
        if (qVarN.size() == 2) {
            byte[] bArrP = n.n(qVarN.q(1)).p();
            dVar.f75230c = bArrP;
            if (bArrP.length != f75227d.length) {
                throw new IllegalArgumentException("object parse error");
            }
        }
        return dVar;
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        ASN1Encodable aSN1Encodable = this.f75228a;
        if (aSN1Encodable == null) {
            aSN1Encodable = this.f75229b;
        }
        eVar.a(aSN1Encodable);
        if (!org.bouncycastle.util.a.c(this.f75230c, f75227d)) {
            eVar.a(new v0(this.f75230c));
        }
        return new z0(eVar);
    }

    public byte[] g() {
        return org.bouncycastle.util.a.g(this.f75230c);
    }

    public b i() {
        return this.f75229b;
    }

    public m k() {
        return this.f75228a;
    }

    public boolean l() {
        return this.f75228a != null;
    }

    public d(m mVar) {
        this.f75228a = mVar;
    }
}
