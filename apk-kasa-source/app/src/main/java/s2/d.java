package s2;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import k2.m;
import k2.v;
import k2.y;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements k2.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f88551d = new m() { // from class: s2.c
        @Override // k2.m
        public final k2.h[] c() {
            return d.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k2.j f88552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f88553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f88554c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] e() {
        return new k2.h[]{new d()};
    }

    private static d0 g(d0 scratch) {
        scratch.P(0);
        return scratch;
    }

    private boolean h(k2.i input) throws IOException {
        f fVar = new f();
        if (fVar.a(input, true) && (fVar.f88561b & 2) == 2) {
            int iMin = Math.min(fVar.f88568i, 8);
            d0 d0Var = new d0(iMin);
            input.g(d0Var.d(), 0, iMin);
            if (b.p(g(d0Var))) {
                this.f88553b = new b();
            } else if (j.r(g(d0Var))) {
                this.f88553b = new j();
            } else if (h.o(g(d0Var))) {
                this.f88553b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        i iVar = this.f88553b;
        if (iVar != null) {
            iVar.m(position, timeUs);
        }
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f88552a = output;
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        try {
            return h(input);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // k2.h
    public int f(k2.i input, v seekPosition) throws IOException {
        com.google.android.exoplayer2.util.a.i(this.f88552a);
        if (this.f88553b == null) {
            if (!h(input)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            input.i();
        }
        if (!this.f88554c) {
            y yVarM = this.f88552a.m(0, 1);
            this.f88552a.l();
            this.f88553b.d(this.f88552a, yVarM);
            this.f88554c = true;
        }
        return this.f88553b.g(input, seekPosition);
    }

    @Override // k2.h
    public void release() {
    }
}
