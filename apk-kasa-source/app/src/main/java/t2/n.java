package t2;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import t2.i0;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f89667q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f89668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k2.y f89669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final k0 f89670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.util.d0 f89671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final u f89672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f89673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f89674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f89676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f89677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f89678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f89679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f89680m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f89681n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f89682o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f89683p;

    /* JADX INFO: compiled from: H262Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f89684e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f89685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f89686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f89687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f89688d;

        public a(int initialCapacity) {
            this.f89688d = new byte[initialCapacity];
        }

        public void a(byte[] newData, int offset, int limit) {
            if (this.f89685a) {
                int i11 = limit - offset;
                byte[] bArr = this.f89688d;
                int length = bArr.length;
                int i12 = this.f89686b;
                if (length < i12 + i11) {
                    this.f89688d = Arrays.copyOf(bArr, (i12 + i11) * 2);
                }
                System.arraycopy(newData, offset, this.f89688d, this.f89686b, i11);
                this.f89686b += i11;
            }
        }

        public boolean b(int startCodeValue, int bytesAlreadyPassed) {
            if (this.f89685a) {
                int i11 = this.f89686b - bytesAlreadyPassed;
                this.f89686b = i11;
                if (this.f89687c != 0 || startCodeValue != 181) {
                    this.f89685a = false;
                    return true;
                }
                this.f89687c = i11;
            } else if (startCodeValue == 179) {
                this.f89685a = true;
            }
            byte[] bArr = f89684e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f89685a = false;
            this.f89686b = 0;
            this.f89687c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> b(t2.n.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f89688d
            int r1 = r8.f89686b
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 6
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r6 = r4 >> 4
            r2 = r2 | r6
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r5
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3d
            r7 = 3
            if (r6 == r7) goto L37
            if (r6 == r1) goto L31
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L31:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
            goto L42
        L37:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L42
        L3d:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
        L42:
            float r6 = (float) r6
            float r1 = r1 / r6
        L44:
            com.google.android.exoplayer2.Format$b r6 = new com.google.android.exoplayer2.Format$b
            r6.<init>()
            com.google.android.exoplayer2.Format$b r9 = r6.S(r9)
            java.lang.String r6 = "video/mpeg2"
            com.google.android.exoplayer2.Format$b r9 = r9.e0(r6)
            com.google.android.exoplayer2.Format$b r9 = r9.j0(r2)
            com.google.android.exoplayer2.Format$b r9 = r9.Q(r4)
            com.google.android.exoplayer2.Format$b r9 = r9.a0(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            com.google.android.exoplayer2.Format$b r9 = r9.T(r1)
            com.google.android.exoplayer2.Format r9 = r9.E()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L98
            double[] r2 = t2.n.f89667q
            int r4 = r2.length
            if (r1 >= r4) goto L98
            r1 = r2[r1]
            int r8 = r8.f89687c
            int r8 = r8 + 9
            r8 = r0[r8]
            r0 = r8 & 96
            int r0 = r0 >> r3
            r8 = r8 & 31
            if (r0 == r8) goto L90
            double r3 = (double) r0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L90:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r0 = (long) r3
            goto L9a
        L98:
            r0 = 0
        L9a:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.n.b(t2.n$a, java.lang.String):android.util.Pair");
    }

    @Override // t2.m
    public void a() {
        com.google.android.exoplayer2.util.x.a(this.f89673f);
        this.f89674g.c();
        u uVar = this.f89672e;
        if (uVar != null) {
            uVar.d();
        }
        this.f89675h = 0L;
        this.f89676i = false;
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
    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 d0Var) {
        int i11;
        com.google.android.exoplayer2.util.a.i(this.f89669b);
        int iE = d0Var.e();
        int iF = d0Var.f();
        byte[] bArrD = d0Var.d();
        this.f89675h += (long) d0Var.a();
        this.f89669b.b(d0Var, d0Var.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.x.c(bArrD, iE, iF, this.f89673f);
            if (iC == iF) {
                break;
            }
            int i12 = iC + 3;
            int i13 = d0Var.d()[i12] & 255;
            int i14 = iC - iE;
            if (!this.f89677j) {
                if (i14 > 0) {
                    this.f89674g.a(bArrD, iE, iC);
                }
                if (this.f89674g.b(i13, i14 < 0 ? -i14 : 0)) {
                    Pair<Format, Long> pairB = b(this.f89674g, (String) com.google.android.exoplayer2.util.a.e(this.f89668a));
                    this.f89669b.d((Format) pairB.first);
                    this.f89678k = ((Long) pairB.second).longValue();
                    this.f89677j = true;
                }
            }
            u uVar = this.f89672e;
            if (uVar != null) {
                if (i14 > 0) {
                    uVar.a(bArrD, iE, iC);
                    i11 = 0;
                } else {
                    i11 = -i14;
                }
                if (this.f89672e.b(i11)) {
                    u uVar2 = this.f89672e;
                    ((com.google.android.exoplayer2.util.d0) s0.j(this.f89671d)).N(this.f89672e.f89833d, com.google.android.exoplayer2.util.x.k(uVar2.f89833d, uVar2.f89834e));
                    ((k0) s0.j(this.f89670c)).a(this.f89681n, this.f89671d);
                }
                if (i13 == 178 && d0Var.d()[iC + 2] == 1) {
                    this.f89672e.e(i13);
                }
            }
            if (i13 == 0 || i13 == 179) {
                int i15 = iF - iC;
                if (this.f89676i && this.f89683p && this.f89677j) {
                    this.f89669b.a(this.f89681n, this.f89682o ? 1 : 0, ((int) (this.f89675h - this.f89680m)) - i15, i15, null);
                }
                boolean z11 = this.f89676i;
                if (!z11 || this.f89683p) {
                    this.f89680m = this.f89675h - ((long) i15);
                    long j11 = this.f89679l;
                    if (j11 == -9223372036854775807L) {
                        j11 = z11 ? this.f89681n + this.f89678k : 0L;
                    }
                    this.f89681n = j11;
                    this.f89682o = false;
                    this.f89679l = -9223372036854775807L;
                    this.f89676i = true;
                }
                this.f89683p = i13 == 0;
            } else if (i13 == 184) {
                this.f89682o = true;
            }
            iE = i12;
        }
        if (!this.f89677j) {
            this.f89674g.a(bArrD, iE, iF);
        }
        u uVar3 = this.f89672e;
        if (uVar3 != null) {
            uVar3.a(bArrD, iE, iF);
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89668a = idGenerator.b();
        this.f89669b = extractorOutput.m(idGenerator.c(), 2);
        k0 k0Var = this.f89670c;
        if (k0Var != null) {
            k0Var.b(extractorOutput, idGenerator);
        }
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89679l = pesTimeUs;
    }

    n(@Nullable k0 userDataReader) {
        this.f89670c = userDataReader;
        this.f89673f = new boolean[4];
        this.f89674g = new a(128);
        if (userDataReader != null) {
            this.f89672e = new u(BR.screenSetting, 128);
            this.f89671d = new com.google.android.exoplayer2.util.d0();
        } else {
            this.f89672e = null;
            this.f89671d = null;
        }
    }

    @Override // t2.m
    public void d() {
    }
}
