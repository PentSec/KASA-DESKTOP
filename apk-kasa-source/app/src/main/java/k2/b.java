package k2;

import com.google.android.exoplayer2.util.d0;

/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(long presentationTimeUs, d0 seiBuffer, y[] outputs) {
        while (true) {
            if (seiBuffer.a() <= 1) {
                return;
            }
            int iC = c(seiBuffer);
            int iC2 = c(seiBuffer);
            int iE = seiBuffer.e() + iC2;
            if (iC2 == -1 || iC2 > seiBuffer.a()) {
                com.google.android.exoplayer2.util.s.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iE = seiBuffer.f();
            } else if (iC == 4 && iC2 >= 8) {
                int iD = seiBuffer.D();
                int iJ = seiBuffer.J();
                int iN = iJ == 49 ? seiBuffer.n() : 0;
                int iD2 = seiBuffer.D();
                if (iJ == 47) {
                    seiBuffer.Q(1);
                }
                boolean z11 = iD == 181 && (iJ == 49 || iJ == 47) && iD2 == 3;
                if (iJ == 49) {
                    z11 &= iN == 1195456820;
                }
                if (z11) {
                    b(presentationTimeUs, seiBuffer, outputs);
                }
            }
            seiBuffer.P(iE);
        }
    }

    public static void b(long presentationTimeUs, d0 ccDataBuffer, y[] outputs) {
        int iD = ccDataBuffer.D();
        if ((iD & 64) != 0) {
            ccDataBuffer.Q(1);
            int i11 = (iD & 31) * 3;
            int iE = ccDataBuffer.e();
            for (y yVar : outputs) {
                ccDataBuffer.P(iE);
                yVar.b(ccDataBuffer, i11);
                yVar.a(presentationTimeUs, 1, i11, 0, null);
            }
        }
    }

    private static int c(d0 buffer) {
        int i11 = 0;
        while (buffer.a() != 0) {
            int iD = buffer.D();
            i11 += iD;
            if (iD != 255) {
                return i11;
            }
        }
        return -1;
    }
}
