package org.bouncycastle.asn1;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class q1 extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f84945e = new byte[0];

    public q1(boolean z11, int i11, ASN1Encodable aSN1Encodable) {
        super(z11, i11, aSN1Encodable);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        boolean z11 = this.f84969b;
        int i11 = BR.playbackViewModel;
        if (z11) {
            pVar.f(BR.playbackViewModel, this.f84968a, f84945e);
            return;
        }
        ASN1Primitive aSN1PrimitiveM = this.f84971d.c().m();
        if (this.f84970c) {
            pVar.k(BR.playbackViewModel, this.f84968a);
            pVar.i(aSN1PrimitiveM.i());
            pVar.j(aSN1PrimitiveM);
        } else {
            if (!aSN1PrimitiveM.k()) {
                i11 = 128;
            }
            pVar.k(i11, this.f84968a);
            pVar.h(aSN1PrimitiveM);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        int iB;
        if (this.f84969b) {
            return z1.b(this.f84968a) + 1;
        }
        int i11 = this.f84971d.c().m().i();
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
        return this.f84971d.c().m().k();
    }
}
