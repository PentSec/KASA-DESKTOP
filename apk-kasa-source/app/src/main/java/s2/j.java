package s2;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import k2.a0;
import s2.i;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private a f88588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f88589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f88590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private a0.d f88591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private a0.b f88592r;

    /* JADX INFO: compiled from: VorbisReader.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0.d f88593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a0.b f88594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f88595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a0.c[] f88596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f88597e;

        public a(a0.d idHeader, a0.b commentHeader, byte[] setupHeaderData, a0.c[] modes, int iLogModes) {
            this.f88593a = idHeader;
            this.f88594b = commentHeader;
            this.f88595c = setupHeaderData;
            this.f88596d = modes;
            this.f88597e = iLogModes;
        }
    }

    j() {
    }

    @VisibleForTesting
    static void n(d0 buffer, long packetSampleCount) {
        if (buffer.b() < buffer.f() + 4) {
            buffer.M(Arrays.copyOf(buffer.d(), buffer.f() + 4));
        } else {
            buffer.O(buffer.f() + 4);
        }
        byte[] bArrD = buffer.d();
        bArrD[buffer.f() - 4] = (byte) (packetSampleCount & 255);
        bArrD[buffer.f() - 3] = (byte) ((packetSampleCount >>> 8) & 255);
        bArrD[buffer.f() - 2] = (byte) ((packetSampleCount >>> 16) & 255);
        bArrD[buffer.f() - 1] = (byte) ((packetSampleCount >>> 24) & 255);
    }

    private static int o(byte firstByteOfAudioPacket, a vorbisSetup) {
        return !vorbisSetup.f88596d[p(firstByteOfAudioPacket, vorbisSetup.f88597e, 1)].f80477a ? vorbisSetup.f88593a.f80487g : vorbisSetup.f88593a.f80488h;
    }

    @VisibleForTesting
    static int p(byte src, int length, int leastSignificantBitIndex) {
        return (src >> leastSignificantBitIndex) & (255 >>> (8 - length));
    }

    public static boolean r(d0 data) {
        try {
            return a0.l(1, data, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // s2.i
    protected void e(long currentGranule) {
        super.e(currentGranule);
        this.f88590p = currentGranule != 0;
        a0.d dVar = this.f88591q;
        this.f88589o = dVar != null ? dVar.f80487g : 0;
    }

    @Override // s2.i
    protected long f(d0 packet) {
        if ((packet.d()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(packet.d()[0], (a) com.google.android.exoplayer2.util.a.i(this.f88588n));
        long j11 = this.f88590p ? (this.f88589o + iO) / 4 : 0;
        n(packet, j11);
        this.f88590p = true;
        this.f88589o = iO;
        return j11;
    }

    @Override // s2.i
    protected boolean h(d0 packet, long position, i.b setupData) throws IOException {
        if (this.f88588n != null) {
            com.google.android.exoplayer2.util.a.e(setupData.f88586a);
            return false;
        }
        a aVarQ = q(packet);
        this.f88588n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        a0.d dVar = aVarQ.f88593a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f80490j);
        arrayList.add(aVarQ.f88595c);
        setupData.f88586a = new Format.b().e0("audio/vorbis").G(dVar.f80485e).Z(dVar.f80484d).H(dVar.f80482b).f0(dVar.f80483c).T(arrayList).E();
        return true;
    }

    @Override // s2.i
    protected void l(boolean headerData) {
        super.l(headerData);
        if (headerData) {
            this.f88588n = null;
            this.f88591q = null;
            this.f88592r = null;
        }
        this.f88589o = 0;
        this.f88590p = false;
    }

    @Nullable
    @VisibleForTesting
    a q(d0 scratch) throws IOException {
        a0.d dVar = this.f88591q;
        if (dVar == null) {
            this.f88591q = a0.j(scratch);
            return null;
        }
        a0.b bVar = this.f88592r;
        if (bVar == null) {
            this.f88592r = a0.h(scratch);
            return null;
        }
        byte[] bArr = new byte[scratch.f()];
        System.arraycopy(scratch.d(), 0, bArr, 0, scratch.f());
        return new a(dVar, bVar, bArr, a0.k(scratch, dVar.f80482b), a0.a(r4.length - 1));
    }
}
