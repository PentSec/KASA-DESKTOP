package t2;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import t2.i0;

/* JADX INFO: compiled from: PassthroughSectionPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class v implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Format f89835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o0 f89836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2.y f89837c;

    public v(String mimeType) {
        this.f89835a = new Format.b().e0(mimeType).E();
    }

    private void a() {
        com.google.android.exoplayer2.util.a.i(this.f89836b);
        s0.j(this.f89837c);
    }

    @Override // t2.b0
    public void b(o0 timestampAdjuster, k2.j extractorOutput, i0.d idGenerator) {
        this.f89836b = timestampAdjuster;
        idGenerator.a();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 5);
        this.f89837c = yVarM;
        yVarM.d(this.f89835a);
    }

    @Override // t2.b0
    public void c(com.google.android.exoplayer2.util.d0 sectionData) {
        a();
        long jD = this.f89836b.d();
        long jE = this.f89836b.e();
        if (jD == -9223372036854775807L || jE == -9223372036854775807L) {
            return;
        }
        Format format = this.f89835a;
        if (jE != format.f4042w) {
            Format formatE = format.a().i0(jE).E();
            this.f89835a = formatE;
            this.f89837c.d(formatE);
        }
        int iA = sectionData.a();
        this.f89837c.b(sectionData, iA);
        this.f89837c.a(jD, 1, iA, 0, null);
    }
}
