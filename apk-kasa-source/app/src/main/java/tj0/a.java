package tj0;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.pkcs.PKCSIOException;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ai0.a[] f90144b = new ai0.a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ai0.b f90145a;

    public a(ai0.b bVar) {
        if (bVar == null) {
            throw new NullPointerException("certificationRequest cannot be null");
        }
        this.f90145a = bVar;
    }

    private static ai0.b a(byte[] bArr) throws IOException {
        try {
            ai0.b bVarG = ai0.b.g(ASN1Primitive.j(bArr));
            if (bVarG != null) {
                return bVarG;
            }
            throw new PKCSIOException("empty data passed to constructor");
        } catch (ClassCastException e11) {
            throw new PKCSIOException("malformed data: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new PKCSIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    public ai0.b b() {
        return this.f90145a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return b().equals(((a) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public a(byte[] bArr) throws IOException {
        this(a(bArr));
    }
}
