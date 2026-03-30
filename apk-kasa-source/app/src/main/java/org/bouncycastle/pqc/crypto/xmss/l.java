package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f85404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85406d;

    protected static abstract class a<T extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f85408b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f85409c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f85410d = 0;

        protected a(int i11) {
            this.f85407a = i11;
        }

        protected abstract T e();

        protected T f(int i11) {
            this.f85410d = i11;
            return (T) e();
        }

        protected T g(int i11) {
            this.f85408b = i11;
            return (T) e();
        }

        protected T h(long j11) {
            this.f85409c = j11;
            return (T) e();
        }
    }

    protected l(a aVar) {
        this.f85403a = aVar.f85408b;
        this.f85404b = aVar.f85409c;
        this.f85405c = aVar.f85407a;
        this.f85406d = aVar.f85410d;
    }

    public final int a() {
        return this.f85406d;
    }

    protected final int b() {
        return this.f85403a;
    }

    protected final long c() {
        return this.f85404b;
    }

    protected byte[] d() {
        byte[] bArr = new byte[32];
        org.bouncycastle.util.f.d(this.f85403a, bArr, 0);
        org.bouncycastle.util.f.l(this.f85404b, bArr, 4);
        org.bouncycastle.util.f.d(this.f85405c, bArr, 12);
        org.bouncycastle.util.f.d(this.f85406d, bArr, 28);
        return bArr;
    }
}
