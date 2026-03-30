package s2;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.l0;
import com.google.android.exoplayer2.util.d0;
import java.util.Arrays;
import s2.i;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f88571o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f88572n;

    h() {
    }

    private long n(byte[] packet) {
        int i11;
        int i12 = packet[0] & 255;
        int i13 = i12 & 3;
        if (i13 != 0) {
            i11 = 2;
            if (i13 != 1 && i13 != 2) {
                i11 = packet[1] & 63;
            }
        } else {
            i11 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        return ((long) i11) * ((long) (i14 >= 16 ? 2500 << i15 : i14 >= 12 ? 10000 << (i15 & 1) : i15 == 3 ? 60000 : 10000 << i15));
    }

    public static boolean o(d0 data) {
        int iA = data.a();
        byte[] bArr = f88571o;
        if (iA < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        data.j(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // s2.i
    protected long f(d0 packet) {
        return c(n(packet.d()));
    }

    @Override // s2.i
    protected boolean h(d0 packet, long position, i.b setupData) {
        if (this.f88572n) {
            com.google.android.exoplayer2.util.a.e(setupData.f88586a);
            boolean z11 = packet.n() == 1332770163;
            packet.P(0);
            return z11;
        }
        byte[] bArrCopyOf = Arrays.copyOf(packet.d(), packet.f());
        setupData.f88586a = new Format.b().e0("audio/opus").H(l0.c(bArrCopyOf)).f0(48000).T(l0.a(bArrCopyOf)).E();
        this.f88572n = true;
        return true;
    }

    @Override // s2.i
    protected void l(boolean headerData) {
        super.l(headerData);
        if (headerData) {
            this.f88572n = false;
        }
    }
}
