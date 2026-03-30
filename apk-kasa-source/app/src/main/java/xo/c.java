package xo;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import k2.j;
import k2.y;
import t2.i0;
import t2.m;

/* JADX INFO: compiled from: PcmaReader.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f92862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y f92864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f92865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f92866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f92867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f92869h;

    public c(@Nullable String str, int i11) {
        this.f92862a = str;
        this.f92863b = i11;
    }

    private String b() {
        return this.f92863b == 0 ? MediaMimeType.AUDIO_G711_ALAW : MediaMimeType.AUDIO_G711_MLAW;
    }

    private void g(d0 d0Var) {
        int iA = d0Var.a();
        this.f92868g = iA;
        this.f92867f = ((((((long) iA) * 2000000) * 8) / 16) / 1) / 8000;
        if (!this.f92869h) {
            this.f92864c.d(new Format.b().S(this.f92865d).e0(b()).W(4096).H(1).f0(8000).V(this.f92862a).E());
            this.f92869h = true;
        }
        this.f92864c.b(d0Var, this.f92868g);
        this.f92864c.a(this.f92866e, 1, this.f92868g, 0, null);
        this.f92866e += this.f92867f;
    }

    @Override // t2.m
    public void c(d0 d0Var) throws ParserException {
        com.google.android.exoplayer2.util.a.i(this.f92864c);
        while (d0Var.a() > 0) {
            g(d0Var);
        }
    }

    @Override // t2.m
    public void e(j jVar, i0.d dVar) {
        dVar.a();
        this.f92865d = dVar.b();
        this.f92864c = jVar.m(dVar.c(), 1);
    }

    @Override // t2.m
    public void f(long j11, int i11) {
        this.f92866e = j11;
    }

    @Override // t2.m
    public void a() {
    }

    @Override // t2.m
    public void d() {
    }
}
