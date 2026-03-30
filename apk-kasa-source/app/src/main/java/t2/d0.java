package t2;

import com.google.android.exoplayer2.Format;
import java.util.List;
import t2.i0;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Format> f89540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k2.y[] f89541b;

    public d0(List<Format> closedCaptionFormats) {
        this.f89540a = closedCaptionFormats;
        this.f89541b = new k2.y[closedCaptionFormats.size()];
    }

    public void a(long pesTimeUs, com.google.android.exoplayer2.util.d0 seiBuffer) {
        k2.b.a(pesTimeUs, seiBuffer, this.f89541b);
    }

    public void b(k2.j extractorOutput, i0.d idGenerator) {
        for (int i11 = 0; i11 < this.f89541b.length; i11++) {
            idGenerator.a();
            k2.y yVarM = extractorOutput.m(idGenerator.c(), 3);
            Format format = this.f89540a.get(i11);
            String str = format.f4038q;
            boolean z11 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.a.b(z11, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            String strB = format.f4026a;
            if (strB == null) {
                strB = idGenerator.b();
            }
            yVarM.d(new Format.b().S(strB).e0(str).g0(format.f4029d).V(format.f4028c).F(format.Y).T(format.f4040s).E());
            this.f89541b[i11] = yVarM;
        }
    }
}
