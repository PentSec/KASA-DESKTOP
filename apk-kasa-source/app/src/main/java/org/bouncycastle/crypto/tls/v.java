package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class v extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected p0 f85193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected z0 f85194j;

    public v(h0 h0Var, p0 p0Var, z0 z0Var) {
        super(h0Var);
        this.f85193i = p0Var;
        this.f85194j = z0Var;
    }

    protected u0 D(int i11) {
        return new b1(i11, this.f85051c, this.f85194j, null, this.f85193i, null, this.f85052d, this.f85053e, this.f85054f);
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public int[] c() {
        return new int[]{49207, 49205};
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public e0 i() throws IOException {
        throw new TlsFatalAlert((short) 80);
    }

    @Override // org.bouncycastle.crypto.tls.i0
    public u0 r() throws IOException {
        int iD = i1.D(this.f85055g);
        if (iD != 24) {
            switch (iD) {
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new TlsFatalAlert((short) 80);
            }
        }
        return D(iD);
    }

    public v(h0 h0Var, z0 z0Var) {
        this(h0Var, new o(), z0Var);
    }

    public v(z0 z0Var) {
        this(new n(), z0Var);
    }
}
