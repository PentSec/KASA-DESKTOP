package com.tplink.libtpmux.tsmux;

import androidx.databinding.library.baseAdapters.BR;
import c80.f;
import c80.g;
import c80.h;
import c80.i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MPEGTSMuxer.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f70100a = new byte[BR.sortMode];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f70101b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f70102c = ByteBuffer.allocateDirect(512000);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.libtpmux.tsmux.a f70103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f70104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f70105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<c80.e> f70106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<h> f70107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f70108i;

    /* JADX INFO: compiled from: MPEGTSMuxer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70109a;

        static {
            int[] iArr = new int[MimeType.values().length];
            f70109a = iArr;
            try {
                iArr[MimeType.MUXTS_CODEC_HEVC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70109a[MimeType.MUXTS_CODEC_AVC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70109a[MimeType.MUXTS_CODEC_AAC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70109a[MimeType.MUXTS_CODEC_PCMA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public e() {
        com.tplink.libtpmux.tsmux.a aVar = new com.tplink.libtpmux.tsmux.a();
        this.f70103d = aVar;
        aVar.e(0);
        aVar.d(0);
        aVar.g(0);
        aVar.f(new c());
        this.f70106g = new ArrayList();
        this.f70107h = new ArrayList();
        this.f70108i = false;
    }

    private byte c(byte data, int offset, int value) {
        return (byte) ((data << offset) | value);
    }

    private int d(int data, int offset, int value) {
        return (data << offset) | value;
    }

    private long e(long data, int offset, int value) {
        return (data << offset) | ((long) value);
    }

    private byte[] f(int value) {
        return new byte[]{(byte) ((value >> 24) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 8) & 255), (byte) (value & 255)};
    }

    private byte[] g(long value) {
        return new byte[]{(byte) ((value >> 56) & 255), (byte) ((value >> 48) & 255), (byte) ((value >> 40) & 255), (byte) ((value >> 32) & 255), (byte) ((value >> 24) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 8) & 255), (byte) (value & 255)};
    }

    private int h(int count) {
        return (count + 1) & 15;
    }

    private int i(byte[] bytes, int offset, int length) {
        int i11 = -1;
        for (int i12 = offset; i12 < offset + length; i12++) {
            int i13 = i11 << 8;
            i11 = d.f70099a[((i11 >> 24) ^ bytes[i12]) & 255] ^ i13;
        }
        return i11;
    }

    private int j(int count) {
        if (this.f70101b + count > 188) {
            return -4;
        }
        byte[] bArr = new byte[count];
        Arrays.fill(bArr, (byte) -1);
        System.arraycopy(bArr, 0, this.f70100a, this.f70101b, count);
        this.f70101b += count;
        return 0;
    }

    private void q(int begin) {
        System.arraycopy(f(i(this.f70100a, begin, this.f70101b - begin)), 0, this.f70100a, this.f70101b, 4);
        this.f70101b += 4;
    }

    private void r() {
        if (this.f70101b != 188) {
            return;
        }
        this.f70102c.put(this.f70100a);
        this.f70101b = 0;
    }

    private void s(int length, boolean pcrFlag, c80.c pcr) {
        c80.a aVar = new c80.a();
        aVar.l(length);
        aVar.m(0);
        aVar.n(0);
        if (pcrFlag) {
            aVar.q(255);
            aVar.r(0);
            aVar.p(pcr);
        } else {
            aVar.q(0);
            aVar.r(0);
        }
        if (1 == length) {
            aVar.r(0);
        }
        aVar.o(0);
        aVar.s(0);
        aVar.t(0);
        aVar.k(0);
        byte bC = c((byte) 0, 0, aVar.b());
        byte[] bArr = this.f70100a;
        int i11 = this.f70101b;
        bArr[i11] = bC;
        this.f70101b = i11 + 1;
        if (aVar.b() == 0) {
            return;
        }
        byte bC2 = c(c(c(c(c(c(c(c((byte) 0, 0, aVar.c()), 1, aVar.h()), 1, aVar.d()), 1, aVar.g()), 1, aVar.e()), 1, aVar.i()), 1, aVar.j()), 1, aVar.a());
        byte[] bArr2 = this.f70100a;
        int i12 = this.f70101b;
        bArr2[i12] = bC2;
        this.f70101b = i12 + 1;
        if (!pcrFlag) {
            j(aVar.b() - 1);
            return;
        }
        byte[] bArr3 = this.f70100a;
        int i13 = this.f70101b;
        bArr3[i13] = (byte) (((aVar.f().a() >> 25) & 255) | r7);
        this.f70101b = i13 + 1;
        System.arraycopy(f((d((int) (0 + (aVar.f().a() & 33554431)), 6, aVar.f().c()) << 1) | (aVar.f().b() & 256)), 0, this.f70100a, this.f70101b, 4);
        this.f70101b += 4;
        byte b11 = (byte) (aVar.f().b() | 0);
        byte[] bArr4 = this.f70100a;
        int i14 = this.f70101b;
        bArr4[i14] = b11;
        this.f70101b = i14 + 1;
    }

    private void u(int pid, int payloadUnitStartIndicator, int adaptationFieldControl, int continuityCounter) {
        c80.b bVar = new c80.b();
        bVar.m(71);
        bVar.n(0);
        bVar.l(payloadUnitStartIndicator);
        bVar.o(0);
        bVar.k(pid);
        bVar.p(0);
        bVar.i(adaptationFieldControl);
        bVar.j(continuityCounter);
        System.arraycopy(f(d(d(d(d(d(d(d(d(0, 0, bVar.e()), 1, bVar.f()), 1, bVar.d()), 1, bVar.g()), 13, bVar.c()), 2, bVar.h()), 2, bVar.a()), 4, bVar.b())), 0, this.f70100a, this.f70101b, 4);
        this.f70101b = 4;
        if (1 == payloadUnitStartIndicator && 1 == adaptationFieldControl) {
            this.f70100a[4] = 0;
            this.f70101b = 4 + 1;
        }
    }

    private void v(List<c80.e> patPrograms, boolean hasPayloadUnitStartIndicator) {
        int i11;
        int i12;
        if (patPrograms == null || patPrograms.isEmpty()) {
            return;
        }
        c80.d dVar = new c80.d();
        dVar.u(0);
        dVar.t(255);
        dVar.x(0);
        dVar.p(255);
        if (hasPayloadUnitStartIndicator) {
            i12 = 9;
            i11 = 5;
        } else {
            i11 = 4;
            i12 = 8;
        }
        dVar.r(i12 + (patPrograms.size() * 4));
        dVar.v(1);
        dVar.q(255);
        dVar.w(0);
        dVar.m(255);
        dVar.s(0);
        dVar.n(0);
        dVar.o(patPrograms);
        dVar.l(1);
        System.arraycopy(g(e(e(e(e(e(e(e(e(e(e(e(0L, 0, dVar.h()), 1, dVar.g()), 1, dVar.k()), 2, dVar.c()), 12, dVar.e()), 16, dVar.i()), 2, dVar.d()), 5, dVar.j()), 1, dVar.a()), 8, dVar.f()), 8, dVar.b())), 0, this.f70100a, this.f70101b, 8);
        this.f70101b += 8;
        for (c80.e eVar : patPrograms) {
            System.arraycopy(f(d(d(d(0, 0, eVar.b()), 3, eVar.c()), 13, eVar.a())), 0, this.f70100a, this.f70101b, 4);
            this.f70101b += 4;
        }
        q(i11);
        j(188 - this.f70101b);
        r();
    }

    private void w(int length, int streamId, int ptsDtsFlag, int dataLength, i pts) {
        f fVar = new f();
        fVar.z(1);
        fVar.H(streamId);
        fVar.D(length);
        fVar.x(2);
        fVar.F(0);
        fVar.E(0);
        fVar.u(0);
        fVar.s(0);
        fVar.y(0);
        fVar.G(ptsDtsFlag);
        fVar.w(0);
        fVar.v(0);
        fVar.t(0);
        fVar.r(0);
        fVar.A(0);
        fVar.B(0);
        fVar.C(dataLength);
        System.arraycopy(g(e(e(e(e(e(e(e(e(e(e(e(e(e(e(e(e(0L, 0, fVar.i()), 8, fVar.q()), 16, fVar.m()), 2, fVar.g()), 2, fVar.o()), 1, fVar.n()), 1, fVar.d()), 1, fVar.b()), 1, fVar.h()), 2, fVar.p()), 1, fVar.f()), 1, fVar.e()), 1, fVar.c()), 1, fVar.a()), 1, fVar.j()), 1, fVar.k())), 0, this.f70100a, this.f70101b, 8);
        this.f70101b += 8;
        byte bL = (byte) (fVar.l() | 0);
        byte[] bArr = this.f70100a;
        int i11 = this.f70101b;
        bArr[i11] = bL;
        this.f70101b = i11 + 1;
        if (2 == fVar.p() && 5 == fVar.l()) {
            byte bC = c(c(c((byte) 0, 0, pts.a()), 3, pts.b()), 1, pts.e());
            byte[] bArr2 = this.f70100a;
            int i12 = this.f70101b;
            bArr2[i12] = bC;
            this.f70101b = i12 + 1;
            System.arraycopy(f(d(d(d(d(0, 0, pts.c()), 1, pts.f()), 15, pts.d()), 1, pts.g())), 0, this.f70100a, this.f70101b, 4);
            this.f70101b += 4;
        }
        if (3 == fVar.p() && 10 == fVar.l()) {
            pts.h(3);
            byte bC2 = c(c(c((byte) 0, 0, pts.a()), 3, pts.b()), 1, pts.e());
            byte[] bArr3 = this.f70100a;
            int i13 = this.f70101b;
            bArr3[i13] = bC2;
            this.f70101b = i13 + 1;
            System.arraycopy(f(d(d(d(d(0, 0, pts.c()), 1, pts.f()), 15, pts.d()), 1, pts.g())), 0, this.f70100a, this.f70101b, 4);
            this.f70101b += 4;
        }
        if (224 == streamId && 27 == this.f70103d.c().c().get(this.f70105f).d()) {
            byte[] bArr4 = this.f70100a;
            int i14 = this.f70101b;
            bArr4[i14] = 0;
            int i15 = i14 + 1;
            bArr4[i15] = 0;
            int i16 = i15 + 1;
            bArr4[i16] = 0;
            int i17 = i16 + 1;
            bArr4[i17] = 1;
            int i18 = i17 + 1;
            bArr4[i18] = 9;
            int i19 = i18 + 1;
            bArr4[i19] = -16;
            this.f70101b = i19 + 1;
        }
    }

    private void x(List<h> pmtStreams, int programNumber, boolean hasPayloadUnitStartIndicator) {
        int i11;
        int i12;
        if (pmtStreams == null || pmtStreams.isEmpty()) {
            return;
        }
        g gVar = new g();
        gVar.D(2);
        gVar.C(1);
        gVar.F(0);
        gVar.w(255);
        if (hasPayloadUnitStartIndicator) {
            i11 = 13;
            i12 = 5;
        } else {
            i11 = 12;
            i12 = 4;
        }
        gVar.A(i11 + (pmtStreams.size() * 5));
        gVar.v(programNumber);
        gVar.x(255);
        gVar.E(0);
        gVar.q(255);
        gVar.B(0);
        gVar.r(0);
        gVar.y(255);
        gVar.s(256);
        gVar.z(255);
        gVar.u(0);
        gVar.t(pmtStreams);
        gVar.p(1);
        System.arraycopy(g(e(e(e(e(e(e(e(e(e(e(e(0L, 0, gVar.m()), 1, gVar.l()), 1, gVar.o()), 2, gVar.f()), 12, gVar.j()), 16, gVar.e()), 2, gVar.g()), 5, gVar.n()), 1, gVar.a()), 8, gVar.k()), 8, gVar.b())), 0, this.f70100a, this.f70101b, 8);
        this.f70101b += 8;
        System.arraycopy(f(d(d(d(d(0, 0, gVar.h()), 13, gVar.c()), 4, gVar.i()), 12, gVar.d())), 0, this.f70100a, this.f70101b, 4);
        this.f70101b += 4;
        for (h hVar : pmtStreams) {
            byte bC = c((byte) 0, 0, hVar.e());
            byte[] bArr = this.f70100a;
            int i13 = this.f70101b;
            bArr[i13] = bC;
            this.f70101b = i13 + 1;
            System.arraycopy(f(d(d(d(d(0, 0, hVar.c()), 13, hVar.b()), 4, hVar.d()), 12, hVar.a())), 0, this.f70100a, this.f70101b, 4);
            this.f70101b += 4;
        }
        q(i12);
        j(188 - this.f70101b);
        r();
    }

    public void a(int pid, int number) {
        this.f70103d.c().g(pid);
        this.f70103d.c().f(0);
        this.f70103d.c().h(0);
        this.f70103d.c().i(number);
    }

    public void b(int pid, MimeType mimeType) {
        b bVar = new b();
        bVar.g(pid);
        bVar.f(0);
        int i11 = a.f70109a[mimeType.ordinal()];
        if (i11 == 1) {
            bVar.h(BR.visible);
            bVar.e(18);
            bVar.i(36);
            this.f70105f = this.f70103d.c().c().size();
        } else if (i11 == 2) {
            bVar.h(BR.visible);
            bVar.e(18);
            bVar.i(27);
            this.f70105f = this.f70103d.c().c().size();
        } else if (i11 == 3) {
            bVar.h(BR.speedTagValue);
            bVar.e(17);
            bVar.i(15);
            this.f70104e = this.f70103d.c().c().size();
        } else if (i11 == 4) {
            bVar.h(BR.speedTagValue);
            bVar.e(17);
            bVar.i(BR.monthSelectedListener);
            this.f70104e = this.f70103d.c().c().size();
        }
        this.f70103d.c().h(this.f70103d.c().d() + 1);
        this.f70103d.c().c().add(bVar);
    }

    public byte[] k(byte[] data, int length, long pts) {
        if (data == null) {
            return null;
        }
        if (data.length > length) {
            data = Arrays.copyOf(data, length);
        }
        o();
        a(66, 1);
        MimeType mimeType = MimeType.MUXTS_CODEC_PCMA;
        b(68, mimeType);
        m();
        t(data, pts, mimeType);
        return l();
    }

    public byte[] l() {
        this.f70102c.flip();
        int iRemaining = this.f70102c.remaining();
        if (iRemaining <= 0) {
            return null;
        }
        byte[] bArr = new byte[iRemaining];
        this.f70102c.get(bArr);
        return bArr;
    }

    public void m() {
        c80.e eVar = new c80.e();
        eVar.e(this.f70103d.c().e());
        eVar.d(this.f70103d.c().b());
        eVar.f(255);
        this.f70106g.add(eVar);
        for (int i11 = 0; i11 < this.f70103d.c().d(); i11++) {
            h hVar = new h();
            b bVar = this.f70103d.c().c().get(i11);
            hVar.g(bVar.b());
            hVar.j(bVar.d());
            hVar.f(6);
            hVar.h(255);
            hVar.i(255);
            this.f70107h.add(hVar);
        }
    }

    public void n() {
        this.f70102c = null;
    }

    public void o() {
        this.f70101b = 0;
        this.f70102c.clear();
        this.f70103d.e(0);
        this.f70103d.d(0);
        this.f70103d.g(0);
        this.f70103d.f(new c());
        this.f70106g.clear();
        this.f70107h.clear();
    }

    public void p(boolean audioOnly) {
        this.f70108i = audioOnly;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(byte[] r21, long r22, com.tplink.libtpmux.tsmux.MimeType r24) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpmux.tsmux.e.t(byte[], long, com.tplink.libtpmux.tsmux.MimeType):void");
    }
}
