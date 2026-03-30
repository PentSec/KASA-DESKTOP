package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.util.Collections;
import t2.i0;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f89764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k2.y f89766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f89767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89768e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f89775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f89776m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f89769f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u f89770g = new u(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f89771h = new u(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f89772i = new u(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u f89773j = new u(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u f89774k = new u(40, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89777n = new com.google.android.exoplayer2.util.d0();

    /* JADX INFO: compiled from: H265Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k2.y f89778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f89779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f89780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f89782e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f89783f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f89784g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f89785h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f89786i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f89787j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f89788k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f89789l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f89790m;

        public a(k2.y output) {
            this.f89778a = output;
        }

        private static boolean b(int nalUnitType) {
            return (32 <= nalUnitType && nalUnitType <= 35) || nalUnitType == 39;
        }

        private static boolean c(int nalUnitType) {
            return nalUnitType < 32 || nalUnitType == 40;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void d(int i11) {
            boolean z11 = this.f89790m;
            this.f89778a.a(this.f89789l, z11 ? 1 : 0, (int) (this.f89779b - this.f89788k), i11, null);
        }

        public void a(long position, int offset, boolean hasOutputFormat) {
            if (this.f89787j && this.f89784g) {
                this.f89790m = this.f89780c;
                this.f89787j = false;
            } else if (this.f89785h || this.f89784g) {
                if (hasOutputFormat && this.f89786i) {
                    d(offset + ((int) (position - this.f89779b)));
                }
                this.f89788k = this.f89779b;
                this.f89789l = this.f89782e;
                this.f89790m = this.f89780c;
                this.f89786i = true;
            }
        }

        public void e(byte[] data, int offset, int limit) {
            if (this.f89783f) {
                int i11 = this.f89781d;
                int i12 = (offset + 2) - i11;
                if (i12 >= limit) {
                    this.f89781d = i11 + (limit - offset);
                } else {
                    this.f89784g = (data[i12] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
                    this.f89783f = false;
                }
            }
        }

        public void f() {
            this.f89783f = false;
            this.f89784g = false;
            this.f89785h = false;
            this.f89786i = false;
            this.f89787j = false;
        }

        public void g(long position, int offset, int nalUnitType, long pesTimeUs, boolean hasOutputFormat) {
            this.f89784g = false;
            this.f89785h = false;
            this.f89782e = pesTimeUs;
            this.f89781d = 0;
            this.f89779b = position;
            if (!c(nalUnitType)) {
                if (this.f89786i && !this.f89787j) {
                    if (hasOutputFormat) {
                        d(offset);
                    }
                    this.f89786i = false;
                }
                if (b(nalUnitType)) {
                    this.f89785h = !this.f89787j;
                    this.f89787j = true;
                }
            }
            boolean z11 = nalUnitType >= 16 && nalUnitType <= 21;
            this.f89780c = z11;
            this.f89783f = z11 || nalUnitType <= 9;
        }
    }

    public q(d0 seiReader) {
        this.f89764a = seiReader;
    }

    private void b() {
        com.google.android.exoplayer2.util.a.i(this.f89766c);
        s0.j(this.f89767d);
    }

    private void g(long position, int offset, int discardPadding, long pesTimeUs) {
        this.f89767d.a(position, offset, this.f89768e);
        if (!this.f89768e) {
            this.f89770g.b(discardPadding);
            this.f89771h.b(discardPadding);
            this.f89772i.b(discardPadding);
            if (this.f89770g.c() && this.f89771h.c() && this.f89772i.c()) {
                this.f89766c.d(i(this.f89765b, this.f89770g, this.f89771h, this.f89772i));
                this.f89768e = true;
            }
        }
        if (this.f89773j.b(discardPadding)) {
            u uVar = this.f89773j;
            this.f89777n.N(this.f89773j.f89833d, com.google.android.exoplayer2.util.x.k(uVar.f89833d, uVar.f89834e));
            this.f89777n.Q(5);
            this.f89764a.a(pesTimeUs, this.f89777n);
        }
        if (this.f89774k.b(discardPadding)) {
            u uVar2 = this.f89774k;
            this.f89777n.N(this.f89774k.f89833d, com.google.android.exoplayer2.util.x.k(uVar2.f89833d, uVar2.f89834e));
            this.f89777n.Q(5);
            this.f89764a.a(pesTimeUs, this.f89777n);
        }
    }

    private void h(byte[] dataArray, int offset, int limit) {
        this.f89767d.e(dataArray, offset, limit);
        if (!this.f89768e) {
            this.f89770g.a(dataArray, offset, limit);
            this.f89771h.a(dataArray, offset, limit);
            this.f89772i.a(dataArray, offset, limit);
        }
        this.f89773j.a(dataArray, offset, limit);
        this.f89774k.a(dataArray, offset, limit);
    }

    private static Format i(@Nullable String formatId, u vps, u sps, u pps) {
        int i11 = vps.f89834e;
        byte[] bArr = new byte[sps.f89834e + i11 + pps.f89834e];
        System.arraycopy(vps.f89833d, 0, bArr, 0, i11);
        System.arraycopy(sps.f89833d, 0, bArr, vps.f89834e, sps.f89834e);
        System.arraycopy(pps.f89833d, 0, bArr, vps.f89834e + sps.f89834e, pps.f89834e);
        com.google.android.exoplayer2.util.e0 e0Var = new com.google.android.exoplayer2.util.e0(sps.f89833d, 0, sps.f89834e);
        e0Var.l(44);
        int iE = e0Var.e(3);
        e0Var.k();
        e0Var.l(88);
        e0Var.l(8);
        int i12 = 0;
        for (int i13 = 0; i13 < iE; i13++) {
            if (e0Var.d()) {
                i12 += 89;
            }
            if (e0Var.d()) {
                i12 += 8;
            }
        }
        e0Var.l(i12);
        if (iE > 0) {
            e0Var.l((8 - iE) * 2);
        }
        e0Var.h();
        int iH = e0Var.h();
        if (iH == 3) {
            e0Var.k();
        }
        int iH2 = e0Var.h();
        int iH3 = e0Var.h();
        if (e0Var.d()) {
            int iH4 = e0Var.h();
            int iH5 = e0Var.h();
            int iH6 = e0Var.h();
            int iH7 = e0Var.h();
            iH2 -= ((iH == 1 || iH == 2) ? 2 : 1) * (iH4 + iH5);
            iH3 -= (iH == 1 ? 2 : 1) * (iH6 + iH7);
        }
        e0Var.h();
        e0Var.h();
        int iH8 = e0Var.h();
        for (int i14 = e0Var.d() ? 0 : iE; i14 <= iE; i14++) {
            e0Var.h();
            e0Var.h();
            e0Var.h();
        }
        e0Var.h();
        e0Var.h();
        e0Var.h();
        e0Var.h();
        e0Var.h();
        e0Var.h();
        if (e0Var.d() && e0Var.d()) {
            j(e0Var);
        }
        e0Var.l(2);
        if (e0Var.d()) {
            e0Var.l(8);
            e0Var.h();
            e0Var.h();
            e0Var.k();
        }
        k(e0Var);
        if (e0Var.d()) {
            for (int i15 = 0; i15 < e0Var.h(); i15++) {
                e0Var.l(iH8 + 4 + 1);
            }
        }
        e0Var.l(2);
        float f11 = 1.0f;
        if (e0Var.d()) {
            if (e0Var.d()) {
                int iE2 = e0Var.e(8);
                if (iE2 == 255) {
                    int iE3 = e0Var.e(16);
                    int iE4 = e0Var.e(16);
                    if (iE3 != 0 && iE4 != 0) {
                        f11 = iE3 / iE4;
                    }
                } else {
                    float[] fArr = com.google.android.exoplayer2.util.x.f6694b;
                    if (iE2 < fArr.length) {
                        f11 = fArr[iE2];
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iE2);
                        com.google.android.exoplayer2.util.s.h("H265Reader", sb2.toString());
                    }
                }
            }
            if (e0Var.d()) {
                e0Var.k();
            }
            if (e0Var.d()) {
                e0Var.l(4);
                if (e0Var.d()) {
                    e0Var.l(24);
                }
            }
            if (e0Var.d()) {
                e0Var.h();
                e0Var.h();
            }
            e0Var.k();
            if (e0Var.d()) {
                iH3 *= 2;
            }
        }
        e0Var.i(sps.f89833d, 0, sps.f89834e);
        e0Var.l(24);
        return new Format.b().S(formatId).e0(MediaMimeType.VIDEO_HEVC).I(com.google.android.exoplayer2.util.d.c(e0Var)).j0(iH2).Q(iH3).a0(f11).T(Collections.singletonList(bArr)).E();
    }

    private static void j(com.google.android.exoplayer2.util.e0 bitArray) {
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = 0;
            while (i12 < 6) {
                int i13 = 1;
                if (bitArray.d()) {
                    int iMin = Math.min(64, 1 << ((i11 << 1) + 4));
                    if (i11 > 1) {
                        bitArray.g();
                    }
                    for (int i14 = 0; i14 < iMin; i14++) {
                        bitArray.g();
                    }
                } else {
                    bitArray.h();
                }
                if (i11 == 3) {
                    i13 = 3;
                }
                i12 += i13;
            }
        }
    }

    private static void k(com.google.android.exoplayer2.util.e0 bitArray) {
        int iH = bitArray.h();
        boolean zD = false;
        int i11 = 0;
        for (int i12 = 0; i12 < iH; i12++) {
            if (i12 != 0) {
                zD = bitArray.d();
            }
            if (zD) {
                bitArray.k();
                bitArray.h();
                for (int i13 = 0; i13 <= i11; i13++) {
                    if (bitArray.d()) {
                        bitArray.k();
                    }
                }
            } else {
                int iH2 = bitArray.h();
                int iH3 = bitArray.h();
                int i14 = iH2 + iH3;
                for (int i15 = 0; i15 < iH2; i15++) {
                    bitArray.h();
                    bitArray.k();
                }
                for (int i16 = 0; i16 < iH3; i16++) {
                    bitArray.h();
                    bitArray.k();
                }
                i11 = i14;
            }
        }
    }

    private void l(long position, int offset, int nalUnitType, long pesTimeUs) {
        this.f89767d.g(position, offset, nalUnitType, pesTimeUs, this.f89768e);
        if (!this.f89768e) {
            this.f89770g.e(nalUnitType);
            this.f89771h.e(nalUnitType);
            this.f89772i.e(nalUnitType);
        }
        this.f89773j.e(nalUnitType);
        this.f89774k.e(nalUnitType);
    }

    @Override // t2.m
    public void a() {
        this.f89775l = 0L;
        com.google.android.exoplayer2.util.x.a(this.f89769f);
        this.f89770g.d();
        this.f89771h.d();
        this.f89772i.d();
        this.f89773j.d();
        this.f89774k.d();
        a aVar = this.f89767d;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        b();
        while (data.a() > 0) {
            int iE = data.e();
            int iF = data.f();
            byte[] bArrD = data.d();
            this.f89775l += (long) data.a();
            this.f89766c.b(data, data.a());
            while (iE < iF) {
                int iC = com.google.android.exoplayer2.util.x.c(bArrD, iE, iF, this.f89769f);
                if (iC == iF) {
                    h(bArrD, iE, iF);
                    return;
                }
                int iE2 = com.google.android.exoplayer2.util.x.e(bArrD, iC);
                int i11 = iC - iE;
                if (i11 > 0) {
                    h(bArrD, iE, iC);
                }
                int i12 = iF - iC;
                long j11 = this.f89775l - ((long) i12);
                g(j11, i12, i11 < 0 ? -i11 : 0, this.f89776m);
                l(j11, i12, iE2, this.f89776m);
                iE = iC + 3;
            }
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89765b = idGenerator.b();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 2);
        this.f89766c = yVarM;
        this.f89767d = new a(yVarM);
        this.f89764a.b(extractorOutput, idGenerator);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89776m = pesTimeUs;
    }

    @Override // t2.m
    public void d() {
    }
}
