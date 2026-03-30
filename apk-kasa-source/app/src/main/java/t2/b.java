package t2;

import java.io.IOException;
import k2.w;
import t2.i0;

/* JADX INFO: compiled from: Ac3Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k2.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k2.m f89518d = new k2.m() { // from class: t2.a
        @Override // k2.m
        public final k2.h[] c() {
            return b.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f89519a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89520b = new com.google.android.exoplayer2.util.d0(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89521c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] e() {
        return new k2.h[]{new b()};
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f89521c = false;
        this.f89519a.a();
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f89519a.e(output, new i0.d(0, 1));
        output.l();
        output.g(new w.b(-9223372036854775807L));
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(10);
        int i11 = 0;
        while (true) {
            input.g(d0Var.d(), 0, 10);
            d0Var.P(0);
            if (d0Var.G() != 4801587) {
                break;
            }
            d0Var.Q(3);
            int iC = d0Var.C();
            i11 += iC + 10;
            input.k(iC);
        }
        input.i();
        input.k(i11);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            input.g(d0Var.d(), 0, 6);
            d0Var.P(0);
            if (d0Var.J() != 2935) {
                input.i();
                i13++;
                if (i13 - i11 >= 8192) {
                    return false;
                }
                input.k(i13);
                i12 = 0;
            } else {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                int iF = com.google.android.exoplayer2.audio.b.f(d0Var.d());
                if (iF == -1) {
                    return false;
                }
                input.k(iF - 6);
            }
        }
    }

    @Override // k2.h
    public int f(k2.i input, k2.v seekPosition) throws IOException {
        int i11 = input.read(this.f89520b.d(), 0, 2786);
        if (i11 == -1) {
            return -1;
        }
        this.f89520b.P(0);
        this.f89520b.O(i11);
        if (!this.f89521c) {
            this.f89519a.f(0L, 4);
            this.f89521c = true;
        }
        this.f89519a.c(this.f89520b);
        return 0;
    }

    @Override // k2.h
    public void release() {
    }
}
