package t2;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;
import t2.i0;

/* JADX INFO: compiled from: DvbSubtitleReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i0.a> f89661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k2.y[] f89662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f89666f;

    public l(List<i0.a> subtitleInfos) {
        this.f89661a = subtitleInfos;
        this.f89662b = new k2.y[subtitleInfos.size()];
    }

    private boolean b(com.google.android.exoplayer2.util.d0 data, int expectedValue) {
        if (data.a() == 0) {
            return false;
        }
        if (data.D() != expectedValue) {
            this.f89663c = false;
        }
        this.f89664d--;
        return this.f89663c;
    }

    @Override // t2.m
    public void a() {
        this.f89663c = false;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        if (this.f89663c) {
            if (this.f89664d != 2 || b(data, 32)) {
                if (this.f89664d != 1 || b(data, 0)) {
                    int iE = data.e();
                    int iA = data.a();
                    for (k2.y yVar : this.f89662b) {
                        data.P(iE);
                        yVar.b(data, iA);
                    }
                    this.f89665e += iA;
                }
            }
        }
    }

    @Override // t2.m
    public void d() {
        if (this.f89663c) {
            for (k2.y yVar : this.f89662b) {
                yVar.a(this.f89666f, 1, this.f89665e, 0, null);
            }
            this.f89663c = false;
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        for (int i11 = 0; i11 < this.f89662b.length; i11++) {
            i0.a aVar = this.f89661a.get(i11);
            idGenerator.a();
            k2.y yVarM = extractorOutput.m(idGenerator.c(), 3);
            yVarM.d(new Format.b().S(idGenerator.b()).e0("application/dvbsubs").T(Collections.singletonList(aVar.f89636c)).V(aVar.f89634a).E());
            this.f89662b[i11] = yVarM;
        }
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        if ((flags & 4) == 0) {
            return;
        }
        this.f89663c = true;
        this.f89666f = pesTimeUs;
        this.f89665e = 0;
        this.f89664d = 2;
    }
}
