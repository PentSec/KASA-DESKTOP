package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.Log;
import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.PreserveAspectRatio;
import com.caverock.androidsvg.SVG;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.notifications.model.NotificationCategories;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: SVGAndroidRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static HashSet<String> f3456l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f3457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVG.b f3458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SVG f3461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f3462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Stack<h> f3463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Stack<SVG.h0> f3464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Stack<Matrix> f3465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Stack<Canvas> f3466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Stack<Bitmap> f3467k;

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f3470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f3471d;

        static {
            int[] iArr = new int[SVG.Style.FillRule.values().length];
            f3471d = iArr;
            try {
                iArr[SVG.Style.FillRule.EvenOdd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3471d[SVG.Style.FillRule.NonZero.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[SVG.Style.LineJoin.values().length];
            f3470c = iArr2;
            try {
                iArr2[SVG.Style.LineJoin.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3470c[SVG.Style.LineJoin.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3470c[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[SVG.Style.LineCaps.values().length];
            f3469b = iArr3;
            try {
                iArr3[SVG.Style.LineCaps.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3469b[SVG.Style.LineCaps.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3469b[SVG.Style.LineCaps.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr4 = new int[PreserveAspectRatio.Alignment.values().length];
            f3468a = iArr4;
            try {
                iArr4[PreserveAspectRatio.Alignment.XMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3468a[PreserveAspectRatio.Alignment.XMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* JADX INFO: renamed from: com.caverock.androidsvg.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class C0064b implements SVG.w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f3473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f3474c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f3479h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<c> f3472a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f3475d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3476e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3477f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3478g = -1;

        public C0064b(SVG.v vVar) {
            if (vVar == null) {
                return;
            }
            vVar.f(this);
            if (this.f3479h) {
                this.f3475d.b(this.f3472a.get(this.f3478g));
                this.f3472a.set(this.f3478g, this.f3475d);
                this.f3479h = false;
            }
            c cVar = this.f3475d;
            if (cVar != null) {
                this.f3472a.add(cVar);
            }
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void a(float f11, float f12) {
            if (this.f3479h) {
                this.f3475d.b(this.f3472a.get(this.f3478g));
                this.f3472a.set(this.f3478g, this.f3475d);
                this.f3479h = false;
            }
            c cVar = this.f3475d;
            if (cVar != null) {
                this.f3472a.add(cVar);
            }
            this.f3473b = f11;
            this.f3474c = f12;
            this.f3475d = b.this.new c(f11, f12, 0.0f, 0.0f);
            this.f3478g = this.f3472a.size();
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void b(float f11, float f12) {
            this.f3475d.a(f11, f12);
            this.f3472a.add(this.f3475d);
            b bVar = b.this;
            c cVar = this.f3475d;
            this.f3475d = bVar.new c(f11, f12, f11 - cVar.f3481a, f12 - cVar.f3482b);
            this.f3479h = false;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void c(float f11, float f12, float f13, float f14) {
            this.f3475d.a(f11, f12);
            this.f3472a.add(this.f3475d);
            this.f3475d = b.this.new c(f13, f14, f13 - f11, f14 - f12);
            this.f3479h = false;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void close() {
            this.f3472a.add(this.f3475d);
            b(this.f3473b, this.f3474c);
            this.f3479h = true;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void d(float f11, float f12, float f13, float f14, float f15, float f16) {
            if (this.f3477f || this.f3476e) {
                this.f3475d.a(f11, f12);
                this.f3472a.add(this.f3475d);
                this.f3476e = false;
            }
            this.f3475d = b.this.new c(f15, f16, f15 - f13, f16 - f14);
            this.f3479h = false;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void e(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            this.f3476e = true;
            this.f3477f = false;
            c cVar = this.f3475d;
            b.m(cVar.f3481a, cVar.f3482b, f11, f12, f13, z11, z12, f14, f15, this);
            this.f3477f = true;
            this.f3479h = false;
        }

        public List<c> f() {
            return this.f3472a;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3484d;

        public c(float f11, float f12, float f13, float f14) {
            this.f3483c = 0.0f;
            this.f3484d = 0.0f;
            this.f3481a = f11;
            this.f3482b = f12;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                this.f3483c = (float) (((double) f13) / dSqrt);
                this.f3484d = (float) (((double) f14) / dSqrt);
            }
        }

        public void a(float f11, float f12) {
            float f13 = f11 - this.f3481a;
            float f14 = f12 - this.f3482b;
            double dSqrt = Math.sqrt((f13 * f13) + (f14 * f14));
            if (dSqrt != 0.0d) {
                this.f3483c += (float) (((double) f13) / dSqrt);
                this.f3484d += (float) (((double) f14) / dSqrt);
            }
        }

        public void b(c cVar) {
            this.f3483c += cVar.f3483c;
            this.f3484d += cVar.f3484d;
        }

        public String toString() {
            return "(" + this.f3481a + SSLClient.COMMA + this.f3482b + SSLClient.WHITE_SPACE + this.f3483c + SSLClient.COMMA + this.f3484d + ")";
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class d implements SVG.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Path f3486a = new Path();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3488c;

        public d(SVG.v vVar) {
            if (vVar == null) {
                return;
            }
            vVar.f(this);
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void a(float f11, float f12) {
            this.f3486a.moveTo(f11, f12);
            this.f3487b = f11;
            this.f3488c = f12;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void b(float f11, float f12) {
            this.f3486a.lineTo(f11, f12);
            this.f3487b = f11;
            this.f3488c = f12;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void c(float f11, float f12, float f13, float f14) {
            this.f3486a.quadTo(f11, f12, f13, f14);
            this.f3487b = f13;
            this.f3488c = f14;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void close() {
            this.f3486a.close();
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void d(float f11, float f12, float f13, float f14, float f15, float f16) {
            this.f3486a.cubicTo(f11, f12, f13, f14, f15, f16);
            this.f3487b = f15;
            this.f3488c = f16;
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void e(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            b.m(this.f3487b, this.f3488c, f11, f12, f13, z11, z12, f14, f15, this);
            this.f3487b = f14;
            this.f3488c = f15;
        }

        public Path f() {
            return this.f3486a;
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Path f3490e;

        public e(Path path, float f11, float f12) {
            super(f11, f12);
            this.f3490e = path;
        }

        @Override // com.caverock.androidsvg.b.f, com.caverock.androidsvg.b.j
        public void b(String str) {
            if (b.this.Y0()) {
                if (b.this.f3462f.f3500b) {
                    b.this.f3457a.drawTextOnPath(str, this.f3490e, this.f3492b, this.f3493c, b.this.f3462f.f3502d);
                }
                if (b.this.f3462f.f3501c) {
                    b.this.f3457a.drawTextOnPath(str, this.f3490e, this.f3492b, this.f3493c, b.this.f3462f.f3503e);
                }
            }
            this.f3492b += b.this.f3462f.f3502d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class f extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3493c;

        public f(float f11, float f12) {
            super(b.this, null);
            this.f3492b = f11;
            this.f3493c = f12;
        }

        @Override // com.caverock.androidsvg.b.j
        public void b(String str) {
            b.C("TextSequence render", new Object[0]);
            if (b.this.Y0()) {
                if (b.this.f3462f.f3500b) {
                    b.this.f3457a.drawText(str, this.f3492b, this.f3493c, b.this.f3462f.f3502d);
                }
                if (b.this.f3462f.f3501c) {
                    b.this.f3457a.drawText(str, this.f3492b, this.f3493c, b.this.f3462f.f3503e);
                }
            }
            this.f3492b += b.this.f3462f.f3502d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Path f3497d;

        public g(float f11, float f12, Path path) {
            super(b.this, null);
            this.f3495b = f11;
            this.f3496c = f12;
            this.f3497d = path;
        }

        @Override // com.caverock.androidsvg.b.j
        public boolean a(SVG.w0 w0Var) {
            if (!(w0Var instanceof SVG.x0)) {
                return true;
            }
            b.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // com.caverock.androidsvg.b.j
        public void b(String str) {
            if (b.this.Y0()) {
                Path path = new Path();
                b.this.f3462f.f3502d.getTextPath(str, 0, str.length(), this.f3495b, this.f3496c, path);
                this.f3497d.addPath(path);
            }
            this.f3495b += b.this.f3462f.f3502d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class h implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SVG.Style f3499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f3502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f3503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SVG.b f3504f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public SVG.b f3505g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3506i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3507k;

        public h() {
            Paint paint = new Paint();
            this.f3502d = paint;
            paint.setFlags(385);
            this.f3502d.setStyle(Paint.Style.FILL);
            this.f3502d.setTypeface(Typeface.DEFAULT);
            Paint paint2 = new Paint();
            this.f3503e = paint2;
            paint2.setFlags(385);
            this.f3503e.setStyle(Paint.Style.STROKE);
            this.f3503e.setTypeface(Typeface.DEFAULT);
            this.f3499a = SVG.Style.d();
        }

        protected Object clone() {
            try {
                h hVar = (h) super.clone();
                hVar.f3499a = (SVG.Style) this.f3499a.clone();
                hVar.f3502d = new Paint(this.f3502d);
                hVar.f3503e = new Paint(this.f3503e);
                return hVar;
            } catch (CloneNotSupportedException e11) {
                throw new InternalError(e11.toString());
            }
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RectF f3511d;

        public i(float f11, float f12) {
            super(b.this, null);
            this.f3511d = new RectF();
            this.f3509b = f11;
            this.f3510c = f12;
        }

        @Override // com.caverock.androidsvg.b.j
        public boolean a(SVG.w0 w0Var) {
            if (!(w0Var instanceof SVG.x0)) {
                return true;
            }
            SVG.x0 x0Var = (SVG.x0) w0Var;
            SVG.l0 l0VarO = w0Var.f3349a.o(x0Var.f3400o);
            if (l0VarO == null) {
                b.J("TextPath path reference '%s' not found", x0Var.f3400o);
                return false;
            }
            SVG.u uVar = (SVG.u) l0VarO;
            Path pathF = b.this.new d(uVar.f3387o).f();
            Matrix matrix = uVar.f3343n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            RectF rectF = new RectF();
            pathF.computeBounds(rectF, true);
            this.f3511d.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.b.j
        public void b(String str) {
            if (b.this.Y0()) {
                Rect rect = new Rect();
                b.this.f3462f.f3502d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f3509b, this.f3510c);
                this.f3511d.union(rectF);
            }
            this.f3509b += b.this.f3462f.f3502d.measureText(str);
        }
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private abstract class j {
        private j() {
        }

        public boolean a(SVG.w0 w0Var) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(b bVar, a aVar) {
            this();
        }
    }

    protected b(Canvas canvas, SVG.b bVar, float f11) {
        this.f3457a = canvas;
        this.f3459c = f11;
        this.f3458b = bVar;
    }

    private void A() {
        this.f3457a.restore();
        this.f3462f = this.f3463g.pop();
    }

    private void A0(SVG.l0 l0Var) {
        if (l0Var instanceof SVG.s) {
            return;
        }
        S0();
        y(l0Var);
        if (l0Var instanceof SVG.d0) {
            x0((SVG.d0) l0Var);
        } else if (l0Var instanceof SVG.b1) {
            E0((SVG.b1) l0Var);
        } else if (l0Var instanceof SVG.q0) {
            B0((SVG.q0) l0Var);
        } else if (l0Var instanceof SVG.l) {
            q0((SVG.l) l0Var);
        } else if (l0Var instanceof SVG.n) {
            r0((SVG.n) l0Var);
        } else if (l0Var instanceof SVG.u) {
            t0((SVG.u) l0Var);
        } else if (l0Var instanceof SVG.a0) {
            w0((SVG.a0) l0Var);
        } else if (l0Var instanceof SVG.d) {
            o0((SVG.d) l0Var);
        } else if (l0Var instanceof SVG.i) {
            p0((SVG.i) l0Var);
        } else if (l0Var instanceof SVG.p) {
            s0((SVG.p) l0Var);
        } else if (l0Var instanceof SVG.z) {
            v0((SVG.z) l0Var);
        } else if (l0Var instanceof SVG.y) {
            u0((SVG.y) l0Var);
        } else if (l0Var instanceof SVG.u0) {
            D0((SVG.u0) l0Var);
        }
        R0();
    }

    private void B() {
        com.caverock.androidsvg.a.a(this.f3457a, com.caverock.androidsvg.a.f3454a);
        this.f3463g.push(this.f3462f);
        this.f3462f = (h) this.f3462f.clone();
    }

    private void B0(SVG.q0 q0Var) {
        C("Switch render", new Object[0]);
        W0(this.f3462f, q0Var);
        if (E()) {
            Matrix matrix = q0Var.f3348o;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            t(q0Var);
            boolean zN0 = n0();
            K0(q0Var);
            if (zN0) {
                k0(q0Var);
            }
            U0(q0Var);
        }
    }

    private void C0(SVG.r0 r0Var, SVG.o oVar, SVG.o oVar2) {
        C("Symbol render", new Object[0]);
        if (oVar == null || !oVar.m()) {
            if (oVar2 == null || !oVar2.m()) {
                PreserveAspectRatio preserveAspectRatio = r0Var.f3357o;
                if (preserveAspectRatio == null) {
                    preserveAspectRatio = PreserveAspectRatio.f3233e;
                }
                W0(this.f3462f, r0Var);
                this.f3462f.f3504f = new SVG.b(0.0f, 0.0f, oVar != null ? oVar.h(this) : this.f3462f.f3504f.f3293c, oVar2 != null ? oVar2.h(this) : this.f3462f.f3504f.f3294d);
                if (!this.f3462f.f3499a.H.booleanValue()) {
                    SVG.b bVar = this.f3462f.f3504f;
                    O0(bVar.f3291a, bVar.f3292b, bVar.f3293c, bVar.f3294d);
                }
                SVG.b bVar2 = r0Var.f3369p;
                if (bVar2 != null) {
                    this.f3457a.concat(s(this.f3462f.f3504f, bVar2, preserveAspectRatio));
                    this.f3462f.f3505g = r0Var.f3369p;
                }
                boolean zN0 = n0();
                F0(r0Var, true);
                if (zN0) {
                    k0(r0Var);
                }
                U0(r0Var);
            }
        }
    }

    private void D(boolean z11, SVG.b bVar, SVG.t tVar) {
        SVG.l0 l0VarO = this.f3461e.o(tVar.f3384a);
        if (l0VarO != null) {
            if (l0VarO instanceof SVG.k0) {
                b0(z11, bVar, (SVG.k0) l0VarO);
            }
            if (l0VarO instanceof SVG.o0) {
                h0(z11, bVar, (SVG.o0) l0VarO);
            }
            if (l0VarO instanceof SVG.b0) {
                Q0(z11, (SVG.b0) l0VarO);
                return;
            }
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = z11 ? "Fill" : "Stroke";
        objArr[1] = tVar.f3384a;
        J("%s reference '%s' not found", objArr);
        SVG.m0 m0Var = tVar.f3385b;
        if (m0Var != null) {
            P0(this.f3462f, z11, m0Var);
        } else if (z11) {
            this.f3462f.f3500b = false;
        } else {
            this.f3462f.f3501c = false;
        }
    }

    private void D0(SVG.u0 u0Var) {
        C("Text render", new Object[0]);
        W0(this.f3462f, u0Var);
        if (E()) {
            Matrix matrix = u0Var.f3389s;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            List<SVG.o> list = u0Var.f3404o;
            float fJ = 0.0f;
            float fH = (list == null || list.size() == 0) ? 0.0f : u0Var.f3404o.get(0).h(this);
            List<SVG.o> list2 = u0Var.f3405p;
            float fJ2 = (list2 == null || list2.size() == 0) ? 0.0f : u0Var.f3405p.get(0).j(this);
            List<SVG.o> list3 = u0Var.f3406q;
            float fH2 = (list3 == null || list3.size() == 0) ? 0.0f : u0Var.f3406q.get(0).h(this);
            List<SVG.o> list4 = u0Var.f3407r;
            if (list4 != null && list4.size() != 0) {
                fJ = u0Var.f3407r.get(0).j(this);
            }
            SVG.Style.TextAnchor textAnchorS = S();
            if (textAnchorS != SVG.Style.TextAnchor.Start) {
                float fR = r(u0Var);
                if (textAnchorS == SVG.Style.TextAnchor.Middle) {
                    fR /= 2.0f;
                }
                fH -= fR;
            }
            if (u0Var.f3332h == null) {
                i iVar = new i(fH, fJ2);
                I(u0Var, iVar);
                RectF rectF = iVar.f3511d;
                u0Var.f3332h = new SVG.b(rectF.left, rectF.top, rectF.width(), iVar.f3511d.height());
            }
            U0(u0Var);
            v(u0Var);
            t(u0Var);
            boolean zN0 = n0();
            I(u0Var, new f(fH + fH2, fJ2 + fJ));
            if (zN0) {
                k0(u0Var);
            }
        }
    }

    private boolean E() {
        Boolean bool = this.f3462f.f3499a.Q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void E0(SVG.b1 b1Var) {
        C("Use render", new Object[0]);
        SVG.o oVar = b1Var.f3298s;
        if (oVar == null || !oVar.m()) {
            SVG.o oVar2 = b1Var.f3299t;
            if (oVar2 == null || !oVar2.m()) {
                W0(this.f3462f, b1Var);
                if (E()) {
                    SVG.l0 l0VarO = b1Var.f3349a.o(b1Var.f3295p);
                    if (l0VarO == null) {
                        J("Use reference '%s' not found", b1Var.f3295p);
                        return;
                    }
                    Matrix matrix = b1Var.f3348o;
                    if (matrix != null) {
                        this.f3457a.concat(matrix);
                    }
                    Matrix matrix2 = new Matrix();
                    SVG.o oVar3 = b1Var.f3296q;
                    float fH = oVar3 != null ? oVar3.h(this) : 0.0f;
                    SVG.o oVar4 = b1Var.f3297r;
                    matrix2.preTranslate(fH, oVar4 != null ? oVar4.j(this) : 0.0f);
                    this.f3457a.concat(matrix2);
                    t(b1Var);
                    boolean zN0 = n0();
                    j0(b1Var);
                    if (l0VarO instanceof SVG.d0) {
                        S0();
                        SVG.d0 d0Var = (SVG.d0) l0VarO;
                        SVG.o oVar5 = b1Var.f3298s;
                        if (oVar5 == null) {
                            oVar5 = d0Var.f3310s;
                        }
                        SVG.o oVar6 = b1Var.f3299t;
                        if (oVar6 == null) {
                            oVar6 = d0Var.f3311t;
                        }
                        y0(d0Var, oVar5, oVar6);
                        R0();
                    } else if (l0VarO instanceof SVG.r0) {
                        SVG.o oVar7 = b1Var.f3298s;
                        if (oVar7 == null) {
                            oVar7 = new SVG.o(100.0f, SVG.Unit.percent);
                        }
                        SVG.o oVar8 = b1Var.f3299t;
                        if (oVar8 == null) {
                            oVar8 = new SVG.o(100.0f, SVG.Unit.percent);
                        }
                        S0();
                        C0((SVG.r0) l0VarO, oVar7, oVar8);
                        R0();
                    } else {
                        A0(l0VarO);
                    }
                    i0();
                    if (zN0) {
                        k0(b1Var);
                    }
                    U0(b1Var);
                }
            }
        }
    }

    private void F(SVG.i0 i0Var, Path path) {
        SVG.m0 m0Var = this.f3462f.f3499a.f3249b;
        if (m0Var instanceof SVG.t) {
            SVG.l0 l0VarO = this.f3461e.o(((SVG.t) m0Var).f3384a);
            if (l0VarO instanceof SVG.x) {
                P(i0Var, path, (SVG.x) l0VarO);
                return;
            }
        }
        this.f3457a.drawPath(path, this.f3462f.f3502d);
    }

    private void F0(SVG.h0 h0Var, boolean z11) {
        if (z11) {
            j0(h0Var);
        }
        Iterator<SVG.l0> it = h0Var.a().iterator();
        while (it.hasNext()) {
            A0(it.next());
        }
        if (z11) {
            i0();
        }
    }

    private void G(Path path) {
        h hVar = this.f3462f;
        if (hVar.f3499a.f3272y1 != SVG.Style.VectorEffect.NonScalingStroke) {
            this.f3457a.drawPath(path, hVar.f3503e);
            return;
        }
        Matrix matrix = this.f3457a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f3457a.setMatrix(new Matrix());
        Shader shader = this.f3462f.f3503e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f3457a.drawPath(path2, this.f3462f.f3503e);
        this.f3457a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void H() {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f3457a.getWidth(), this.f3457a.getHeight(), Bitmap.Config.ARGB_8888);
            this.f3467k.push(bitmapCreateBitmap);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setMatrix(this.f3457a.getMatrix());
            this.f3457a = canvas;
        } catch (OutOfMemoryError e11) {
            J("Not enough memory to create temporary bitmaps for mask processing", new Object[0]);
            throw e11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ff, code lost:
    
        if (r7 != 8) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void H0(com.caverock.androidsvg.SVG.q r12, com.caverock.androidsvg.b.c r13) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.b.H0(com.caverock.androidsvg.SVG$q, com.caverock.androidsvg.b$c):void");
    }

    private void I(SVG.w0 w0Var, j jVar) {
        if (E()) {
            Iterator<SVG.l0> it = w0Var.f3316i.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                SVG.l0 next = it.next();
                if (next instanceof SVG.a1) {
                    jVar.b(T0(((SVG.a1) next).f3289c, z11, !it.hasNext()));
                } else {
                    m0(next, jVar);
                }
                z11 = false;
            }
        }
    }

    private void I0(SVG.k kVar) {
        SVG.q qVar;
        SVG.q qVar2;
        SVG.q qVar3;
        int size;
        SVG.Style style = this.f3462f.f3499a;
        String str = style.L;
        if (str == null && style.M == null && style.P == null) {
            return;
        }
        if (str == null) {
            qVar = null;
        } else {
            SVG.l0 l0VarO = kVar.f3349a.o(str);
            if (l0VarO != null) {
                qVar = (SVG.q) l0VarO;
            } else {
                J("Marker reference '%s' not found", this.f3462f.f3499a.L);
                qVar = null;
            }
        }
        String str2 = this.f3462f.f3499a.M;
        if (str2 == null) {
            qVar2 = null;
        } else {
            SVG.l0 l0VarO2 = kVar.f3349a.o(str2);
            if (l0VarO2 != null) {
                qVar2 = (SVG.q) l0VarO2;
            } else {
                J("Marker reference '%s' not found", this.f3462f.f3499a.M);
                qVar2 = null;
            }
        }
        String str3 = this.f3462f.f3499a.P;
        if (str3 == null) {
            qVar3 = null;
        } else {
            SVG.l0 l0VarO3 = kVar.f3349a.o(str3);
            if (l0VarO3 != null) {
                qVar3 = (SVG.q) l0VarO3;
            } else {
                J("Marker reference '%s' not found", this.f3462f.f3499a.P);
                qVar3 = null;
            }
        }
        List<c> listF = kVar instanceof SVG.u ? new C0064b(((SVG.u) kVar).f3387o).f() : kVar instanceof SVG.p ? o((SVG.p) kVar) : p((SVG.y) kVar);
        if (listF == null || (size = listF.size()) == 0) {
            return;
        }
        SVG.Style style2 = this.f3462f.f3499a;
        style2.P = null;
        style2.M = null;
        style2.L = null;
        if (qVar != null) {
            H0(qVar, listF.get(0));
        }
        if (qVar2 != null) {
            for (int i11 = 1; i11 < size - 1; i11++) {
                H0(qVar2, listF.get(i11));
            }
        }
        if (qVar3 != null) {
            H0(qVar3, listF.get(size - 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void J0(SVG.r rVar, SVG.i0 i0Var) {
        float fH;
        float fJ;
        C("Mask render", new Object[0]);
        Boolean bool = rVar.f3376o;
        boolean z11 = true;
        if (bool != null && bool.booleanValue()) {
            SVG.o oVar = rVar.f3380s;
            fH = oVar != null ? oVar.h(this) : i0Var.f3332h.f3293c;
            SVG.o oVar2 = rVar.f3381t;
            fJ = oVar2 != null ? oVar2.j(this) : i0Var.f3332h.f3294d;
            SVG.o oVar3 = rVar.f3378q;
            if (oVar3 != null) {
                oVar3.h(this);
            } else {
                SVG.b bVar = i0Var.f3332h;
                float f11 = bVar.f3291a;
                float f12 = bVar.f3293c;
            }
            SVG.o oVar4 = rVar.f3379r;
            if (oVar4 != null) {
                oVar4.j(this);
            } else {
                SVG.b bVar2 = i0Var.f3332h;
                float f13 = bVar2.f3292b;
                float f14 = bVar2.f3294d;
            }
        } else {
            SVG.o oVar5 = rVar.f3378q;
            if (oVar5 != null) {
                oVar5.g(this, 1.0f);
            }
            SVG.o oVar6 = rVar.f3379r;
            if (oVar6 != null) {
                oVar6.g(this, 1.0f);
            }
            SVG.o oVar7 = rVar.f3380s;
            float fG = oVar7 != null ? oVar7.g(this, 1.0f) : 1.2f;
            SVG.o oVar8 = rVar.f3381t;
            float fG2 = oVar8 != null ? oVar8.g(this, 1.0f) : 1.2f;
            SVG.b bVar3 = i0Var.f3332h;
            float f15 = bVar3.f3291a;
            float f16 = bVar3.f3293c;
            float f17 = bVar3.f3292b;
            fH = fG * f16;
            fJ = fG2 * bVar3.f3294d;
        }
        if (fH == 0.0f || fJ == 0.0f) {
            return;
        }
        S0();
        h hVarQ = Q(rVar);
        this.f3462f = hVarQ;
        hVarQ.f3499a.f3264r = Float.valueOf(1.0f);
        Boolean bool2 = rVar.f3377p;
        if (bool2 != null && !bool2.booleanValue()) {
            z11 = false;
        }
        if (!z11) {
            Canvas canvas = this.f3457a;
            SVG.b bVar4 = i0Var.f3332h;
            canvas.translate(bVar4.f3291a, bVar4.f3292b);
            Canvas canvas2 = this.f3457a;
            SVG.b bVar5 = i0Var.f3332h;
            canvas2.scale(bVar5.f3293c, bVar5.f3294d);
        }
        F0(rVar, false);
        R0();
    }

    private void K(SVG.w0 w0Var, StringBuilder sb2) {
        Iterator<SVG.l0> it = w0Var.f3316i.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            SVG.l0 next = it.next();
            if (next instanceof SVG.w0) {
                K((SVG.w0) next, sb2);
            } else if (next instanceof SVG.a1) {
                sb2.append(T0(((SVG.a1) next).f3289c, z11, !it.hasNext()));
            }
            z11 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(SVG.q0 q0Var) {
        Set<String> setG;
        String language = Locale.getDefault().getLanguage();
        this.f3461e.f();
        for (SVG.l0 l0Var : q0Var.a()) {
            if (l0Var instanceof SVG.e0) {
                SVG.e0 e0Var = (SVG.e0) l0Var;
                if (e0Var.b() == null && ((setG = e0Var.g()) == null || (!setG.isEmpty() && setG.contains(language)))) {
                    Set<String> requiredFeatures = e0Var.getRequiredFeatures();
                    if (requiredFeatures != null) {
                        if (f3456l == null) {
                            Z();
                        }
                        if (requiredFeatures.isEmpty() || !f3456l.containsAll(requiredFeatures)) {
                        }
                    }
                    Set<String> setF = e0Var.f();
                    if (setF != null) {
                        setF.isEmpty();
                    } else {
                        Set<String> setM = e0Var.m();
                        if (setM == null) {
                            A0(l0Var);
                            return;
                        }
                        setM.isEmpty();
                    }
                }
            }
        }
    }

    private void L(SVG.j jVar, String str) {
        SVG.l0 l0VarO = jVar.f3349a.o(str);
        if (l0VarO == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(l0VarO instanceof SVG.j)) {
            J("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (l0VarO == jVar) {
            J("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        SVG.j jVar2 = (SVG.j) l0VarO;
        if (jVar.f3334i == null) {
            jVar.f3334i = jVar2.f3334i;
        }
        if (jVar.f3335j == null) {
            jVar.f3335j = jVar2.f3335j;
        }
        if (jVar.f3336k == null) {
            jVar.f3336k = jVar2.f3336k;
        }
        if (jVar.f3333h.isEmpty()) {
            jVar.f3333h = jVar2.f3333h;
        }
        try {
            if (jVar instanceof SVG.k0) {
                M((SVG.k0) jVar, (SVG.k0) l0VarO);
            } else {
                N((SVG.o0) jVar, (SVG.o0) l0VarO);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jVar2.f3337l;
        if (str2 != null) {
            L(jVar, str2);
        }
    }

    private void L0(SVG.x0 x0Var) {
        C("TextPath render", new Object[0]);
        W0(this.f3462f, x0Var);
        if (E() && Y0()) {
            SVG.l0 l0VarO = x0Var.f3349a.o(x0Var.f3400o);
            if (l0VarO == null) {
                J("TextPath reference '%s' not found", x0Var.f3400o);
                return;
            }
            SVG.u uVar = (SVG.u) l0VarO;
            Path pathF = new d(uVar.f3387o).f();
            Matrix matrix = uVar.f3343n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathF, false);
            SVG.o oVar = x0Var.f3401p;
            float fG = oVar != null ? oVar.g(this, pathMeasure.getLength()) : 0.0f;
            SVG.Style.TextAnchor textAnchorS = S();
            if (textAnchorS != SVG.Style.TextAnchor.Start) {
                float fR = r(x0Var);
                if (textAnchorS == SVG.Style.TextAnchor.Middle) {
                    fR /= 2.0f;
                }
                fG -= fR;
            }
            v((SVG.i0) x0Var.d());
            boolean zN0 = n0();
            I(x0Var, new e(pathF, fG, 0.0f));
            if (zN0) {
                k0(x0Var);
            }
        }
    }

    private void M(SVG.k0 k0Var, SVG.k0 k0Var2) {
        if (k0Var.f3344m == null) {
            k0Var.f3344m = k0Var2.f3344m;
        }
        if (k0Var.f3345n == null) {
            k0Var.f3345n = k0Var2.f3345n;
        }
        if (k0Var.f3346o == null) {
            k0Var.f3346o = k0Var2.f3346o;
        }
        if (k0Var.f3347p == null) {
            k0Var.f3347p = k0Var2.f3347p;
        }
    }

    private boolean M0() {
        h hVar = this.f3462f;
        if (hVar.f3499a.f3250b1 != null && !hVar.f3507k) {
            Z0("Masks are not supported when using getPicture()", new Object[0]);
        }
        if (this.f3462f.f3499a.f3264r.floatValue() >= 1.0f) {
            h hVar2 = this.f3462f;
            if (hVar2.f3499a.f3250b1 == null || !hVar2.f3507k) {
                return false;
            }
        }
        return true;
    }

    private void N(SVG.o0 o0Var, SVG.o0 o0Var2) {
        if (o0Var.f3360m == null) {
            o0Var.f3360m = o0Var2.f3360m;
        }
        if (o0Var.f3361n == null) {
            o0Var.f3361n = o0Var2.f3361n;
        }
        if (o0Var.f3362o == null) {
            o0Var.f3362o = o0Var2.f3362o;
        }
        if (o0Var.f3363p == null) {
            o0Var.f3363p = o0Var2.f3363p;
        }
        if (o0Var.f3364q == null) {
            o0Var.f3364q = o0Var2.f3364q;
        }
    }

    private void N0() {
        this.f3462f = new h();
        this.f3463g = new Stack<>();
        V0(this.f3462f, SVG.Style.d());
        h hVar = this.f3462f;
        hVar.f3504f = this.f3458b;
        hVar.f3506i = false;
        hVar.f3507k = this.f3460d;
        this.f3463g.push((h) hVar.clone());
        this.f3466j = new Stack<>();
        this.f3467k = new Stack<>();
        this.f3465i = new Stack<>();
        this.f3464h = new Stack<>();
    }

    private void O(SVG.x xVar, String str) {
        SVG.l0 l0VarO = xVar.f3349a.o(str);
        if (l0VarO == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(l0VarO instanceof SVG.x)) {
            J("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (l0VarO == xVar) {
            J("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        SVG.x xVar2 = (SVG.x) l0VarO;
        if (xVar.f3392q == null) {
            xVar.f3392q = xVar2.f3392q;
        }
        if (xVar.f3393r == null) {
            xVar.f3393r = xVar2.f3393r;
        }
        if (xVar.f3394s == null) {
            xVar.f3394s = xVar2.f3394s;
        }
        if (xVar.f3395t == null) {
            xVar.f3395t = xVar2.f3395t;
        }
        if (xVar.f3396u == null) {
            xVar.f3396u = xVar2.f3396u;
        }
        if (xVar.f3397v == null) {
            xVar.f3397v = xVar2.f3397v;
        }
        if (xVar.f3398w == null) {
            xVar.f3398w = xVar2.f3398w;
        }
        if (xVar.f3316i.isEmpty()) {
            xVar.f3316i = xVar2.f3316i;
        }
        if (xVar.f3369p == null) {
            xVar.f3369p = xVar2.f3369p;
        }
        if (xVar.f3357o == null) {
            xVar.f3357o = xVar2.f3357o;
        }
        String str2 = xVar2.f3399x;
        if (str2 != null) {
            O(xVar, str2);
        }
    }

    private void O0(float f11, float f12, float f13, float f14) {
        float fH = f13 + f11;
        float fJ = f14 + f12;
        SVG.c cVar = this.f3462f.f3499a.I;
        if (cVar != null) {
            f11 += cVar.f3303d.h(this);
            f12 += this.f3462f.f3499a.I.f3300a.j(this);
            fH -= this.f3462f.f3499a.I.f3301b.h(this);
            fJ -= this.f3462f.f3499a.I.f3302c.j(this);
        }
        this.f3457a.clipRect(f11, f12, fH, fJ);
    }

    private void P(SVG.i0 i0Var, Path path, SVG.x xVar) {
        float fH;
        float fJ;
        float fJ2;
        float fH2;
        Boolean bool = xVar.f3392q;
        boolean z11 = bool != null && bool.booleanValue();
        String str = xVar.f3399x;
        if (str != null) {
            O(xVar, str);
        }
        if (z11) {
            SVG.o oVar = xVar.f3395t;
            fH = oVar != null ? oVar.h(this) : 0.0f;
            SVG.o oVar2 = xVar.f3396u;
            fJ2 = oVar2 != null ? oVar2.j(this) : 0.0f;
            SVG.o oVar3 = xVar.f3397v;
            fH2 = oVar3 != null ? oVar3.h(this) : 0.0f;
            SVG.o oVar4 = xVar.f3398w;
            fJ = oVar4 != null ? oVar4.j(this) : 0.0f;
        } else {
            SVG.o oVar5 = xVar.f3395t;
            float fG = oVar5 != null ? oVar5.g(this, 1.0f) : 0.0f;
            SVG.o oVar6 = xVar.f3396u;
            float fG2 = oVar6 != null ? oVar6.g(this, 1.0f) : 0.0f;
            SVG.o oVar7 = xVar.f3397v;
            float fG3 = oVar7 != null ? oVar7.g(this, 1.0f) : 0.0f;
            SVG.o oVar8 = xVar.f3398w;
            float fG4 = oVar8 != null ? oVar8.g(this, 1.0f) : 0.0f;
            SVG.b bVar = i0Var.f3332h;
            float f11 = bVar.f3291a;
            float f12 = bVar.f3293c;
            fH = (fG * f12) + f11;
            float f13 = bVar.f3292b;
            float f14 = bVar.f3294d;
            float f15 = fG3 * f12;
            fJ = fG4 * f14;
            fJ2 = (fG2 * f14) + f13;
            fH2 = f15;
        }
        if (fH2 == 0.0f || fJ == 0.0f) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = xVar.f3357o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f3233e;
        }
        S0();
        this.f3457a.clipPath(path);
        h hVar = new h();
        V0(hVar, SVG.Style.d());
        hVar.f3499a.H = Boolean.FALSE;
        this.f3462f = R(xVar, hVar);
        SVG.b bVar2 = i0Var.f3332h;
        Matrix matrix = xVar.f3394s;
        if (matrix != null) {
            this.f3457a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (xVar.f3394s.invert(matrix2)) {
                SVG.b bVar3 = i0Var.f3332h;
                SVG.b bVar4 = i0Var.f3332h;
                SVG.b bVar5 = i0Var.f3332h;
                float[] fArr = {bVar3.f3291a, bVar3.f3292b, bVar3.e(), bVar4.f3292b, bVar4.e(), i0Var.f3332h.f(), bVar5.f3291a, bVar5.f()};
                matrix2.mapPoints(fArr);
                float f16 = fArr[0];
                float f17 = fArr[1];
                RectF rectF = new RectF(f16, f17, f16, f17);
                for (int i11 = 2; i11 <= 6; i11 += 2) {
                    float f18 = fArr[i11];
                    if (f18 < rectF.left) {
                        rectF.left = f18;
                    }
                    if (f18 > rectF.right) {
                        rectF.right = f18;
                    }
                    float f19 = fArr[i11 + 1];
                    if (f19 < rectF.top) {
                        rectF.top = f19;
                    }
                    if (f19 > rectF.bottom) {
                        rectF.bottom = f19;
                    }
                }
                float f21 = rectF.left;
                float f22 = rectF.top;
                bVar2 = new SVG.b(f21, f22, rectF.right - f21, rectF.bottom - f22);
            }
        }
        float fFloor = fH + (((float) Math.floor((bVar2.f3291a - fH) / fH2)) * fH2);
        float fE = bVar2.e();
        float f23 = bVar2.f();
        SVG.b bVar6 = new SVG.b(0.0f, 0.0f, fH2, fJ);
        for (float fFloor2 = fJ2 + (((float) Math.floor((bVar2.f3292b - fJ2) / fJ)) * fJ); fFloor2 < f23; fFloor2 += fJ) {
            for (float f24 = fFloor; f24 < fE; f24 += fH2) {
                bVar6.f3291a = f24;
                bVar6.f3292b = fFloor2;
                S0();
                if (!this.f3462f.f3499a.H.booleanValue()) {
                    O0(bVar6.f3291a, bVar6.f3292b, bVar6.f3293c, bVar6.f3294d);
                }
                SVG.b bVar7 = xVar.f3369p;
                if (bVar7 != null) {
                    this.f3457a.concat(s(bVar6, bVar7, preserveAspectRatio));
                } else {
                    Boolean bool2 = xVar.f3393r;
                    boolean z12 = bool2 == null || bool2.booleanValue();
                    this.f3457a.translate(f24, fFloor2);
                    if (!z12) {
                        Canvas canvas = this.f3457a;
                        SVG.b bVar8 = i0Var.f3332h;
                        canvas.scale(bVar8.f3293c, bVar8.f3294d);
                    }
                }
                boolean zN0 = n0();
                Iterator<SVG.l0> it = xVar.f3316i.iterator();
                while (it.hasNext()) {
                    A0(it.next());
                }
                if (zN0) {
                    k0(xVar);
                }
                R0();
            }
        }
        R0();
    }

    private void P0(h hVar, boolean z11, SVG.m0 m0Var) {
        int i11;
        SVG.Style style = hVar.f3499a;
        float fFloatValue = (z11 ? style.f3252d : style.f3254f).floatValue();
        if (m0Var instanceof SVG.f) {
            i11 = ((SVG.f) m0Var).f3315a;
        } else if (!(m0Var instanceof SVG.g)) {
            return;
        } else {
            i11 = hVar.f3499a.f3265s.f3315a;
        }
        int iZ = i11 | (z(fFloatValue) << 24);
        if (z11) {
            hVar.f3502d.setColor(iZ);
        } else {
            hVar.f3503e.setColor(iZ);
        }
    }

    private h Q(SVG.l0 l0Var) {
        h hVar = new h();
        V0(hVar, SVG.Style.d());
        return R(l0Var, hVar);
    }

    private void Q0(boolean z11, SVG.b0 b0Var) {
        if (z11) {
            if (a0(b0Var.f3340e, 2147483648L)) {
                h hVar = this.f3462f;
                SVG.Style style = hVar.f3499a;
                SVG.m0 m0Var = b0Var.f3340e.f3257i1;
                style.f3249b = m0Var;
                hVar.f3500b = m0Var != null;
            }
            if (a0(b0Var.f3340e, 4294967296L)) {
                this.f3462f.f3499a.f3252d = b0Var.f3340e.f3262p1;
            }
            if (a0(b0Var.f3340e, 6442450944L)) {
                h hVar2 = this.f3462f;
                P0(hVar2, z11, hVar2.f3499a.f3249b);
                return;
            }
            return;
        }
        if (a0(b0Var.f3340e, 2147483648L)) {
            h hVar3 = this.f3462f;
            SVG.Style style2 = hVar3.f3499a;
            SVG.m0 m0Var2 = b0Var.f3340e.f3257i1;
            style2.f3253e = m0Var2;
            hVar3.f3501c = m0Var2 != null;
        }
        if (a0(b0Var.f3340e, 4294967296L)) {
            this.f3462f.f3499a.f3254f = b0Var.f3340e.f3262p1;
        }
        if (a0(b0Var.f3340e, 6442450944L)) {
            h hVar4 = this.f3462f;
            P0(hVar4, z11, hVar4.f3499a.f3253e);
        }
    }

    private h R(SVG.l0 l0Var, h hVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (l0Var instanceof SVG.j0) {
                arrayList.add(0, (SVG.j0) l0Var);
            }
            Object obj = l0Var.f3350b;
            if (obj == null) {
                break;
            }
            l0Var = (SVG.l0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(hVar, (SVG.j0) it.next());
        }
        SVG.b bVar = this.f3461e.k().f3369p;
        hVar.f3505g = bVar;
        if (bVar == null) {
            hVar.f3505g = this.f3458b;
        }
        hVar.f3504f = this.f3458b;
        hVar.f3507k = this.f3462f.f3507k;
        return hVar;
    }

    private void R0() {
        this.f3457a.restore();
        this.f3462f = this.f3463g.pop();
    }

    private SVG.Style.TextAnchor S() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.f3462f.f3499a;
        if (style.A == SVG.Style.TextDirection.LTR || (textAnchor = style.B) == SVG.Style.TextAnchor.Middle) {
            return style.B;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.End : textAnchor2;
    }

    private void S0() {
        this.f3457a.save();
        this.f3463g.push(this.f3462f);
        this.f3462f = (h) this.f3462f.clone();
    }

    private Path.FillType T() {
        SVG.Style.FillRule fillRule = this.f3462f.f3499a.f3261p0;
        return fillRule == null ? Path.FillType.WINDING : a.f3471d[fillRule.ordinal()] != 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private String T0(String str, boolean z11, boolean z12) {
        if (this.f3462f.f3506i) {
            return str.replaceAll("[\\n\\t]", SSLClient.WHITE_SPACE);
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", SSLClient.WHITE_SPACE);
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z12) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", SSLClient.WHITE_SPACE);
    }

    private void U0(SVG.i0 i0Var) {
        if (i0Var.f3350b == null || i0Var.f3332h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.f3465i.peek().invert(matrix)) {
            SVG.b bVar = i0Var.f3332h;
            SVG.b bVar2 = i0Var.f3332h;
            SVG.b bVar3 = i0Var.f3332h;
            float[] fArr = {bVar.f3291a, bVar.f3292b, bVar.e(), bVar2.f3292b, bVar2.e(), i0Var.f3332h.f(), bVar3.f3291a, bVar3.f()};
            matrix.preConcat(this.f3457a.getMatrix());
            matrix.mapPoints(fArr);
            float f11 = fArr[0];
            float f12 = fArr[1];
            RectF rectF = new RectF(f11, f12, f11, f12);
            for (int i11 = 2; i11 <= 6; i11 += 2) {
                float f13 = fArr[i11];
                if (f13 < rectF.left) {
                    rectF.left = f13;
                }
                if (f13 > rectF.right) {
                    rectF.right = f13;
                }
                float f14 = fArr[i11 + 1];
                if (f14 < rectF.top) {
                    rectF.top = f14;
                }
                if (f14 > rectF.bottom) {
                    rectF.bottom = f14;
                }
            }
            SVG.i0 i0Var2 = (SVG.i0) this.f3464h.peek();
            SVG.b bVar4 = i0Var2.f3332h;
            if (bVar4 == null) {
                i0Var2.f3332h = SVG.b.d(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                bVar4.g(SVG.b.d(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private void V0(h hVar, SVG.Style style) {
        SVG svg;
        if (a0(style, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)) {
            hVar.f3499a.f3265s = style.f3265s;
        }
        if (a0(style, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH)) {
            hVar.f3499a.f3264r = style.f3264r;
        }
        if (a0(style, 1L)) {
            hVar.f3499a.f3249b = style.f3249b;
            hVar.f3500b = style.f3249b != null;
        }
        if (a0(style, 4L)) {
            hVar.f3499a.f3252d = style.f3252d;
        }
        if (a0(style, 6149L)) {
            P0(hVar, true, hVar.f3499a.f3249b);
        }
        if (a0(style, 2L)) {
            hVar.f3499a.f3251c = style.f3251c;
        }
        if (a0(style, 8L)) {
            hVar.f3499a.f3253e = style.f3253e;
            hVar.f3501c = style.f3253e != null;
        }
        if (a0(style, 16L)) {
            hVar.f3499a.f3254f = style.f3254f;
        }
        if (a0(style, 6168L)) {
            P0(hVar, false, hVar.f3499a.f3253e);
        }
        if (a0(style, 34359738368L)) {
            hVar.f3499a.f3272y1 = style.f3272y1;
        }
        if (a0(style, 32L)) {
            SVG.Style style2 = hVar.f3499a;
            SVG.o oVar = style.f3255g;
            style2.f3255g = oVar;
            hVar.f3503e.setStrokeWidth(oVar.f(this));
        }
        if (a0(style, 64L)) {
            hVar.f3499a.f3256i = style.f3256i;
            int i11 = a.f3469b[style.f3256i.ordinal()];
            if (i11 == 1) {
                hVar.f3503e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i11 == 2) {
                hVar.f3503e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i11 == 3) {
                hVar.f3503e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (a0(style, 128L)) {
            hVar.f3499a.f3258k = style.f3258k;
            int i12 = a.f3470c[style.f3258k.ordinal()];
            if (i12 == 1) {
                hVar.f3503e.setStrokeJoin(Paint.Join.MITER);
            } else if (i12 == 2) {
                hVar.f3503e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i12 == 3) {
                hVar.f3503e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (a0(style, 256L)) {
            hVar.f3499a.f3259o = style.f3259o;
            hVar.f3503e.setStrokeMiter(style.f3259o.floatValue());
        }
        if (a0(style, 512L)) {
            hVar.f3499a.f3260p = style.f3260p;
        }
        if (a0(style, PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)) {
            hVar.f3499a.f3263q = style.f3263q;
        }
        Typeface typefaceX = null;
        if (a0(style, 1536L)) {
            SVG.o[] oVarArr = hVar.f3499a.f3260p;
            if (oVarArr == null) {
                hVar.f3503e.setPathEffect(null);
            } else {
                int length = oVarArr.length;
                int i13 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i13];
                float f11 = 0.0f;
                for (int i14 = 0; i14 < i13; i14++) {
                    float f12 = hVar.f3499a.f3260p[i14 % length].f(this);
                    fArr[i14] = f12;
                    f11 += f12;
                }
                if (f11 == 0.0f) {
                    hVar.f3503e.setPathEffect(null);
                } else {
                    float f13 = hVar.f3499a.f3263q.f(this);
                    if (f13 < 0.0f) {
                        f13 = (f13 % f11) + f11;
                    }
                    hVar.f3503e.setPathEffect(new DashPathEffect(fArr, f13));
                }
            }
        }
        if (a0(style, 16384L)) {
            float fU = U();
            hVar.f3499a.f3268w = style.f3268w;
            hVar.f3502d.setTextSize(style.f3268w.g(this, fU));
            hVar.f3503e.setTextSize(style.f3268w.g(this, fU));
        }
        if (a0(style, 8192L)) {
            hVar.f3499a.f3266v = style.f3266v;
        }
        if (a0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
            if (style.f3269x.intValue() == -1 && hVar.f3499a.f3269x.intValue() > 100) {
                SVG.Style style3 = hVar.f3499a;
                style3.f3269x = Integer.valueOf(style3.f3269x.intValue() - 100);
            } else if (style.f3269x.intValue() != 1 || hVar.f3499a.f3269x.intValue() >= 900) {
                hVar.f3499a.f3269x = style.f3269x;
            } else {
                SVG.Style style4 = hVar.f3499a;
                style4.f3269x = Integer.valueOf(style4.f3269x.intValue() + 100);
            }
        }
        if (a0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
            hVar.f3499a.f3271y = style.f3271y;
        }
        if (a0(style, 106496L)) {
            if (hVar.f3499a.f3266v != null && (svg = this.f3461e) != null) {
                svg.f();
                for (String str : hVar.f3499a.f3266v) {
                    SVG.Style style5 = hVar.f3499a;
                    typefaceX = x(str, style5.f3269x, style5.f3271y);
                    if (typefaceX != null) {
                        break;
                    }
                }
            }
            if (typefaceX == null) {
                SVG.Style style6 = hVar.f3499a;
                typefaceX = x("sans-serif", style6.f3269x, style6.f3271y);
            }
            hVar.f3502d.setTypeface(typefaceX);
            hVar.f3503e.setTypeface(typefaceX);
        }
        if (a0(style, PlaybackStateCompat.ACTION_PREPARE_FROM_URI)) {
            hVar.f3499a.f3273z = style.f3273z;
            Paint paint = hVar.f3502d;
            SVG.Style.TextDecoration textDecoration = style.f3273z;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.LineThrough;
            paint.setStrikeThruText(textDecoration == textDecoration2);
            Paint paint2 = hVar.f3502d;
            SVG.Style.TextDecoration textDecoration3 = style.f3273z;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.Underline;
            paint2.setUnderlineText(textDecoration3 == textDecoration4);
            hVar.f3503e.setStrikeThruText(style.f3273z == textDecoration2);
            hVar.f3503e.setUnderlineText(style.f3273z == textDecoration4);
        }
        if (a0(style, 68719476736L)) {
            hVar.f3499a.A = style.A;
        }
        if (a0(style, PlaybackStateCompat.ACTION_SET_REPEAT_MODE)) {
            hVar.f3499a.B = style.B;
        }
        if (a0(style, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED)) {
            hVar.f3499a.H = style.H;
        }
        if (a0(style, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE)) {
            hVar.f3499a.L = style.L;
        }
        if (a0(style, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED)) {
            hVar.f3499a.M = style.M;
        }
        if (a0(style, 8388608L)) {
            hVar.f3499a.P = style.P;
        }
        if (a0(style, 16777216L)) {
            hVar.f3499a.Q = style.Q;
        }
        if (a0(style, 33554432L)) {
            hVar.f3499a.W = style.W;
        }
        if (a0(style, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
            hVar.f3499a.I = style.I;
        }
        if (a0(style, 268435456L)) {
            hVar.f3499a.Z = style.Z;
        }
        if (a0(style, 536870912L)) {
            hVar.f3499a.f3261p0 = style.f3261p0;
        }
        if (a0(style, 1073741824L)) {
            hVar.f3499a.f3250b1 = style.f3250b1;
        }
        if (a0(style, 67108864L)) {
            hVar.f3499a.X = style.X;
        }
        if (a0(style, 134217728L)) {
            hVar.f3499a.Y = style.Y;
        }
        if (a0(style, 8589934592L)) {
            hVar.f3499a.f3267v1 = style.f3267v1;
        }
        if (a0(style, 17179869184L)) {
            hVar.f3499a.f3270x1 = style.f3270x1;
        }
    }

    private void W0(h hVar, SVG.j0 j0Var) {
        hVar.f3499a.e(j0Var.f3350b == null);
        SVG.Style style = j0Var.f3340e;
        if (style != null) {
            V0(hVar, style);
        }
        if (this.f3461e.l()) {
            for (CSSParser.d dVar : this.f3461e.c()) {
                if (CSSParser.m(dVar.f3219a, j0Var)) {
                    V0(hVar, dVar.f3220b);
                }
            }
        }
        SVG.Style style2 = j0Var.f3341f;
        if (style2 != null) {
            V0(hVar, style2);
        }
    }

    private void X0() {
        int iZ;
        SVG.Style style = this.f3462f.f3499a;
        SVG.m0 m0Var = style.f3267v1;
        if (m0Var instanceof SVG.f) {
            iZ = ((SVG.f) m0Var).f3315a;
        } else if (!(m0Var instanceof SVG.g)) {
            return;
        } else {
            iZ = style.f3265s.f3315a;
        }
        Float f11 = style.f3270x1;
        if (f11 != null) {
            iZ |= z(f11.floatValue()) << 24;
        }
        this.f3457a.drawColor(iZ);
    }

    private Path.FillType Y() {
        SVG.Style.FillRule fillRule = this.f3462f.f3499a.f3251c;
        return fillRule == null ? Path.FillType.WINDING : a.f3471d[fillRule.ordinal()] != 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f3462f.f3499a.W;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private static synchronized void Z() {
        HashSet<String> hashSet = new HashSet<>();
        f3456l = hashSet;
        hashSet.add("Structure");
        f3456l.add("BasicStructure");
        f3456l.add("ConditionalProcessing");
        f3456l.add(NotificationCategories.IMAGE);
        f3456l.add("Style");
        f3456l.add("ViewportAttribute");
        f3456l.add("Shape");
        f3456l.add("BasicText");
        f3456l.add("PaintAttribute");
        f3456l.add("BasicPaintAttribute");
        f3456l.add("OpacityAttribute");
        f3456l.add("BasicGraphicsAttribute");
        f3456l.add("Marker");
        f3456l.add("Gradient");
        f3456l.add("Pattern");
        f3456l.add("Clip");
        f3456l.add("BasicClip");
        f3456l.add("Mask");
        f3456l.add("View");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private boolean a0(SVG.Style style, long j11) {
        return (style.f3248a & j11) != 0;
    }

    private void b0(boolean z11, SVG.b bVar, SVG.k0 k0Var) {
        float fG;
        float f11;
        float f12;
        float f13;
        String str = k0Var.f3337l;
        if (str != null) {
            L(k0Var, str);
        }
        Boolean bool = k0Var.f3334i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        h hVar = this.f3462f;
        Paint paint = z11 ? hVar.f3502d : hVar.f3503e;
        if (z12) {
            SVG.b bVarW = W();
            SVG.o oVar = k0Var.f3344m;
            float fH = oVar != null ? oVar.h(this) : 0.0f;
            SVG.o oVar2 = k0Var.f3345n;
            float fJ = oVar2 != null ? oVar2.j(this) : 0.0f;
            SVG.o oVar3 = k0Var.f3346o;
            float fH2 = oVar3 != null ? oVar3.h(this) : bVarW.f3293c;
            SVG.o oVar4 = k0Var.f3347p;
            fG = oVar4 != null ? oVar4.j(this) : 0.0f;
            f13 = fH2;
            f11 = fH;
            f12 = fJ;
        } else {
            SVG.o oVar5 = k0Var.f3344m;
            float fG2 = oVar5 != null ? oVar5.g(this, 1.0f) : 0.0f;
            SVG.o oVar6 = k0Var.f3345n;
            float fG3 = oVar6 != null ? oVar6.g(this, 1.0f) : 0.0f;
            SVG.o oVar7 = k0Var.f3346o;
            float fG4 = oVar7 != null ? oVar7.g(this, 1.0f) : 1.0f;
            SVG.o oVar8 = k0Var.f3347p;
            fG = oVar8 != null ? oVar8.g(this, 1.0f) : 0.0f;
            f11 = fG2;
            f12 = fG3;
            f13 = fG4;
        }
        S0();
        this.f3462f = Q(k0Var);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(bVar.f3291a, bVar.f3292b);
            matrix.preScale(bVar.f3293c, bVar.f3294d);
        }
        Matrix matrix2 = k0Var.f3335j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = k0Var.f3333h.size();
        if (size == 0) {
            R0();
            if (z11) {
                this.f3462f.f3500b = false;
                return;
            } else {
                this.f3462f.f3501c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<SVG.l0> it = k0Var.f3333h.iterator();
        float fFloatValue = -1.0f;
        while (it.hasNext()) {
            SVG.c0 c0Var = (SVG.c0) it.next();
            if (i11 == 0 || c0Var.f3304h.floatValue() >= fFloatValue) {
                fArr[i11] = c0Var.f3304h.floatValue();
                fFloatValue = c0Var.f3304h.floatValue();
            } else {
                fArr[i11] = fFloatValue;
            }
            S0();
            W0(this.f3462f, c0Var);
            SVG.Style style = this.f3462f.f3499a;
            SVG.f fVar = (SVG.f) style.X;
            if (fVar == null) {
                fVar = SVG.f.f3314b;
            }
            iArr[i11] = (z(style.Y.floatValue()) << 24) | fVar.f3315a;
            i11++;
            R0();
        }
        if ((f11 == f13 && f12 == fG) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = k0Var.f3336k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        R0();
        LinearGradient linearGradient = new LinearGradient(f11, f12, f13, fG, iArr, fArr, tileMode);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
    }

    private Path c0(SVG.d dVar) {
        SVG.o oVar = dVar.f3305o;
        float fH = oVar != null ? oVar.h(this) : 0.0f;
        SVG.o oVar2 = dVar.f3306p;
        float fJ = oVar2 != null ? oVar2.j(this) : 0.0f;
        float f11 = dVar.f3307q.f(this);
        float f12 = fH - f11;
        float f13 = fJ - f11;
        float f14 = fH + f11;
        float f15 = fJ + f11;
        if (dVar.f3332h == null) {
            float f16 = 2.0f * f11;
            dVar.f3332h = new SVG.b(f12, f13, f16, f16);
        }
        float f17 = 0.5522848f * f11;
        Path path = new Path();
        path.moveTo(fH, f13);
        float f18 = fH + f17;
        float f19 = fJ - f17;
        path.cubicTo(f18, f13, f14, f19, f14, fJ);
        float f21 = fJ + f17;
        path.cubicTo(f14, f21, f18, f15, fH, f15);
        float f22 = fH - f17;
        path.cubicTo(f22, f15, f12, f21, f12, fJ);
        path.cubicTo(f12, f19, f22, f13, fH, f13);
        path.close();
        return path;
    }

    private Path d0(SVG.i iVar) {
        SVG.o oVar = iVar.f3328o;
        float fH = oVar != null ? oVar.h(this) : 0.0f;
        SVG.o oVar2 = iVar.f3329p;
        float fJ = oVar2 != null ? oVar2.j(this) : 0.0f;
        float fH2 = iVar.f3330q.h(this);
        float fJ2 = iVar.f3331r.j(this);
        float f11 = fH - fH2;
        float f12 = fJ - fJ2;
        float f13 = fH + fH2;
        float f14 = fJ + fJ2;
        if (iVar.f3332h == null) {
            iVar.f3332h = new SVG.b(f11, f12, fH2 * 2.0f, 2.0f * fJ2);
        }
        float f15 = fH2 * 0.5522848f;
        float f16 = 0.5522848f * fJ2;
        Path path = new Path();
        path.moveTo(fH, f12);
        float f17 = fH + f15;
        float f18 = fJ - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fJ);
        float f19 = f16 + fJ;
        path.cubicTo(f13, f19, f17, f14, fH, f14);
        float f21 = fH - f15;
        path.cubicTo(f21, f14, f11, f19, f11, fJ);
        path.cubicTo(f11, f18, f21, f12, fH, f12);
        path.close();
        return path;
    }

    private Path e0(SVG.p pVar) {
        SVG.o oVar = pVar.f3365o;
        float fH = oVar == null ? 0.0f : oVar.h(this);
        SVG.o oVar2 = pVar.f3366p;
        float fJ = oVar2 == null ? 0.0f : oVar2.j(this);
        SVG.o oVar3 = pVar.f3367q;
        float fH2 = oVar3 == null ? 0.0f : oVar3.h(this);
        SVG.o oVar4 = pVar.f3368r;
        float fJ2 = oVar4 != null ? oVar4.j(this) : 0.0f;
        if (pVar.f3332h == null) {
            pVar.f3332h = new SVG.b(Math.min(fH, fJ), Math.min(fJ, fJ2), Math.abs(fH2 - fH), Math.abs(fJ2 - fJ));
        }
        Path path = new Path();
        path.moveTo(fH, fJ);
        path.lineTo(fH2, fJ2);
        return path;
    }

    private Path f0(SVG.y yVar) {
        Path path = new Path();
        float[] fArr = yVar.f3403o;
        path.moveTo(fArr[0], fArr[1]);
        int i11 = 2;
        while (true) {
            float[] fArr2 = yVar.f3403o;
            if (i11 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i11], fArr2[i11 + 1]);
            i11 += 2;
        }
        if (yVar instanceof SVG.z) {
            path.close();
        }
        if (yVar.f3332h == null) {
            yVar.f3332h = q(path);
        }
        path.setFillType(T());
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Path g0(com.caverock.androidsvg.SVG.a0 r24) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.b.g0(com.caverock.androidsvg.SVG$a0):android.graphics.Path");
    }

    private void h(SVG.k kVar, Path path, Matrix matrix) {
        Path pathF0;
        W0(this.f3462f, kVar);
        if (E() && Y0()) {
            Matrix matrix2 = kVar.f3343n;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            if (kVar instanceof SVG.a0) {
                pathF0 = g0((SVG.a0) kVar);
            } else if (kVar instanceof SVG.d) {
                pathF0 = c0((SVG.d) kVar);
            } else if (kVar instanceof SVG.i) {
                pathF0 = d0((SVG.i) kVar);
            } else if (!(kVar instanceof SVG.y)) {
                return;
            } else {
                pathF0 = f0((SVG.y) kVar);
            }
            t(kVar);
            path.setFillType(pathF0.getFillType());
            path.addPath(pathF0, matrix);
        }
    }

    private void h0(boolean z11, SVG.b bVar, SVG.o0 o0Var) {
        float f11;
        float fG;
        float f12;
        String str = o0Var.f3337l;
        if (str != null) {
            L(o0Var, str);
        }
        Boolean bool = o0Var.f3334i;
        int i11 = 0;
        boolean z12 = bool != null && bool.booleanValue();
        h hVar = this.f3462f;
        Paint paint = z11 ? hVar.f3502d : hVar.f3503e;
        if (z12) {
            SVG.o oVar = new SVG.o(50.0f, SVG.Unit.percent);
            SVG.o oVar2 = o0Var.f3360m;
            float fH = oVar2 != null ? oVar2.h(this) : oVar.h(this);
            SVG.o oVar3 = o0Var.f3361n;
            float fJ = oVar3 != null ? oVar3.j(this) : oVar.j(this);
            SVG.o oVar4 = o0Var.f3362o;
            fG = oVar4 != null ? oVar4.f(this) : oVar.f(this);
            f11 = fH;
            f12 = fJ;
        } else {
            SVG.o oVar5 = o0Var.f3360m;
            float fG2 = oVar5 != null ? oVar5.g(this, 1.0f) : 0.5f;
            SVG.o oVar6 = o0Var.f3361n;
            float fG3 = oVar6 != null ? oVar6.g(this, 1.0f) : 0.5f;
            SVG.o oVar7 = o0Var.f3362o;
            f11 = fG2;
            fG = oVar7 != null ? oVar7.g(this, 1.0f) : 0.5f;
            f12 = fG3;
        }
        S0();
        this.f3462f = Q(o0Var);
        Matrix matrix = new Matrix();
        if (!z12) {
            matrix.preTranslate(bVar.f3291a, bVar.f3292b);
            matrix.preScale(bVar.f3293c, bVar.f3294d);
        }
        Matrix matrix2 = o0Var.f3335j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = o0Var.f3333h.size();
        if (size == 0) {
            R0();
            if (z11) {
                this.f3462f.f3500b = false;
                return;
            } else {
                this.f3462f.f3501c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<SVG.l0> it = o0Var.f3333h.iterator();
        float fFloatValue = -1.0f;
        while (it.hasNext()) {
            SVG.c0 c0Var = (SVG.c0) it.next();
            if (i11 == 0 || c0Var.f3304h.floatValue() >= fFloatValue) {
                fArr[i11] = c0Var.f3304h.floatValue();
                fFloatValue = c0Var.f3304h.floatValue();
            } else {
                fArr[i11] = fFloatValue;
            }
            S0();
            W0(this.f3462f, c0Var);
            SVG.Style style = this.f3462f.f3499a;
            SVG.f fVar = (SVG.f) style.X;
            if (fVar == null) {
                fVar = SVG.f.f3314b;
            }
            iArr[i11] = (z(style.Y.floatValue()) << 24) | fVar.f3315a;
            i11++;
            R0();
        }
        if (fG == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread = o0Var.f3336k;
        if (gradientSpread != null) {
            if (gradientSpread == SVG.GradientSpread.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (gradientSpread == SVG.GradientSpread.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        R0();
        RadialGradient radialGradient = new RadialGradient(f11, f12, fG, iArr, fArr, tileMode);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
    }

    private void i(SVG.u uVar, Path path, Matrix matrix) {
        W0(this.f3462f, uVar);
        if (E() && Y0()) {
            Matrix matrix2 = uVar.f3343n;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            Path pathF = new d(uVar.f3387o).f();
            if (uVar.f3332h == null) {
                uVar.f3332h = q(pathF);
            }
            t(uVar);
            path.setFillType(T());
            path.addPath(pathF, matrix);
        }
    }

    private void i0() {
        this.f3464h.pop();
        this.f3465i.pop();
    }

    private void j(SVG.l0 l0Var, boolean z11, Path path, Matrix matrix) {
        if (E()) {
            B();
            if (l0Var instanceof SVG.b1) {
                if (z11) {
                    l((SVG.b1) l0Var, path, matrix);
                } else {
                    J("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
            } else if (l0Var instanceof SVG.u) {
                i((SVG.u) l0Var, path, matrix);
            } else if (l0Var instanceof SVG.u0) {
                k((SVG.u0) l0Var, path, matrix);
            } else if (l0Var instanceof SVG.k) {
                h((SVG.k) l0Var, path, matrix);
            } else {
                J("Invalid %s element found in clipPath definition", l0Var.getClass().getSimpleName());
            }
            A();
        }
    }

    private void j0(SVG.h0 h0Var) {
        this.f3464h.push(h0Var);
        this.f3465i.push(this.f3457a.getMatrix());
    }

    private void k(SVG.u0 u0Var, Path path, Matrix matrix) {
        W0(this.f3462f, u0Var);
        if (E()) {
            Matrix matrix2 = u0Var.f3389s;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            List<SVG.o> list = u0Var.f3404o;
            float fJ = 0.0f;
            float fH = (list == null || list.size() == 0) ? 0.0f : u0Var.f3404o.get(0).h(this);
            List<SVG.o> list2 = u0Var.f3405p;
            float fJ2 = (list2 == null || list2.size() == 0) ? 0.0f : u0Var.f3405p.get(0).j(this);
            List<SVG.o> list3 = u0Var.f3406q;
            float fH2 = (list3 == null || list3.size() == 0) ? 0.0f : u0Var.f3406q.get(0).h(this);
            List<SVG.o> list4 = u0Var.f3407r;
            if (list4 != null && list4.size() != 0) {
                fJ = u0Var.f3407r.get(0).j(this);
            }
            if (this.f3462f.f3499a.B != SVG.Style.TextAnchor.Start) {
                float fR = r(u0Var);
                if (this.f3462f.f3499a.B == SVG.Style.TextAnchor.Middle) {
                    fR /= 2.0f;
                }
                fH -= fR;
            }
            if (u0Var.f3332h == null) {
                i iVar = new i(fH, fJ2);
                I(u0Var, iVar);
                RectF rectF = iVar.f3511d;
                u0Var.f3332h = new SVG.b(rectF.left, rectF.top, rectF.width(), iVar.f3511d.height());
            }
            t(u0Var);
            Path path2 = new Path();
            I(u0Var, new g(fH + fH2, fJ2 + fJ, path2));
            path.setFillType(T());
            path.addPath(path2, matrix);
        }
    }

    private void k0(SVG.i0 i0Var) {
        h hVar = this.f3462f;
        String str = hVar.f3499a.f3250b1;
        if (str != null && hVar.f3507k) {
            SVG.l0 l0VarO = this.f3461e.o(str);
            H();
            J0((SVG.r) l0VarO, i0Var);
            Bitmap bitmapL0 = l0();
            Canvas canvasPop = this.f3466j.pop();
            this.f3457a = canvasPop;
            canvasPop.save();
            this.f3457a.setMatrix(new Matrix());
            this.f3457a.drawBitmap(bitmapL0, 0.0f, 0.0f, this.f3462f.f3502d);
            bitmapL0.recycle();
            this.f3457a.restore();
        }
        R0();
    }

    private void l(SVG.b1 b1Var, Path path, Matrix matrix) {
        W0(this.f3462f, b1Var);
        if (E() && Y0()) {
            Matrix matrix2 = b1Var.f3348o;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            SVG.l0 l0VarO = b1Var.f3349a.o(b1Var.f3295p);
            if (l0VarO == null) {
                J("Use reference '%s' not found", b1Var.f3295p);
            } else {
                t(b1Var);
                j(l0VarO, false, path, matrix);
            }
        }
    }

    private Bitmap l0() {
        Bitmap bitmapPop = this.f3467k.pop();
        Bitmap bitmapPop2 = this.f3467k.pop();
        int width = bitmapPop.getWidth();
        int height = bitmapPop.getHeight();
        int[] iArr = new int[width];
        int[] iArr2 = new int[width];
        int i11 = 0;
        while (i11 < height) {
            bitmapPop.getPixels(iArr, 0, width, 0, i11, width, 1);
            int i12 = i11;
            bitmapPop2.getPixels(iArr2, 0, width, 0, i11, width, 1);
            for (int i13 = 0; i13 < width; i13++) {
                int i14 = iArr[i13];
                int i15 = i14 & 255;
                int i16 = (i14 >> 8) & 255;
                int i17 = (i14 >> 16) & 255;
                int i18 = (i14 >> 24) & 255;
                if (i18 == 0) {
                    iArr2[i13] = 0;
                } else {
                    int i19 = ((((i17 * 6963) + (i16 * 23442)) + (i15 * 2362)) * i18) / 8355840;
                    int i21 = iArr2[i13];
                    iArr2[i13] = (i21 & 16777215) | (((((i21 >> 24) & 255) * i19) / 255) << 24);
                }
            }
            bitmapPop2.setPixels(iArr2, 0, width, 0, i12, width, 1);
            i11 = i12 + 1;
        }
        bitmapPop.recycle();
        return bitmapPop2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(float f11, float f12, float f13, float f14, float f15, boolean z11, boolean z12, float f16, float f17, SVG.w wVar) {
        float f18;
        SVG.w wVar2;
        double d11;
        if (f11 == f16 && f12 == f17) {
            return;
        }
        if (f13 == 0.0f) {
            f18 = f16;
            wVar2 = wVar;
        } else {
            if (f14 != 0.0f) {
                float fAbs = Math.abs(f13);
                float fAbs2 = Math.abs(f14);
                double radians = (float) Math.toRadians(((double) f15) % 360.0d);
                double dCos = Math.cos(radians);
                double dSin = Math.sin(radians);
                double d12 = ((double) (f11 - f16)) / 2.0d;
                double d13 = ((double) (f12 - f17)) / 2.0d;
                double d14 = (dCos * d12) + (dSin * d13);
                double d15 = ((-dSin) * d12) + (d13 * dCos);
                double d16 = fAbs * fAbs;
                double d17 = fAbs2 * fAbs2;
                double d18 = d14 * d14;
                double d19 = d15 * d15;
                double d21 = (d18 / d16) + (d19 / d17);
                if (d21 > 1.0d) {
                    fAbs *= (float) Math.sqrt(d21);
                    fAbs2 *= (float) Math.sqrt(d21);
                    d16 = fAbs * fAbs;
                    d17 = fAbs2 * fAbs2;
                }
                double d22 = z11 == z12 ? -1.0d : 1.0d;
                double d23 = d16 * d17;
                double d24 = d16 * d19;
                double d25 = d17 * d18;
                double d26 = ((d23 - d24) - d25) / (d24 + d25);
                if (d26 < 0.0d) {
                    d26 = 0.0d;
                }
                double dSqrt = d22 * Math.sqrt(d26);
                double d27 = fAbs;
                double d28 = fAbs2;
                double d29 = ((d27 * d15) / d28) * dSqrt;
                float f19 = fAbs;
                float f21 = fAbs2;
                double d31 = dSqrt * (-((d28 * d14) / d27));
                double d32 = (((double) (f11 + f16)) / 2.0d) + ((dCos * d29) - (dSin * d31));
                double d33 = (((double) (f12 + f17)) / 2.0d) + (dSin * d29) + (dCos * d31);
                double d34 = (d14 - d29) / d27;
                double d35 = (d15 - d31) / d28;
                double d36 = ((-d14) - d29) / d27;
                double d37 = ((-d15) - d31) / d28;
                double d38 = (d34 * d34) + (d35 * d35);
                double degrees = Math.toDegrees((d35 < 0.0d ? -1.0d : 1.0d) * Math.acos(d34 / Math.sqrt(d38)));
                double degrees2 = Math.toDegrees(((d34 * d37) - (d35 * d36) < 0.0d ? -1.0d : 1.0d) * Math.acos(((d34 * d36) + (d35 * d37)) / Math.sqrt(d38 * ((d36 * d36) + (d37 * d37)))));
                if (z12 || degrees2 <= 0.0d) {
                    d11 = 360.0d;
                    if (z12 && degrees2 < 0.0d) {
                        degrees2 += 360.0d;
                    }
                } else {
                    d11 = 360.0d;
                    degrees2 -= 360.0d;
                }
                float[] fArrN = n(degrees % d11, degrees2 % d11);
                Matrix matrix = new Matrix();
                matrix.postScale(f19, f21);
                matrix.postRotate(f15);
                matrix.postTranslate((float) d32, (float) d33);
                matrix.mapPoints(fArrN);
                if (fArrN.length == 0) {
                    Log.d("SVGAndroidRenderer", "Failed to render");
                    return;
                }
                fArrN[fArrN.length - 2] = f16;
                fArrN[fArrN.length - 1] = f17;
                for (int i11 = 0; i11 < fArrN.length; i11 += 6) {
                    wVar.d(fArrN[i11], fArrN[i11 + 1], fArrN[i11 + 2], fArrN[i11 + 3], fArrN[i11 + 4], fArrN[i11 + 5]);
                }
                return;
            }
            wVar2 = wVar;
            f18 = f16;
        }
        wVar2.b(f18, f17);
    }

    private void m0(SVG.l0 l0Var, j jVar) {
        float f11;
        float fJ;
        float fH;
        if (jVar.a((SVG.w0) l0Var)) {
            if (l0Var instanceof SVG.x0) {
                S0();
                L0((SVG.x0) l0Var);
                R0();
                return;
            }
            if (!(l0Var instanceof SVG.t0)) {
                if (l0Var instanceof SVG.s0) {
                    S0();
                    SVG.s0 s0Var = (SVG.s0) l0Var;
                    W0(this.f3462f, s0Var);
                    if (E()) {
                        v((SVG.i0) s0Var.d());
                        SVG.l0 l0VarO = l0Var.f3349a.o(s0Var.f3382o);
                        if (l0VarO == null || !(l0VarO instanceof SVG.w0)) {
                            J("Tref reference '%s' not found", s0Var.f3382o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            K((SVG.w0) l0VarO, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                    R0();
                    return;
                }
                return;
            }
            C("TSpan render", new Object[0]);
            S0();
            SVG.t0 t0Var = (SVG.t0) l0Var;
            W0(this.f3462f, t0Var);
            if (E()) {
                boolean z11 = jVar instanceof f;
                float fJ2 = 0.0f;
                if (z11) {
                    List<SVG.o> list = t0Var.f3404o;
                    float fH2 = (list == null || list.size() == 0) ? ((f) jVar).f3492b : t0Var.f3404o.get(0).h(this);
                    List<SVG.o> list2 = t0Var.f3405p;
                    fJ = (list2 == null || list2.size() == 0) ? ((f) jVar).f3493c : t0Var.f3405p.get(0).j(this);
                    List<SVG.o> list3 = t0Var.f3406q;
                    fH = (list3 == null || list3.size() == 0) ? 0.0f : t0Var.f3406q.get(0).h(this);
                    List<SVG.o> list4 = t0Var.f3407r;
                    if (list4 != null && list4.size() != 0) {
                        fJ2 = t0Var.f3407r.get(0).j(this);
                    }
                    f11 = fJ2;
                    fJ2 = fH2;
                } else {
                    f11 = 0.0f;
                    fJ = 0.0f;
                    fH = 0.0f;
                }
                v((SVG.i0) t0Var.d());
                if (z11) {
                    f fVar = (f) jVar;
                    fVar.f3492b = fJ2 + fH;
                    fVar.f3493c = fJ + f11;
                }
                boolean zN0 = n0();
                I(t0Var, jVar);
                if (zN0) {
                    k0(t0Var);
                }
            }
            R0();
        }
    }

    private static float[] n(double d11, double d12) {
        int iCeil = (int) Math.ceil(Math.abs(d12) / 90.0d);
        double radians = Math.toRadians(d11);
        float radians2 = (float) (Math.toRadians(d12) / ((double) iCeil));
        double d13 = radians2;
        double d14 = d13 / 2.0d;
        double dSin = (Math.sin(d14) * 1.3333333333333333d) / (Math.cos(d14) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iCeil) {
            double d15 = ((double) (i11 * radians2)) + radians;
            double dCos = Math.cos(d15);
            double dSin2 = Math.sin(d15);
            int i13 = i12 + 1;
            int i14 = iCeil;
            double d16 = radians;
            fArr[i12] = (float) (dCos - (dSin * dSin2));
            int i15 = i13 + 1;
            fArr[i13] = (float) (dSin2 + (dCos * dSin));
            double d17 = d15 + d13;
            double dCos2 = Math.cos(d17);
            double dSin3 = Math.sin(d17);
            int i16 = i15 + 1;
            fArr[i15] = (float) ((dSin * dSin3) + dCos2);
            int i17 = i16 + 1;
            fArr[i16] = (float) (dSin3 - (dSin * dCos2));
            int i18 = i17 + 1;
            fArr[i17] = (float) dCos2;
            fArr[i18] = (float) dSin3;
            i11++;
            radians = d16;
            i12 = i18 + 1;
            iCeil = i14;
        }
        return fArr;
    }

    private boolean n0() {
        if (!M0()) {
            return false;
        }
        this.f3457a.saveLayerAlpha(null, z(this.f3462f.f3499a.f3264r.floatValue()), 31);
        this.f3463g.push(this.f3462f);
        h hVar = (h) this.f3462f.clone();
        this.f3462f = hVar;
        String str = hVar.f3499a.f3250b1;
        if (str != null && hVar.f3507k) {
            SVG.l0 l0VarO = this.f3461e.o(str);
            if (l0VarO == null || !(l0VarO instanceof SVG.r)) {
                J("Mask reference '%s' not found", this.f3462f.f3499a.f3250b1);
                this.f3462f.f3499a.f3250b1 = null;
            } else {
                this.f3466j.push(this.f3457a);
                H();
            }
        }
        return true;
    }

    private List<c> o(SVG.p pVar) {
        SVG.o oVar = pVar.f3365o;
        float fH = oVar != null ? oVar.h(this) : 0.0f;
        SVG.o oVar2 = pVar.f3366p;
        float fJ = oVar2 != null ? oVar2.j(this) : 0.0f;
        SVG.o oVar3 = pVar.f3367q;
        float fH2 = oVar3 != null ? oVar3.h(this) : 0.0f;
        SVG.o oVar4 = pVar.f3368r;
        float fJ2 = oVar4 != null ? oVar4.j(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f11 = fH2 - fH;
        float f12 = fJ2 - fJ;
        arrayList.add(new c(fH, fJ, f11, f12));
        arrayList.add(new c(fH2, fJ2, f11, f12));
        return arrayList;
    }

    private void o0(SVG.d dVar) {
        C("Circle render", new Object[0]);
        SVG.o oVar = dVar.f3307q;
        if (oVar == null || oVar.m()) {
            return;
        }
        W0(this.f3462f, dVar);
        if (E() && Y0()) {
            Matrix matrix = dVar.f3343n;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            Path pathC0 = c0(dVar);
            U0(dVar);
            v(dVar);
            t(dVar);
            boolean zN0 = n0();
            if (this.f3462f.f3500b) {
                F(dVar, pathC0);
            }
            if (this.f3462f.f3501c) {
                G(pathC0);
            }
            if (zN0) {
                k0(dVar);
            }
        }
    }

    private List<c> p(SVG.y yVar) {
        int length = yVar.f3403o.length;
        int i11 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = yVar.f3403o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (i11 < length) {
            float[] fArr2 = yVar.f3403o;
            float f13 = fArr2[i11];
            float f14 = fArr2[i11 + 1];
            cVar.a(f13, f14);
            arrayList.add(cVar);
            i11 += 2;
            cVar = new c(f13, f14, f13 - cVar.f3481a, f14 - cVar.f3482b);
            f12 = f14;
            f11 = f13;
        }
        if (yVar instanceof SVG.z) {
            float[] fArr3 = yVar.f3403o;
            float f15 = fArr3[0];
            if (f11 != f15) {
                float f16 = fArr3[1];
                if (f12 != f16) {
                    cVar.a(f15, f16);
                    arrayList.add(cVar);
                    c cVar2 = new c(f15, f16, f15 - cVar.f3481a, f16 - cVar.f3482b);
                    cVar2.b((c) arrayList.get(0));
                    arrayList.add(cVar2);
                    arrayList.set(0, cVar2);
                }
            }
        } else {
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void p0(SVG.i iVar) {
        C("Ellipse render", new Object[0]);
        SVG.o oVar = iVar.f3330q;
        if (oVar == null || iVar.f3331r == null || oVar.m() || iVar.f3331r.m()) {
            return;
        }
        W0(this.f3462f, iVar);
        if (E() && Y0()) {
            Matrix matrix = iVar.f3343n;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            Path pathD0 = d0(iVar);
            U0(iVar);
            v(iVar);
            t(iVar);
            boolean zN0 = n0();
            if (this.f3462f.f3500b) {
                F(iVar, pathD0);
            }
            if (this.f3462f.f3501c) {
                G(pathD0);
            }
            if (zN0) {
                k0(iVar);
            }
        }
    }

    private SVG.b q(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private void q0(SVG.l lVar) {
        C("Group render", new Object[0]);
        W0(this.f3462f, lVar);
        if (E()) {
            Matrix matrix = lVar.f3348o;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            t(lVar);
            boolean zN0 = n0();
            F0(lVar, true);
            if (zN0) {
                k0(lVar);
            }
            U0(lVar);
        }
    }

    private float r(SVG.w0 w0Var) {
        k kVar = new k(this, null);
        I(w0Var, kVar);
        return kVar.f3514b;
    }

    private void r0(SVG.n nVar) {
        SVG.o oVar;
        String str;
        C("Image render", new Object[0]);
        SVG.o oVar2 = nVar.f3354s;
        if (oVar2 == null || oVar2.m() || (oVar = nVar.f3355t) == null || oVar.m() || (str = nVar.f3351p) == null) {
            return;
        }
        PreserveAspectRatio preserveAspectRatio = nVar.f3357o;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = PreserveAspectRatio.f3233e;
        }
        Bitmap bitmapW = w(str);
        if (bitmapW == null) {
            this.f3461e.f();
            return;
        }
        W0(this.f3462f, nVar);
        if (E() && Y0()) {
            Matrix matrix = nVar.f3356u;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            SVG.o oVar3 = nVar.f3352q;
            float fH = oVar3 != null ? oVar3.h(this) : 0.0f;
            SVG.o oVar4 = nVar.f3353r;
            this.f3462f.f3504f = new SVG.b(fH, oVar4 != null ? oVar4.j(this) : 0.0f, nVar.f3354s.h(this), nVar.f3355t.h(this));
            if (!this.f3462f.f3499a.H.booleanValue()) {
                SVG.b bVar = this.f3462f.f3504f;
                O0(bVar.f3291a, bVar.f3292b, bVar.f3293c, bVar.f3294d);
            }
            SVG.b bVar2 = new SVG.b(0.0f, 0.0f, bitmapW.getWidth(), bitmapW.getHeight());
            nVar.f3332h = bVar2;
            this.f3457a.concat(s(this.f3462f.f3504f, bVar2, preserveAspectRatio));
            U0(nVar);
            t(nVar);
            boolean zN0 = n0();
            X0();
            this.f3457a.drawBitmap(bitmapW, 0.0f, 0.0f, new Paint());
            if (zN0) {
                k0(nVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        if (r12 != 8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Matrix s(com.caverock.androidsvg.SVG.b r10, com.caverock.androidsvg.SVG.b r11, com.caverock.androidsvg.PreserveAspectRatio r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9b
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r12.a()
            if (r1 != 0) goto Lf
            goto L9b
        Lf:
            float r1 = r10.f3293c
            float r2 = r11.f3293c
            float r1 = r1 / r2
            float r2 = r10.f3294d
            float r3 = r11.f3294d
            float r2 = r2 / r3
            float r3 = r11.f3291a
            float r3 = -r3
            float r4 = r11.f3292b
            float r4 = -r4
            com.caverock.androidsvg.PreserveAspectRatio r5 = com.caverock.androidsvg.PreserveAspectRatio.f3232d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f3291a
            float r10 = r10.f3292b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r5 = r12.b()
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio.Scale.Slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f3293c
            float r2 = r2 / r1
            float r5 = r10.f3294d
            float r5 = r5 / r1
            int[] r6 = com.caverock.androidsvg.b.a.f3468a
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L62;
                case 2: goto L62;
                case 3: goto L62;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L67
        L5e:
            float r7 = r11.f3293c
            float r7 = r7 - r2
            goto L66
        L62:
            float r7 = r11.f3293c
            float r7 = r7 - r2
            float r7 = r7 / r8
        L66:
            float r3 = r3 - r7
        L67:
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L89
            r2 = 3
            if (r12 == r2) goto L85
            r2 = 5
            if (r12 == r2) goto L89
            r2 = 6
            if (r12 == r2) goto L85
            r2 = 7
            if (r12 == r2) goto L89
            r2 = 8
            if (r12 == r2) goto L85
            goto L8e
        L85:
            float r11 = r11.f3294d
            float r11 = r11 - r5
            goto L8d
        L89:
            float r11 = r11.f3294d
            float r11 = r11 - r5
            float r11 = r11 / r8
        L8d:
            float r4 = r4 - r11
        L8e:
            float r11 = r10.f3291a
            float r10 = r10.f3292b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.b.s(com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.SVG$b, com.caverock.androidsvg.PreserveAspectRatio):android.graphics.Matrix");
    }

    private void s0(SVG.p pVar) {
        C("Line render", new Object[0]);
        W0(this.f3462f, pVar);
        if (E() && Y0() && this.f3462f.f3501c) {
            Matrix matrix = pVar.f3343n;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            Path pathE0 = e0(pVar);
            U0(pVar);
            v(pVar);
            t(pVar);
            boolean zN0 = n0();
            G(pathE0);
            I0(pVar);
            if (zN0) {
                k0(pVar);
            }
        }
    }

    private void t(SVG.i0 i0Var) {
        u(i0Var, i0Var.f3332h);
    }

    private void t0(SVG.u uVar) {
        C("Path render", new Object[0]);
        if (uVar.f3387o == null) {
            return;
        }
        W0(this.f3462f, uVar);
        if (E() && Y0()) {
            h hVar = this.f3462f;
            if (hVar.f3501c || hVar.f3500b) {
                Matrix matrix = uVar.f3343n;
                if (matrix != null) {
                    this.f3457a.concat(matrix);
                }
                Path pathF = new d(uVar.f3387o).f();
                if (uVar.f3332h == null) {
                    uVar.f3332h = q(pathF);
                }
                U0(uVar);
                v(uVar);
                t(uVar);
                boolean zN0 = n0();
                if (this.f3462f.f3500b) {
                    pathF.setFillType(Y());
                    F(uVar, pathF);
                }
                if (this.f3462f.f3501c) {
                    G(pathF);
                }
                I0(uVar);
                if (zN0) {
                    k0(uVar);
                }
            }
        }
    }

    private void u(SVG.i0 i0Var, SVG.b bVar) {
        String str = this.f3462f.f3499a.Z;
        if (str == null) {
            return;
        }
        SVG.l0 l0VarO = i0Var.f3349a.o(str);
        if (l0VarO == null) {
            J("ClipPath reference '%s' not found", this.f3462f.f3499a.Z);
            return;
        }
        SVG.e eVar = (SVG.e) l0VarO;
        if (eVar.f3316i.isEmpty()) {
            this.f3457a.clipRect(0, 0, 0, 0);
            return;
        }
        Boolean bool = eVar.f3313p;
        boolean z11 = bool == null || bool.booleanValue();
        if ((i0Var instanceof SVG.l) && !z11) {
            Z0("<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)", i0Var.getClass().getSimpleName());
            return;
        }
        B();
        if (!z11) {
            Matrix matrix = new Matrix();
            matrix.preTranslate(bVar.f3291a, bVar.f3292b);
            matrix.preScale(bVar.f3293c, bVar.f3294d);
            this.f3457a.concat(matrix);
        }
        Matrix matrix2 = eVar.f3348o;
        if (matrix2 != null) {
            this.f3457a.concat(matrix2);
        }
        this.f3462f = Q(eVar);
        t(eVar);
        Path path = new Path();
        Iterator<SVG.l0> it = eVar.f3316i.iterator();
        while (it.hasNext()) {
            j(it.next(), true, path, new Matrix());
        }
        this.f3457a.clipPath(path);
        A();
    }

    private void u0(SVG.y yVar) {
        C("PolyLine render", new Object[0]);
        W0(this.f3462f, yVar);
        if (E() && Y0()) {
            h hVar = this.f3462f;
            if (hVar.f3501c || hVar.f3500b) {
                Matrix matrix = yVar.f3343n;
                if (matrix != null) {
                    this.f3457a.concat(matrix);
                }
                if (yVar.f3403o.length < 2) {
                    return;
                }
                Path pathF0 = f0(yVar);
                U0(yVar);
                v(yVar);
                t(yVar);
                boolean zN0 = n0();
                if (this.f3462f.f3500b) {
                    F(yVar, pathF0);
                }
                if (this.f3462f.f3501c) {
                    G(pathF0);
                }
                I0(yVar);
                if (zN0) {
                    k0(yVar);
                }
            }
        }
    }

    private void v(SVG.i0 i0Var) {
        SVG.m0 m0Var = this.f3462f.f3499a.f3249b;
        if (m0Var instanceof SVG.t) {
            D(true, i0Var.f3332h, (SVG.t) m0Var);
        }
        SVG.m0 m0Var2 = this.f3462f.f3499a.f3253e;
        if (m0Var2 instanceof SVG.t) {
            D(false, i0Var.f3332h, (SVG.t) m0Var2);
        }
    }

    private void v0(SVG.z zVar) {
        C("Polygon render", new Object[0]);
        W0(this.f3462f, zVar);
        if (E() && Y0()) {
            h hVar = this.f3462f;
            if (hVar.f3501c || hVar.f3500b) {
                Matrix matrix = zVar.f3343n;
                if (matrix != null) {
                    this.f3457a.concat(matrix);
                }
                if (zVar.f3403o.length < 2) {
                    return;
                }
                Path pathF0 = f0(zVar);
                U0(zVar);
                v(zVar);
                t(zVar);
                boolean zN0 = n0();
                if (this.f3462f.f3500b) {
                    F(zVar, pathF0);
                }
                if (this.f3462f.f3501c) {
                    G(pathF0);
                }
                I0(zVar);
                if (zN0) {
                    k0(zVar);
                }
            }
        }
    }

    private Bitmap w(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) == -1 || iIndexOf < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    private void w0(SVG.a0 a0Var) {
        C("Rect render", new Object[0]);
        SVG.o oVar = a0Var.f3285q;
        if (oVar == null || a0Var.f3286r == null || oVar.m() || a0Var.f3286r.m()) {
            return;
        }
        W0(this.f3462f, a0Var);
        if (E() && Y0()) {
            Matrix matrix = a0Var.f3343n;
            if (matrix != null) {
                this.f3457a.concat(matrix);
            }
            Path pathG0 = g0(a0Var);
            U0(a0Var);
            v(a0Var);
            t(a0Var);
            boolean zN0 = n0();
            if (this.f3462f.f3500b) {
                F(a0Var, pathG0);
            }
            if (this.f3462f.f3501c) {
                G(pathG0);
            }
            if (zN0) {
                k0(a0Var);
            }
        }
    }

    private Typeface x(String str, Integer num, SVG.Style.FontStyle fontStyle) {
        int i11 = 1;
        boolean z11 = fontStyle == SVG.Style.FontStyle.Italic;
        if (num.intValue() <= 500) {
            i11 = z11 ? 2 : 0;
        } else if (z11) {
            i11 = 3;
        }
        if (str.equals("serif")) {
            return Typeface.create(Typeface.SERIF, i11);
        }
        if (str.equals("sans-serif")) {
            return Typeface.create(Typeface.SANS_SERIF, i11);
        }
        if (str.equals("monospace")) {
            return Typeface.create(Typeface.MONOSPACE, i11);
        }
        if (str.equals("cursive")) {
            return Typeface.create(Typeface.SANS_SERIF, i11);
        }
        if (str.equals("fantasy")) {
            return Typeface.create(Typeface.SANS_SERIF, i11);
        }
        return null;
    }

    private void x0(SVG.d0 d0Var) {
        y0(d0Var, d0Var.f3310s, d0Var.f3311t);
    }

    private void y(SVG.l0 l0Var) {
        Boolean bool;
        if ((l0Var instanceof SVG.j0) && (bool = ((SVG.j0) l0Var).f3339d) != null) {
            this.f3462f.f3506i = bool.booleanValue();
        }
    }

    private void y0(SVG.d0 d0Var, SVG.o oVar, SVG.o oVar2) {
        z0(d0Var, oVar, oVar2, d0Var.f3369p, d0Var.f3357o);
    }

    private int z(float f11) {
        int i11 = (int) (f11 * 256.0f);
        if (i11 < 0) {
            return 0;
        }
        if (i11 > 255) {
            return 255;
        }
        return i11;
    }

    private void z0(SVG.d0 d0Var, SVG.o oVar, SVG.o oVar2, SVG.b bVar, PreserveAspectRatio preserveAspectRatio) {
        float fJ;
        C("Svg render", new Object[0]);
        if (oVar == null || !oVar.m()) {
            if (oVar2 == null || !oVar2.m()) {
                if (preserveAspectRatio == null && (preserveAspectRatio = d0Var.f3357o) == null) {
                    preserveAspectRatio = PreserveAspectRatio.f3233e;
                }
                W0(this.f3462f, d0Var);
                if (E()) {
                    if (d0Var.f3350b != null) {
                        SVG.o oVar3 = d0Var.f3308q;
                        float fH = oVar3 != null ? oVar3.h(this) : 0.0f;
                        SVG.o oVar4 = d0Var.f3309r;
                        f = fH;
                        fJ = oVar4 != null ? oVar4.j(this) : 0.0f;
                    } else {
                        fJ = 0.0f;
                    }
                    SVG.b bVarW = W();
                    this.f3462f.f3504f = new SVG.b(f, fJ, oVar != null ? oVar.h(this) : bVarW.f3293c, oVar2 != null ? oVar2.j(this) : bVarW.f3294d);
                    if (!this.f3462f.f3499a.H.booleanValue()) {
                        SVG.b bVar2 = this.f3462f.f3504f;
                        O0(bVar2.f3291a, bVar2.f3292b, bVar2.f3293c, bVar2.f3294d);
                    }
                    u(d0Var, this.f3462f.f3504f);
                    if (bVar != null) {
                        this.f3457a.concat(s(this.f3462f.f3504f, bVar, preserveAspectRatio));
                        this.f3462f.f3505g = d0Var.f3369p;
                    } else {
                        this.f3457a.translate(f, fJ);
                    }
                    boolean zN0 = n0();
                    X0();
                    F0(d0Var, true);
                    if (zN0) {
                        k0(d0Var);
                    }
                    U0(d0Var);
                }
            }
        }
    }

    protected void G0(SVG svg, SVG.b bVar, PreserveAspectRatio preserveAspectRatio, boolean z11) {
        this.f3461e = svg;
        this.f3460d = z11;
        SVG.d0 d0VarK = svg.k();
        if (d0VarK == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        N0();
        y(d0VarK);
        SVG.o oVar = d0VarK.f3310s;
        SVG.o oVar2 = d0VarK.f3311t;
        if (bVar == null) {
            bVar = d0VarK.f3369p;
        }
        SVG.b bVar2 = bVar;
        if (preserveAspectRatio == null) {
            preserveAspectRatio = d0VarK.f3357o;
        }
        z0(d0VarK, oVar, oVar2, bVar2, preserveAspectRatio);
    }

    protected float U() {
        return this.f3462f.f3502d.getTextSize();
    }

    protected float V() {
        return this.f3462f.f3502d.getTextSize() / 2.0f;
    }

    protected SVG.b W() {
        h hVar = this.f3462f;
        SVG.b bVar = hVar.f3505g;
        return bVar != null ? bVar : hVar.f3504f;
    }

    protected float X() {
        return this.f3459c;
    }

    /* JADX INFO: compiled from: SVGAndroidRenderer.java */
    private class k extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3514b;

        private k() {
            super(b.this, null);
            this.f3514b = 0.0f;
        }

        @Override // com.caverock.androidsvg.b.j
        public void b(String str) {
            this.f3514b += b.this.f3462f.f3502d.measureText(str);
        }

        /* synthetic */ k(b bVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C(String str, Object... objArr) {
    }
}
