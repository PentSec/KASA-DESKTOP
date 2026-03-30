package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.l;

/* JADX INFO: loaded from: classes8.dex */
final class g extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f85384g;

    private g(b bVar) {
        super(bVar);
        this.f85382e = bVar.f85385e;
        this.f85383f = bVar.f85386f;
        this.f85384g = bVar.f85387g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.l
    protected byte[] d() {
        byte[] bArrD = super.d();
        org.bouncycastle.util.f.d(this.f85382e, bArrD, 16);
        org.bouncycastle.util.f.d(this.f85383f, bArrD, 20);
        org.bouncycastle.util.f.d(this.f85384g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f85383f;
    }

    protected int f() {
        return this.f85384g;
    }

    protected int g() {
        return this.f85382e;
    }

    protected static class b extends l.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f85385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f85386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f85387g;

        protected b() {
            super(0);
            this.f85385e = 0;
            this.f85386f = 0;
            this.f85387g = 0;
        }

        protected l l() {
            return new g(this);
        }

        protected b n(int i11) {
            this.f85386f = i11;
            return this;
        }

        protected b o(int i11) {
            this.f85387g = i11;
            return this;
        }

        protected b p(int i11) {
            this.f85385e = i11;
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
