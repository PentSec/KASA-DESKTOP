package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.l;

/* JADX INFO: loaded from: classes8.dex */
final class f extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f85378g;

    private f(b bVar) {
        super(bVar);
        this.f85376e = bVar.f85379e;
        this.f85377f = bVar.f85380f;
        this.f85378g = bVar.f85381g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.l
    protected byte[] d() {
        byte[] bArrD = super.d();
        org.bouncycastle.util.f.d(this.f85376e, bArrD, 16);
        org.bouncycastle.util.f.d(this.f85377f, bArrD, 20);
        org.bouncycastle.util.f.d(this.f85378g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f85376e;
    }

    protected int f() {
        return this.f85377f;
    }

    protected int g() {
        return this.f85378g;
    }

    protected static class b extends l.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f85379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f85380f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f85381g;

        protected b() {
            super(1);
            this.f85379e = 0;
            this.f85380f = 0;
            this.f85381g = 0;
        }

        protected l l() {
            return new f(this);
        }

        protected b n(int i11) {
            this.f85379e = i11;
            return this;
        }

        protected b o(int i11) {
            this.f85380f = i11;
            return this;
        }

        protected b p(int i11) {
            this.f85381g = i11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.bouncycastle.pqc.crypto.xmss.l.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }
    }
}
