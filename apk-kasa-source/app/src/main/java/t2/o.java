package t2;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import java.util.Collections;
import t2.i0;

/* JADX INFO: compiled from: H263Reader.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f89689l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final k0 f89690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.util.d0 f89691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f89692c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f89693d = new a(128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final u f89694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f89695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f89696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f89697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k2.y f89698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f89699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f89700k;

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f89701f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f89702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f89703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f89704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f89705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f89706e;

        public a(int initialCapacity) {
            this.f89706e = new byte[initialCapacity];
        }

        public void a(byte[] newData, int offset, int limit) {
            if (this.f89702a) {
                int i11 = limit - offset;
                byte[] bArr = this.f89706e;
                int length = bArr.length;
                int i12 = this.f89704c;
                if (length < i12 + i11) {
                    this.f89706e = Arrays.copyOf(bArr, (i12 + i11) * 2);
                }
                System.arraycopy(newData, offset, this.f89706e, this.f89704c, i11);
                this.f89704c += i11;
            }
        }

        public boolean b(int startCodeValue, int bytesAlreadyPassed) {
            int i11 = this.f89703b;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                throw new IllegalStateException();
                            }
                            if (startCodeValue == 179 || startCodeValue == 181) {
                                this.f89704c -= bytesAlreadyPassed;
                                this.f89702a = false;
                                return true;
                            }
                        } else if ((startCodeValue & 240) != 32) {
                            com.google.android.exoplayer2.util.s.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f89705d = this.f89704c;
                            this.f89703b = 4;
                        }
                    } else if (startCodeValue > 31) {
                        com.google.android.exoplayer2.util.s.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f89703b = 3;
                    }
                } else if (startCodeValue != 181) {
                    com.google.android.exoplayer2.util.s.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f89703b = 2;
                }
            } else if (startCodeValue == 176) {
                this.f89703b = 1;
                this.f89702a = true;
            }
            byte[] bArr = f89701f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f89702a = false;
            this.f89704c = 0;
            this.f89703b = 0;
        }
    }

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k2.y f89707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f89708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f89709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f89710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f89712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f89713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f89714h;

        public b(k2.y output) {
            this.f89707a = output;
        }

        public void a(byte[] data, int offset, int limit) {
            if (this.f89709c) {
                int i11 = this.f89712f;
                int i12 = (offset + 1) - i11;
                if (i12 >= limit) {
                    this.f89712f = i11 + (limit - offset);
                } else {
                    this.f89710d = ((data[i12] & 192) >> 6) == 0;
                    this.f89709c = false;
                }
            }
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
        public void b(long j11, int i11, boolean z11) {
            if (this.f89711e == 182 && z11 && this.f89708b) {
                this.f89707a.a(this.f89714h, this.f89710d ? 1 : 0, (int) (j11 - this.f89713g), i11, null);
            }
            if (this.f89711e != 179) {
                this.f89713g = j11;
            }
        }

        public void c(int startCodeValue, long pesTimeUs) {
            this.f89711e = startCodeValue;
            this.f89710d = false;
            this.f89708b = startCodeValue == 182 || startCodeValue == 179;
            this.f89709c = startCodeValue == 182;
            this.f89712f = 0;
            this.f89714h = pesTimeUs;
        }

        public void d() {
            this.f89708b = false;
            this.f89709c = false;
            this.f89710d = false;
            this.f89711e = -1;
        }
    }

    o(@Nullable k0 userDataReader) {
        this.f89690a = userDataReader;
        if (userDataReader != null) {
            this.f89694e = new u(BR.screenSetting, 128);
            this.f89691b = new com.google.android.exoplayer2.util.d0();
        } else {
            this.f89694e = null;
            this.f89691b = null;
        }
    }

    private static Format b(a csdBuffer, int volStartPosition, String formatId) {
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f89706e, csdBuffer.f89704c);
        com.google.android.exoplayer2.util.c0 c0Var = new com.google.android.exoplayer2.util.c0(bArrCopyOf);
        c0Var.s(volStartPosition);
        c0Var.s(4);
        c0Var.q();
        c0Var.r(8);
        if (c0Var.g()) {
            c0Var.r(4);
            c0Var.r(3);
        }
        int iH = c0Var.h(4);
        float f11 = 1.0f;
        if (iH == 15) {
            int iH2 = c0Var.h(8);
            int iH3 = c0Var.h(8);
            if (iH3 == 0) {
                com.google.android.exoplayer2.util.s.h("H263Reader", "Invalid aspect ratio");
            } else {
                f11 = iH2 / iH3;
            }
        } else {
            float[] fArr = f89689l;
            if (iH < fArr.length) {
                f11 = fArr[iH];
            } else {
                com.google.android.exoplayer2.util.s.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c0Var.g()) {
            c0Var.r(2);
            c0Var.r(1);
            if (c0Var.g()) {
                c0Var.r(15);
                c0Var.q();
                c0Var.r(15);
                c0Var.q();
                c0Var.r(15);
                c0Var.q();
                c0Var.r(3);
                c0Var.r(11);
                c0Var.q();
                c0Var.r(15);
                c0Var.q();
            }
        }
        if (c0Var.h(2) != 0) {
            com.google.android.exoplayer2.util.s.h("H263Reader", "Unhandled video object layer shape");
        }
        c0Var.q();
        int iH4 = c0Var.h(16);
        c0Var.q();
        if (c0Var.g()) {
            if (iH4 == 0) {
                com.google.android.exoplayer2.util.s.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                c0Var.r(i11);
            }
        }
        c0Var.q();
        int iH5 = c0Var.h(13);
        c0Var.q();
        int iH6 = c0Var.h(13);
        c0Var.q();
        c0Var.q();
        return new Format.b().S(formatId).e0("video/mp4v-es").j0(iH5).Q(iH6).a0(f11).T(Collections.singletonList(bArrCopyOf)).E();
    }

    @Override // t2.m
    public void a() {
        com.google.android.exoplayer2.util.x.a(this.f89692c);
        this.f89693d.c();
        b bVar = this.f89695f;
        if (bVar != null) {
            bVar.d();
        }
        u uVar = this.f89694e;
        if (uVar != null) {
            uVar.d();
        }
        this.f89696g = 0L;
    }

    @Override // t2.m
    public void c(com.google.android.exoplayer2.util.d0 data) {
        com.google.android.exoplayer2.util.a.i(this.f89695f);
        com.google.android.exoplayer2.util.a.i(this.f89698i);
        int iE = data.e();
        int iF = data.f();
        byte[] bArrD = data.d();
        this.f89696g += (long) data.a();
        this.f89698i.b(data, data.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.x.c(bArrD, iE, iF, this.f89692c);
            if (iC == iF) {
                break;
            }
            int i11 = iC + 3;
            int i12 = data.d()[i11] & 255;
            int i13 = iC - iE;
            int i14 = 0;
            if (!this.f89699j) {
                if (i13 > 0) {
                    this.f89693d.a(bArrD, iE, iC);
                }
                if (this.f89693d.b(i12, i13 < 0 ? -i13 : 0)) {
                    k2.y yVar = this.f89698i;
                    a aVar = this.f89693d;
                    yVar.d(b(aVar, aVar.f89705d, (String) com.google.android.exoplayer2.util.a.e(this.f89697h)));
                    this.f89699j = true;
                }
            }
            this.f89695f.a(bArrD, iE, iC);
            u uVar = this.f89694e;
            if (uVar != null) {
                if (i13 > 0) {
                    uVar.a(bArrD, iE, iC);
                } else {
                    i14 = -i13;
                }
                if (this.f89694e.b(i14)) {
                    u uVar2 = this.f89694e;
                    ((com.google.android.exoplayer2.util.d0) s0.j(this.f89691b)).N(this.f89694e.f89833d, com.google.android.exoplayer2.util.x.k(uVar2.f89833d, uVar2.f89834e));
                    ((k0) s0.j(this.f89690a)).a(this.f89700k, this.f89691b);
                }
                if (i12 == 178 && data.d()[iC + 2] == 1) {
                    this.f89694e.e(i12);
                }
            }
            int i15 = iF - iC;
            this.f89695f.b(this.f89696g - ((long) i15), i15, this.f89699j);
            this.f89695f.c(i12, this.f89700k);
            iE = i11;
        }
        if (!this.f89699j) {
            this.f89693d.a(bArrD, iE, iF);
        }
        this.f89695f.a(bArrD, iE, iF);
        u uVar3 = this.f89694e;
        if (uVar3 != null) {
            uVar3.a(bArrD, iE, iF);
        }
    }

    @Override // t2.m
    public void e(k2.j extractorOutput, i0.d idGenerator) {
        idGenerator.a();
        this.f89697h = idGenerator.b();
        k2.y yVarM = extractorOutput.m(idGenerator.c(), 2);
        this.f89698i = yVarM;
        this.f89695f = new b(yVarM);
        k0 k0Var = this.f89690a;
        if (k0Var != null) {
            k0Var.b(extractorOutput, idGenerator);
        }
    }

    @Override // t2.m
    public void f(long pesTimeUs, int flags) {
        this.f89700k = pesTimeUs;
    }

    @Override // t2.m
    public void d() {
    }
}
