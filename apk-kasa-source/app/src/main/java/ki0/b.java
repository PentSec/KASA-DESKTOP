package ki0;

import gi0.c;
import ii0.b0;
import ii0.h;
import ii0.n;
import ii0.w;
import ii0.y;
import ii0.z;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.z0;
import org.bouncycastle.cert.X509CertificateHolder;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f80850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f80851b;

    public b(c cVar, BigInteger bigInteger, z zVar, z zVar2, c cVar2, w wVar) {
        b0 b0Var = new b0();
        this.f80850a = b0Var;
        b0Var.e(new j(bigInteger));
        this.f80850a.d(cVar);
        this.f80850a.g(zVar);
        this.f80850a.b(zVar2);
        this.f80850a.h(cVar2);
        this.f80850a.i(wVar);
        this.f80851b = new n();
    }

    private static byte[] b(rj0.a aVar, l lVar) throws IOException {
        OutputStream outputStream = aVar.getOutputStream();
        lVar.encodeTo(outputStream, "DER");
        outputStream.close();
        return aVar.getSignature();
    }

    private static h c(y yVar, ii0.a aVar, byte[] bArr) {
        e eVar = new e();
        eVar.a(yVar);
        eVar.a(aVar);
        eVar.a(new l0(bArr));
        return h.h(new z0(eVar));
    }

    public X509CertificateHolder a(rj0.a aVar) {
        this.f80850a.f(aVar.a());
        if (!this.f80851b.b()) {
            this.f80850a.c(this.f80851b.a());
        }
        try {
            y yVarA = this.f80850a.a();
            return new X509CertificateHolder(c(yVarA, aVar.a(), b(aVar, yVarA)));
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot produce certificate signature");
        }
    }

    public b(c cVar, BigInteger bigInteger, Date date, Date date2, c cVar2, w wVar) {
        this(cVar, bigInteger, new z(date), new z(date2), cVar2, wVar);
    }
}
