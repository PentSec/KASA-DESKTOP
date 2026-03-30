package o2;

import k2.j;
import k2.w;
import k2.x;
import k2.y;

/* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f83841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f83842b;

    /* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
    class a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f83843a;

        a(final w val$seekMap) {
            this.f83843a = val$seekMap;
        }

        @Override // k2.w
        public w.a d(long timeUs) {
            w.a aVarD = this.f83843a.d(timeUs);
            x xVar = aVarD.f80554a;
            x xVar2 = new x(xVar.f80559a, xVar.f80560b + d.this.f83841a);
            x xVar3 = aVarD.f80555b;
            return new w.a(xVar2, new x(xVar3.f80559a, xVar3.f80560b + d.this.f83841a));
        }

        @Override // k2.w
        public boolean e() {
            return this.f83843a.e();
        }

        @Override // k2.w
        public long i() {
            return this.f83843a.i();
        }
    }

    public d(long startOffset, j extractorOutput) {
        this.f83841a = startOffset;
        this.f83842b = extractorOutput;
    }

    @Override // k2.j
    public void g(w seekMap) {
        this.f83842b.g(new a(seekMap));
    }

    @Override // k2.j
    public void l() {
        this.f83842b.l();
    }

    @Override // k2.j
    public y m(int id2, int type) {
        return this.f83842b.m(id2, type);
    }
}
