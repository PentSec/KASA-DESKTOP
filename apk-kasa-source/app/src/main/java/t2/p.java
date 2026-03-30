package t2;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.x;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.util.ArrayList;
import java.util.Arrays;
import t2.i0;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f89715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f89716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f89717c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f89721g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f89723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k2.y f89724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f89725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f89726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f89727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f89728n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f89722h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f89718d = new u(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f89719e = new u(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f89720f = new u(6, 128);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89729o = new com.google.android.exoplayer2.util.d0();

    /* JADX INFO: compiled from: H264Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k2.y f89730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f89731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f89732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray<x.b> f89733d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray<x.a> f89734e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.e0 f89735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f89736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f89737h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f89738i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f89739j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f89740k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f89741l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f89742m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f89743n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f89744o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f89745p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f89746q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f89747r;

        /* JADX INFO: compiled from: H264Reader.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f89748a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f89749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private x.b f89750c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f89751d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f89752e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f89753f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f89754g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f89755h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f89756i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f89757j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f89758k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f89759l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f89760m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f89761n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f89762o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f89763p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a other) {
                int i11;
                int i12;
                int i13;
                boolean z11;
                if (!this.f89748a) {
                    return false;
                }
                if (!other.f89748a) {
                    return true;
                }
                x.b bVar = (x.b) com.google.android.exoplayer2.util.a.i(this.f89750c);
                x.b bVar2 = (x.b) com.google.android.exoplayer2.util.a.i(other.f89750c);
                return (this.f89753f == other.f89753f && this.f89754g == other.f89754g && this.f89755h == other.f89755h && (!this.f89756i || !other.f89756i || this.f89757j == other.f89757j) && (((i11 = this.f89751d) == (i12 = other.f89751d) || (i11 != 0 && i12 != 0)) && (((i13 = bVar.f6710k) != 0 || bVar2.f6710k != 0 || (this.f89760m == other.f89760m && this.f89761n == other.f89761n)) && ((i13 != 1 || bVar2.f6710k != 1 || (this.f89762o == other.f89762o && this.f89763p == other.f89763p)) && (z11 = this.f89758k) == other.f89758k && (!z11 || this.f89759l == other.f89759l))))) ? false : true;
            }

            public void b() {
                this.f89749b = false;
                this.f89748a = false;
            }

            public boolean d() {
                int i11;
                return this.f89749b && ((i11 = this.f89752e) == 7 || i11 == 2);
            }

            public void e(x.b spsData, int nalRefIdc, int sliceType, int frameNum, int picParameterSetId, boolean fieldPicFlag, boolean bottomFieldFlagPresent, boolean bottomFieldFlag, boolean idrPicFlag, int idrPicId, int picOrderCntLsb, int deltaPicOrderCntBottom, int deltaPicOrderCnt0, int deltaPicOrderCnt1) {
                this.f89750c = spsData;
                this.f89751d = nalRefIdc;
                this.f89752e = sliceType;
                this.f89753f = frameNum;
                this.f89754g = picParameterSetId;
                this.f89755h = fieldPicFlag;
                this.f89756i = bottomFieldFlagPresent;
                this.f89757j = bottomFieldFlag;
                this.f89758k = idrPicFlag;
                this.f89759l = idrPicId;
                this.f89760m = picOrderCntLsb;
                this.f89761n = deltaPicOrderCntBottom;
                this.f89762o = deltaPicOrderCnt0;
                this.f89763p = deltaPicOrderCnt1;
                this.f89748a = true;
                this.f89749b = true;
            }

            public void f(int sliceType) {
                this.f89752e = sliceType;
                this.f89749b = true;
            }
        }

        public b(k2.y output, boolean allowNonIdrKeyframes, boolean detectAccessUnits) {
            this.f89730a = output;
            this.f89731b = allowNonIdrKeyframes;
            this.f89732c = detectAccessUnits;
            this.f89742m = new a();
            this.f89743n = new a();
            byte[] bArr = new byte[128];
            this.f89736g = bArr;
            this.f89735f = new com.google.android.exoplayer2.util.e0(bArr, 0, 0);
            g();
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
            boolean z11 = this.f89747r;
            this.f89730a.a(this.f89746q, z11 ? 1 : 0, (int) (this.f89739j - this.f89745p), i11, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 414
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: t2.p.b.a(byte[], int, int):void");
        }

        public boolean b(long position, int offset, boolean hasOutputFormat, boolean randomAccessIndicator) {
            boolean z11 = false;
            if (this.f89738i == 9 || (this.f89732c && this.f89743n.c(this.f89742m))) {
                if (hasOutputFormat && this.f89744o) {
                    d(offset + ((int) (position - this.f89739j)));
                }
                this.f89745p = this.f89739j;
                this.f89746q = this.f89741l;
                this.f89747r = false;
                this.f89744o = true;
            }
            if (this.f89731b) {
                randomAccessIndicator = this.f89743n.d();
            }
            boolean z12 = this.f89747r;
            int i11 = this.f89738i;
            if (i11 == 5 || (randomAccessIndicator && i11 == 1)) {
                z11 = true;
            }
            boolean z13 = z12 | z11;
            this.f89747r = z13;
            return z13;
        }

        public boolean c() {
            return this.f89732c;
        }

        public void e(x.a ppsData) {
            this.f89734e.append(ppsData.f6697a, ppsData);
        }

        public void f(x.b spsData) {
            this.f89733d.append(spsData.f6703d, spsData);
        }

        public void g() {
            this.f89740k = false;
            this.f89744o = false;
            this.f89743n.b();
        }

        public void h(long position, int type, long pesTimeUs) {
            this.f89738i = type;
            this.f89741l = pesTimeUs;
            this.f89739j = position;
            if (!this.f89731b || type != 1) {
                if (!this.f89732c) {
                    return;
                }
                if (type != 5 && type != 1 && type != 2) {
                    return;
                }
            }
            a aVar = this.f89742m;
            this.f89742m = this.f89743n;
            this.f89743n = aVar;
            aVar.b();
            this.f89737h = 0;
            this.f89740k = true;
        }
    }

    public p(d0 seiReader, boolean allowNonIdrKeyframes, boolean detectAccessUnits) {
        this.f89715a = seiReader;
        this.f89716b = allowNonIdrKeyframes;
        this.f89717c = detectAccessUnits;
    }

    private void b() {
        com.google.android.exoplayer2.util.a.i(this.f89724j);
        s0.j(this.f89725k);
    }

    private void g(long position, int offset, int discardPadding, long pesTimeUs) {
        if (!this.f89726l || this.f89725k.c()) {
            this.f89718d.b(discardPadding);
            this.f89719e.b(discardPadding);
            if (this.f89726l) {
                if (this.f89718d.c()) {
                    u uVar = this.f89718d;
                    this.f89725k.f(com.google.android.exoplayer2.util.x.i(uVar.f89833d, 3, uVar.f89834e));
                    this.f89718d.d();
                } else if (this.f89719e.c()) {
                    u uVar2 = this.f89719e;
                    this.f89725k.e(com.google.android.exoplayer2.util.x.h(uVar2.f89833d, 3, uVar2.f89834e));
                    this.f89719e.d();
                }
            } else if (this.f89718d.c() && this.f89719e.c()) {
                ArrayList arrayList = new ArrayList();
                u uVar3 = this.f89718d;
                arrayList.add(Arrays.copyOf(uVar3.f89833d, uVar3.f89834e));
                u uVar4 = this.f89719e;
                arrayList.add(Arrays.copyOf(uVar4.f89833d, uVar4.f89834e));
                u uVar5 = this.f89718d;
                x.b bVarI = com.google.android.exoplayer2.util.x.i(uVar5.f89833d, 3, uVar5.f89834e);
                u uVar6 = this.f89719e;
                x.a aVarH = com.google.android.exoplayer2.util.x.h(uVar6.f89833d, 3, uVar6.f89834e);
                this.f89724j.d(new Format.b().S(this.f89723i).e0(MediaMimeType.VIDEO_AVC).I(com.google.android.exoplayer2.util.d.a(bVarI.f6700a, bVarI.f6701b, bVarI.f6702c)).j0(bVarI.f6704e).Q(bVarI.f6705f).a0(bVarI.f6706g).T(arrayList).E());
                this.f89726l = true;
                this.f89725k.f(bVarI);
                this.f89725k.e(aVarH);
                this.f89718d.d();
                this.f89719e.d();
            }
        }
        if (this.f89720f.b(discardPadding)) {
            u uVar7 = this.f89720f;
            this.f89729o.N(this.f89720f.f89833d, com.google.android.exoplayer2.util.x.k(uVar7.f89833d, uVar7.f89834e));
            this.f89729o.P(4);
            this.f89715a.a(pesTimeUs, this.f89729o);
        }
        if (this.f89725k.b(position, offset, this.f89726l, this.f89728n)) {
            this.f89728n = false;
        }
    }

    private void h(byte[] dataArray, int offset, int limit) {
        if (!this.f89726l || this.f89725k.c()) {
            this.f89718d.a(dataArray, offset, limit);
            this.f89719e.a(dataArray, offset, limit);
        }
        this.f89720f.a(dataArray, offset, limit);
        this.f89725k.a(dataArray, offset, limit);
    }

    private void i(long position, int nalUnitType, long pesTimeUs) {
        if (!this.f89726l || this.f89725k.c()) {
            this.f89718d.e(nalUnitType);
            this.f89719e.e(nalUnitType);
        }
        this.f89720f.e(nalUnitType);
        this.f89725k.h(position, nalUnitType, pesTimeUs);
    }

    @Override // t2.m
    public void a() {
        this.f89721g = 0L;
        this.f89728n = false;
        com.google.android.exoplayer2.util.x.a(this.f89722h);
        this.f89718d.d();
        this.f89719e.d();
        this.f89720f.d();
        b bVar = this.f89725k;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        b();
        int iE = data.e();
        int iF = data.f();
        byte[] bArrD = data.d();
        this.f89721g += (long) data.a();
        this.f89724j.b(data, data.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.x.c(bArrD, iE, iF, this.f89722h);
            if (iC == iF) {
                h(bArrD, iE, iF);
                return;
            }
            int iF2 = com.google.android.exoplayer2.util.x.f(bArrD, iC);
            int i11 = iC - iE;
            if (i11 > 0) {
                h(bArrD, iE, iC);
            }
            int i12 = iF - iC;
            long j11 = this.f89721g - ((long) i12);
            g(j11, i12, i11 < 0 ? -i11 : 0, this.f89727m);
            i(j11, iF2, this.f89727m);
            iE = iC + 3;
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89723i = idGenerator.b();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 2);
        this.f89724j = yVarM;
        this.f89725k = new b(yVarM, this.f89716b, this.f89717c);
        this.f89715a.b(extractorOutput, idGenerator);
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89727m = pesTimeUs;
        this.f89728n |= (flags & 2) != 0;
    }

    @Override // t2.m
    public void d() {
    }
}
