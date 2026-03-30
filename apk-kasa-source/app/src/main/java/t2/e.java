package t2;

import java.io.IOException;
import k2.w;
import t2.i0;

/* JADX INFO: compiled from: Ac4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements k2.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k2.m f89542d = new k2.m() { // from class: t2.d
        @Override // k2.m
        public final k2.h[] c() {
            return e.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f89543a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89544b = new com.google.android.exoplayer2.util.d0(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89545c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] e() {
        return new k2.h[]{new e()};
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f89545c = false;
        this.f89543a.a();
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f89543a.e(output, new i0.d(0, 1));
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
            input.g(d0Var.d(), 0, 7);
            d0Var.P(0);
            int iJ = d0Var.J();
            if (iJ == 44096 || iJ == 44097) {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                int iE = com.google.android.exoplayer2.audio.c.e(d0Var.d(), iJ);
                if (iE == -1) {
                    return false;
                }
                input.k(iE - 7);
            } else {
                input.i();
                i13++;
                if (i13 - i11 >= 8192) {
                    return false;
                }
                input.k(i13);
                i12 = 0;
            }
        }
    }

    @Override // k2.h
    public int f(k2.i input, k2.v seekPosition) throws IOException {
        int i11 = input.read(this.f89544b.d(), 0, 16384);
        if (i11 == -1) {
            return -1;
        }
        this.f89544b.P(0);
        this.f89544b.O(i11);
        if (!this.f89545c) {
            this.f89543a.f(0L, 4);
            this.f89545c = true;
        }
        this.f89543a.c(this.f89544b);
        return 0;
    }

    @Override // k2.h
    public void release() {
    }
}
