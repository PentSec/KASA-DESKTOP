package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public class h0 extends w {
    public h0(int i11, ASN1Encodable aSN1Encodable) {
        super(true, i11, aSN1Encodable);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        Enumeration enumerationS;
        pVar.k(BR.playbackViewModel, this.f84968a);
        pVar.c(128);
        if (!this.f84969b) {
            if (this.f84970c) {
                pVar.j(this.f84971d);
            } else {
                ASN1Encodable aSN1Encodable = this.f84971d;
                if (aSN1Encodable instanceof n) {
                    enumerationS = aSN1Encodable instanceof b0 ? ((b0) aSN1Encodable).t() : new b0(((n) aSN1Encodable).p()).t();
                } else if (aSN1Encodable instanceof q) {
                    enumerationS = ((q) aSN1Encodable).r();
                } else {
                    if (!(aSN1Encodable instanceof s)) {
                        throw new ASN1Exception("not implemented: " + this.f84971d.getClass().getName());
                    }
                    enumerationS = ((s) aSN1Encodable).s();
                }
                while (enumerationS.hasMoreElements()) {
                    pVar.j((ASN1Encodable) enumerationS.nextElement());
                }
            }
        }
        pVar.c(0);
        pVar.c(0);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iB;
        if (this.f84969b) {
            return z1.b(this.f84968a) + 1;
        }
        int i11 = this.f84971d.c().i();
        if (this.f84970c) {
            iB = z1.b(this.f84968a) + z1.a(i11);
        } else {
            i11--;
            iB = z1.b(this.f84968a);
        }
        return iB + i11;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        if (this.f84969b || this.f84970c) {
            return true;
        }
        return this.f84971d.c().l().k();
    }

    public h0(boolean z11, int i11, ASN1Encodable aSN1Encodable) {
        super(z11, i11, aSN1Encodable);
    }
}
