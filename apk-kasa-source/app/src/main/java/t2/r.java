package t2;

import com.google.android.exoplayer2.Format;
import t2.i0;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89791a = new com.google.android.exoplayer2.util.d0(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k2.y f89792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f89794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89796f;

    @Override // t2.m
    public void a() {
        this.f89793c = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89792b);
        if (this.f89793c) {
            int iA = data.a();
            int i11 = this.f89796f;
            if (i11 < 10) {
                int iMin = Math.min(iA, 10 - i11);
                System.arraycopy(data.d(), data.e(), this.f89791a.d(), this.f89796f, iMin);
                if (this.f89796f + iMin == 10) {
                    this.f89791a.P(0);
                    if (73 != this.f89791a.D() || 68 != this.f89791a.D() || 51 != this.f89791a.D()) {
                        com.google.android.exoplayer2.util.s.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f89793c = false;
                        return;
                    } else {
                        this.f89791a.Q(3);
                        this.f89795e = this.f89791a.C() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f89795e - this.f89796f);
            this.f89792b.b(data, iMin2);
            this.f89796f += iMin2;
        }
    }

    @Override // t2.m
    public void d() {
        int i11;
        com.google.android.exoplayer2.util.a.i(this.f89792b);
        if (this.f89793c && (i11 = this.f89795e) != 0 && this.f89796f == i11) {
            this.f89792b.a(this.f89794d, 1, i11, 0, null);
            this.f89793c = false;
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 5);
        this.f89792b = yVarM;
        yVarM.d(new Format.b().S(idGenerator.b()).e0("application/id3").E());
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        if ((flags & 4) == 0) {
            return;
        }
        this.f89793c = true;
        this.f89794d = pesTimeUs;
        this.f89795e = 0;
        this.f89796f = 0;
    }
}
