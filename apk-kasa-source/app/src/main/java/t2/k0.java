package t2;

import com.google.android.exoplayer2.Format;
import java.util.List;
import t2.i0;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: classes.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Format> f89659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k2.y[] f89660b;

    public k0(List<Format> closedCaptionFormats) {
        this.f89659a = closedCaptionFormats;
        this.f89660b = new k2.y[closedCaptionFormats.size()];
    }

    public void a(long pesTimeUs, com.google.android.exoplayer2.util.d0 userDataPayload) {
        if (userDataPayload.a() < 9) {
            return;
        }
        int iN = userDataPayload.n();
        int iN2 = userDataPayload.n();
        int iD = userDataPayload.D();
        if (iN == 434 && iN2 == 1195456820 && iD == 3) {
            k2.b.b(pesTimeUs, userDataPayload, this.f89660b);
        }
    }

    public void b(k2.j extractorOutput, i0.d idGenerator) {
        for (int i11 = 0; i11 < this.f89660b.length; i11++) {
            idGenerator.a();
            k2.y yVarM = extractorOutput.m(idGenerator.c(), 3);
            Format format = this.f89659a.get(i11);
            String str = format.f4038q;
            boolean z11 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.a.b(z11, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            yVarM.d(new Format.b().S(idGenerator.b()).e0(str).g0(format.f4029d).V(format.f4028c).F(format.Y).T(format.f4040s).E());
            this.f89660b[i11] = yVarM;
        }
    }
}
