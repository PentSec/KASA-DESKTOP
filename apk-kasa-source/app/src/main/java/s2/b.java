package s2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import k2.n;
import k2.o;
import k2.p;
import k2.q;
import k2.w;
import s2.i;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private q f88545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private a f88546o;

    /* JADX INFO: compiled from: FlacReader.java */
    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f88547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private q.a f88548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f88549c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f88550d = -1;

        public a(q streamMetadata, q.a seekTable) {
            this.f88547a = streamMetadata;
            this.f88548b = seekTable;
        }

        @Override // s2.g
        public long a(k2.i input) {
            long j11 = this.f88550d;
            if (j11 < 0) {
                return -1L;
            }
            long j12 = -(j11 + 2);
            this.f88550d = -1L;
            return j12;
        }

        @Override // s2.g
        public w b() {
            com.google.android.exoplayer2.util.a.g(this.f88549c != -1);
            return new p(this.f88547a, this.f88549c);
        }

        @Override // s2.g
        public void c(long targetGranule) {
            long[] jArr = this.f88548b.f80542a;
            this.f88550d = jArr[s0.i(jArr, targetGranule, true, true)];
        }

        public void d(long firstFrameOffset) {
            this.f88549c = firstFrameOffset;
        }
    }

    b() {
    }

    private int n(d0 packet) {
        int i11 = (packet.d()[2] & 255) >> 4;
        if (i11 == 6 || i11 == 7) {
            packet.Q(4);
            packet.K();
        }
        int iJ = n.j(packet, i11);
        packet.P(0);
        return iJ;
    }

    private static boolean o(byte[] data) {
        return data[0] == -1;
    }

    public static boolean p(d0 data) {
        return data.a() >= 5 && data.D() == 127 && data.F() == 1179402563;
    }

    @Override // s2.i
    protected long f(d0 packet) {
        if (o(packet.d())) {
            return n(packet);
        }
        return -1L;
    }

    @Override // s2.i
    protected boolean h(d0 packet, long position, i.b setupData) {
        byte[] bArrD = packet.d();
        q qVar = this.f88545n;
        if (qVar == null) {
            q qVar2 = new q(bArrD, 17);
            this.f88545n = qVar2;
            setupData.f88586a = qVar2.h(Arrays.copyOfRange(bArrD, 9, packet.f()), null);
            return true;
        }
        if ((bArrD[0] & 127) == 3) {
            q.a aVarG = o.g(packet);
            q qVarC = qVar.c(aVarG);
            this.f88545n = qVarC;
            this.f88546o = new a(qVarC, aVarG);
            return true;
        }
        if (!o(bArrD)) {
            return true;
        }
        a aVar = this.f88546o;
        if (aVar != null) {
            aVar.d(position);
            setupData.f88587b = this.f88546o;
        }
        com.google.android.exoplayer2.util.a.e(setupData.f88586a);
        return false;
    }

    @Override // s2.i
    protected void l(boolean headerData) {
        super.l(headerData);
        if (headerData) {
            this.f88545n = null;
            this.f88546o = null;
        }
    }
}
