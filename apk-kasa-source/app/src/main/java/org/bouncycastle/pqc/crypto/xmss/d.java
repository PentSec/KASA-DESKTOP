package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.l;

/* JADX INFO: loaded from: classes8.dex */
final class d extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f85371g;

    private d(b bVar) {
        super(bVar);
        this.f85369e = 0;
        this.f85370f = bVar.f85372e;
        this.f85371g = bVar.f85373f;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.l
    protected byte[] d() {
        byte[] bArrD = super.d();
        org.bouncycastle.util.f.d(this.f85369e, bArrD, 16);
        org.bouncycastle.util.f.d(this.f85370f, bArrD, 20);
        org.bouncycastle.util.f.d(this.f85371g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f85370f;
    }

    protected int f() {
        return this.f85371g;
    }

    protected static class b extends l.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f85372e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f85373f;

        protected b() {
            super(2);
            this.f85372e = 0;
            this.f85373f = 0;
        }

        protected l k() {
            return new d(this);
        }

        protected b m(int i11) {
            this.f85372e = i11;
            return this;
        }

        protected b n(int i11) {
            this.f85373f = i11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.bouncycastle.pqc.crypto.xmss.l.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }
    }
}
