package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Picture;
import com.caverock.androidsvg.CSSParser;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class SVG {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<l0> f3242f = new ArrayList(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d0 f3243a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3244b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3245c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3246d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CSSParser.e f3247e = new CSSParser.e();

    protected enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    protected static class Style implements Cloneable {
        public TextDirection A;
        public TextAnchor B;
        public Boolean H;
        public c I;
        public String L;
        public String M;
        public String P;
        public Boolean Q;
        public Boolean W;
        public m0 X;
        public Float Y;
        public String Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3248a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m0 f3249b;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        public String f3250b1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public FillRule f3251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Float f3252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public m0 f3253e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Float f3254f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public o f3255g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public LineCaps f3256i;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        public m0 f3257i1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public LineJoin f3258k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Float f3259o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o[] f3260p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public FillRule f3261p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        public Float f3262p1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3263q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Float f3264r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public f f3265s;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public List<String> f3266v;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        public m0 f3267v1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public o f3268w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Integer f3269x;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        public Float f3270x1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public FontStyle f3271y;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public VectorEffect f3272y1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public TextDecoration f3273z;

        public enum FillRule {
            NonZero,
            EvenOdd
        }

        public enum FontStyle {
            Normal,
            Italic,
            Oblique
        }

        public enum LineCaps {
            Butt,
            Round,
            Square
        }

        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        public enum TextAnchor {
            Start,
            Middle,
            End
        }

        public enum TextDecoration {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum TextDirection {
            LTR,
            RTL
        }

        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        protected Style() {
        }

        public static Style d() {
            Style style = new Style();
            style.f3248a = -1L;
            f fVar = f.f3314b;
            style.f3249b = fVar;
            FillRule fillRule = FillRule.NonZero;
            style.f3251c = fillRule;
            Float fValueOf = Float.valueOf(1.0f);
            style.f3252d = fValueOf;
            style.f3253e = null;
            style.f3254f = fValueOf;
            style.f3255g = new o(1.0f);
            style.f3256i = LineCaps.Butt;
            style.f3258k = LineJoin.Miter;
            style.f3259o = Float.valueOf(4.0f);
            style.f3260p = null;
            style.f3263q = new o(0.0f);
            style.f3264r = fValueOf;
            style.f3265s = fVar;
            style.f3266v = null;
            style.f3268w = new o(12.0f, Unit.pt);
            style.f3269x = 400;
            style.f3271y = FontStyle.Normal;
            style.f3273z = TextDecoration.None;
            style.A = TextDirection.LTR;
            style.B = TextAnchor.Start;
            Boolean bool = Boolean.TRUE;
            style.H = bool;
            style.I = null;
            style.L = null;
            style.M = null;
            style.P = null;
            style.Q = bool;
            style.W = bool;
            style.X = fVar;
            style.Y = fValueOf;
            style.Z = null;
            style.f3261p0 = fillRule;
            style.f3250b1 = null;
            style.f3257i1 = null;
            style.f3262p1 = fValueOf;
            style.f3267v1 = null;
            style.f3270x1 = fValueOf;
            style.f3272y1 = VectorEffect.None;
            return style;
        }

        protected Object clone() {
            try {
                Style style = (Style) super.clone();
                o[] oVarArr = this.f3260p;
                if (oVarArr != null) {
                    style.f3260p = (o[]) oVarArr.clone();
                }
                return style;
            } catch (CloneNotSupportedException e11) {
                throw new InternalError(e11.toString());
            }
        }

        public void e(boolean z11) {
            Boolean bool = Boolean.TRUE;
            this.Q = bool;
            if (!z11) {
                bool = Boolean.FALSE;
            }
            this.H = bool;
            this.I = null;
            this.Z = null;
            this.f3264r = Float.valueOf(1.0f);
            this.X = f.f3314b;
            this.Y = Float.valueOf(1.0f);
            this.f3250b1 = null;
            this.f3257i1 = null;
            this.f3262p1 = Float.valueOf(1.0f);
            this.f3267v1 = null;
            this.f3270x1 = Float.valueOf(1.0f);
            this.f3272y1 = VectorEffect.None;
        }
    }

    protected enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3282a;

        static {
            int[] iArr = new int[Unit.values().length];
            f3282a = iArr;
            try {
                iArr[Unit.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3282a[Unit.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3282a[Unit.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3282a[Unit.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3282a[Unit.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3282a[Unit.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3282a[Unit.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3282a[Unit.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3282a[Unit.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    protected static class a0 extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3283o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3284p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3285q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3286r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3287s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3288t;

        protected a0() {
        }
    }

    protected static class a1 extends l0 implements v0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z0 f3290d;

        public a1(String str) {
            this.f3289c = str;
        }

        @Override // com.caverock.androidsvg.SVG.v0
        public z0 d() {
            return this.f3290d;
        }

        @Override // com.caverock.androidsvg.SVG.l0
        public String toString() {
            return getClass().getSimpleName() + " '" + this.f3289c + "'";
        }
    }

    protected static class b implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3294d;

        public b(float f11, float f12, float f13, float f14) {
            this.f3291a = f11;
            this.f3292b = f12;
            this.f3293c = f13;
            this.f3294d = f14;
        }

        public static b d(float f11, float f12, float f13, float f14) {
            return new b(f11, f12, f13 - f11, f14 - f12);
        }

        public float e() {
            return this.f3291a + this.f3293c;
        }

        public float f() {
            return this.f3292b + this.f3294d;
        }

        public void g(b bVar) {
            float f11 = bVar.f3291a;
            if (f11 < this.f3291a) {
                this.f3291a = f11;
            }
            float f12 = bVar.f3292b;
            if (f12 < this.f3292b) {
                this.f3292b = f12;
            }
            if (bVar.e() > e()) {
                this.f3293c = bVar.e() - this.f3291a;
            }
            if (bVar.f() > f()) {
                this.f3294d = bVar.f() - this.f3292b;
            }
        }

        public String toString() {
            return "[" + this.f3291a + SSLClient.WHITE_SPACE + this.f3292b + SSLClient.WHITE_SPACE + this.f3293c + SSLClient.WHITE_SPACE + this.f3294d + "]";
        }
    }

    protected static class b1 extends l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f3295p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3296q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3297r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3298s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3299t;

        protected b1() {
        }
    }

    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f3300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f3301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o f3302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public o f3303d;

        public c(o oVar, o oVar2, o oVar3, o oVar4) {
            this.f3300a = oVar;
            this.f3301b = oVar2;
            this.f3302c = oVar3;
            this.f3303d = oVar4;
        }
    }

    protected static class c1 extends p0 implements s {
        protected c1() {
        }
    }

    protected static class d extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3305o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3306p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3307q;

        protected d() {
        }
    }

    protected static class d0 extends p0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3308q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3309r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3310s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3311t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f3312u;

        protected d0() {
        }
    }

    protected static class e extends l implements s {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f3313p;

        protected e() {
        }
    }

    protected interface e0 {
        String b();

        void c(Set<String> set);

        void e(Set<String> set);

        Set<String> f();

        Set<String> g();

        Set<String> getRequiredFeatures();

        void h(Set<String> set);

        void j(Set<String> set);

        void k(String str);

        Set<String> m();
    }

    protected static class f extends m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f3314b = new f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3315a;

        public f(int i11) {
            this.f3315a = i11;
        }

        public String toString() {
            return String.format("#%06x", Integer.valueOf(this.f3315a));
        }
    }

    protected static class f0 extends i0 implements h0, e0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<l0> f3316i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Set<String> f3317j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f3318k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Set<String> f3319l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Set<String> f3320m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Set<String> f3321n = null;

        protected f0() {
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public List<l0> a() {
            return this.f3316i;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public String b() {
            return this.f3318k;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void c(Set<String> set) {
            this.f3321n = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void e(Set<String> set) {
            this.f3319l = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> f() {
            return this.f3320m;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> g() {
            return null;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> getRequiredFeatures() {
            return this.f3317j;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void h(Set<String> set) {
            this.f3317j = set;
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public void i(l0 l0Var) throws SAXException {
            this.f3316i.add(l0Var);
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void j(Set<String> set) {
            this.f3320m = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void k(String str) {
            this.f3318k = str;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> m() {
            return this.f3321n;
        }
    }

    protected static class g extends m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static g f3322a = new g();

        private g() {
        }

        public static g d() {
            return f3322a;
        }
    }

    protected static class g0 extends i0 implements e0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Set<String> f3323i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f3324j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Set<String> f3325k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Set<String> f3326l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Set<String> f3327m = null;

        protected g0() {
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public String b() {
            return this.f3324j;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void c(Set<String> set) {
            this.f3327m = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void e(Set<String> set) {
            this.f3325k = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> f() {
            return this.f3326l;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> g() {
            return this.f3325k;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> getRequiredFeatures() {
            return this.f3323i;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void h(Set<String> set) {
            this.f3323i = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void j(Set<String> set) {
            this.f3326l = set;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public void k(String str) {
            this.f3324j = str;
        }

        @Override // com.caverock.androidsvg.SVG.e0
        public Set<String> m() {
            return this.f3327m;
        }
    }

    protected static class h extends l implements s {
        protected h() {
        }
    }

    protected interface h0 {
        List<l0> a();

        void i(l0 l0Var) throws SAXException;
    }

    protected static class i extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3328o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3329p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3330q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3331r;

        protected i() {
        }
    }

    protected static class i0 extends j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f3332h = null;

        protected i0() {
        }
    }

    protected static class j extends j0 implements h0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<l0> f3333h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Boolean f3334i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Matrix f3335j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public GradientSpread f3336k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f3337l;

        protected j() {
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public List<l0> a() {
            return this.f3333h;
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public void i(l0 l0Var) throws SAXException {
            if (l0Var instanceof c0) {
                this.f3333h.add(l0Var);
                return;
            }
            throw new SAXException("Gradient elements cannot contain " + l0Var + " elements.");
        }
    }

    protected static class j0 extends l0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3338c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Boolean f3339d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Style f3340e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Style f3341f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<String> f3342g = null;

        protected j0() {
        }
    }

    protected static abstract class k extends g0 implements m {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Matrix f3343n;

        protected k() {
        }

        @Override // com.caverock.androidsvg.SVG.m
        public void l(Matrix matrix) {
            this.f3343n = matrix;
        }
    }

    protected static class k0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public o f3344m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public o f3345n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3346o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3347p;

        protected k0() {
        }
    }

    protected static class l extends f0 implements m {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Matrix f3348o;

        protected l() {
        }

        @Override // com.caverock.androidsvg.SVG.m
        public void l(Matrix matrix) {
            this.f3348o = matrix;
        }
    }

    protected static class l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SVG f3349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h0 f3350b;

        protected l0() {
        }

        public String toString() {
            return getClass().getSimpleName();
        }
    }

    protected interface m {
        void l(Matrix matrix);
    }

    protected static abstract class m0 implements Cloneable {
        protected m0() {
        }
    }

    protected static class n extends n0 implements m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f3351p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3352q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3353r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3354s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3355t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Matrix f3356u;

        protected n() {
        }

        @Override // com.caverock.androidsvg.SVG.m
        public void l(Matrix matrix) {
            this.f3356u = matrix;
        }
    }

    protected static class n0 extends f0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public PreserveAspectRatio f3357o = null;

        protected n0() {
        }
    }

    protected static class o0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public o f3360m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public o f3361n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3362o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3363p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3364q;

        protected o0() {
        }
    }

    protected static class p extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public o f3365o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3366p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3367q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3368r;

        protected p() {
        }
    }

    protected static class p0 extends n0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b f3369p;

        protected p0() {
        }
    }

    protected static class q extends p0 implements s {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f3370q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3371r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3372s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3373t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public o f3374u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Float f3375v;

        protected q() {
        }
    }

    protected static class q0 extends l {
        protected q0() {
        }
    }

    protected static class r extends f0 implements s {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f3376o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f3377p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public o f3378q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public o f3379r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public o f3380s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3381t;

        protected r() {
        }
    }

    protected static class r0 extends p0 implements s {
        protected r0() {
        }
    }

    protected interface s {
    }

    protected static class s0 extends w0 implements v0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f3382o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private z0 f3383p;

        protected s0() {
        }

        @Override // com.caverock.androidsvg.SVG.v0
        public z0 d() {
            return this.f3383p;
        }

        public void n(z0 z0Var) {
            this.f3383p = z0Var;
        }
    }

    protected static class t extends m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m0 f3385b;

        public t(String str, m0 m0Var) {
            this.f3384a = str;
            this.f3385b = m0Var;
        }

        public String toString() {
            return this.f3384a + SSLClient.WHITE_SPACE + this.f3385b;
        }
    }

    protected static class t0 extends y0 implements v0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private z0 f3386s;

        protected t0() {
        }

        @Override // com.caverock.androidsvg.SVG.v0
        public z0 d() {
            return this.f3386s;
        }

        public void n(z0 z0Var) {
            this.f3386s = z0Var;
        }
    }

    protected static class u extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public v f3387o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Float f3388p;

        protected u() {
        }
    }

    protected static class u0 extends y0 implements z0, m {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Matrix f3389s;

        protected u0() {
        }

        @Override // com.caverock.androidsvg.SVG.m
        public void l(Matrix matrix) {
            this.f3389s = matrix;
        }
    }

    protected static class v implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Byte> f3390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<Float> f3391b;

        public v() {
            this.f3390a = null;
            this.f3391b = null;
            this.f3390a = new ArrayList();
            this.f3391b = new ArrayList();
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void a(float f11, float f12) {
            this.f3390a.add((byte) 0);
            this.f3391b.add(Float.valueOf(f11));
            this.f3391b.add(Float.valueOf(f12));
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void b(float f11, float f12) {
            this.f3390a.add((byte) 1);
            this.f3391b.add(Float.valueOf(f11));
            this.f3391b.add(Float.valueOf(f12));
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void c(float f11, float f12, float f13, float f14) {
            this.f3390a.add((byte) 3);
            this.f3391b.add(Float.valueOf(f11));
            this.f3391b.add(Float.valueOf(f12));
            this.f3391b.add(Float.valueOf(f13));
            this.f3391b.add(Float.valueOf(f14));
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void close() {
            this.f3390a.add((byte) 8);
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void d(float f11, float f12, float f13, float f14, float f15, float f16) {
            this.f3390a.add((byte) 2);
            this.f3391b.add(Float.valueOf(f11));
            this.f3391b.add(Float.valueOf(f12));
            this.f3391b.add(Float.valueOf(f13));
            this.f3391b.add(Float.valueOf(f14));
            this.f3391b.add(Float.valueOf(f15));
            this.f3391b.add(Float.valueOf(f16));
        }

        @Override // com.caverock.androidsvg.SVG.w
        public void e(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15) {
            this.f3390a.add(Byte.valueOf((byte) ((z11 ? 2 : 0) | 4 | (z12 ? 1 : 0))));
            this.f3391b.add(Float.valueOf(f11));
            this.f3391b.add(Float.valueOf(f12));
            this.f3391b.add(Float.valueOf(f13));
            this.f3391b.add(Float.valueOf(f14));
            this.f3391b.add(Float.valueOf(f15));
        }

        public void f(w wVar) {
            Iterator<Float> it = this.f3391b.iterator();
            Iterator<Byte> it2 = this.f3390a.iterator();
            while (it2.hasNext()) {
                byte bByteValue = it2.next().byteValue();
                if (bByteValue == 0) {
                    wVar.a(it.next().floatValue(), it.next().floatValue());
                } else if (bByteValue == 1) {
                    wVar.b(it.next().floatValue(), it.next().floatValue());
                } else if (bByteValue == 2) {
                    wVar.d(it.next().floatValue(), it.next().floatValue(), it.next().floatValue(), it.next().floatValue(), it.next().floatValue(), it.next().floatValue());
                } else if (bByteValue == 3) {
                    wVar.c(it.next().floatValue(), it.next().floatValue(), it.next().floatValue(), it.next().floatValue());
                } else if (bByteValue != 8) {
                    wVar.e(it.next().floatValue(), it.next().floatValue(), it.next().floatValue(), (bByteValue & 2) != 0, (bByteValue & 1) != 0, it.next().floatValue(), it.next().floatValue());
                } else {
                    wVar.close();
                }
            }
        }

        public boolean g() {
            return this.f3390a.isEmpty();
        }
    }

    protected interface v0 {
        z0 d();
    }

    protected interface w {
        void a(float f11, float f12);

        void b(float f11, float f12);

        void c(float f11, float f12, float f13, float f14);

        void close();

        void d(float f11, float f12, float f13, float f14, float f15, float f16);

        void e(float f11, float f12, float f13, boolean z11, boolean z12, float f14, float f15);
    }

    protected static class w0 extends f0 {
        protected w0() {
        }

        @Override // com.caverock.androidsvg.SVG.f0, com.caverock.androidsvg.SVG.h0
        public void i(l0 l0Var) throws SAXException {
            if (l0Var instanceof v0) {
                this.f3316i.add(l0Var);
                return;
            }
            throw new SAXException("Text content elements cannot contain " + l0Var + " elements.");
        }
    }

    protected static class x extends p0 implements s {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Boolean f3392q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Boolean f3393r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Matrix f3394s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public o f3395t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public o f3396u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public o f3397v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public o f3398w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f3399x;

        protected x() {
        }
    }

    protected static class x0 extends w0 implements v0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f3400o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public o f3401p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private z0 f3402q;

        protected x0() {
        }

        @Override // com.caverock.androidsvg.SVG.v0
        public z0 d() {
            return this.f3402q;
        }

        public void n(z0 z0Var) {
            this.f3402q = z0Var;
        }
    }

    protected static class y extends k {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float[] f3403o;

        protected y() {
        }
    }

    protected static class y0 extends w0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<o> f3404o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<o> f3405p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<o> f3406q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<o> f3407r;

        protected y0() {
        }
    }

    protected static class z extends y {
        protected z() {
        }
    }

    protected interface z0 {
    }

    protected SVG() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private j0 d(h0 h0Var, String str) {
        j0 j0VarD;
        j0 j0Var = (j0) h0Var;
        if (str.equals(j0Var.f3338c)) {
            return j0Var;
        }
        for (Object obj : h0Var.a()) {
            if (obj instanceof j0) {
                j0 j0Var2 = (j0) obj;
                if (str.equals(j0Var2.f3338c)) {
                    return j0Var2;
                }
                if ((obj instanceof h0) && (j0VarD = d((h0) obj, str)) != null) {
                    return j0VarD;
                }
            }
        }
        return null;
    }

    public static SVG g(AssetManager assetManager, String str) throws IOException, SVGParseException {
        SVGParser sVGParser = new SVGParser();
        InputStream inputStreamOpen = assetManager.open(str);
        SVG svgQ = sVGParser.q(inputStreamOpen);
        inputStreamOpen.close();
        return svgQ;
    }

    public static SVG h(InputStream inputStream) throws SVGParseException {
        return new SVGParser().q(inputStream);
    }

    public static SVG i(Context context, int i11) throws SVGParseException {
        return j(context.getResources(), i11);
    }

    public static SVG j(Resources resources, int i11) throws SVGParseException {
        return new SVGParser().q(resources.openRawResource(i11));
    }

    protected void b(CSSParser.e eVar) {
        this.f3247e.b(eVar);
    }

    protected List<CSSParser.d> c() {
        return this.f3247e.c();
    }

    protected l0 e(String str) {
        return str.equals(this.f3243a.f3338c) ? this.f3243a : d(this.f3243a, str);
    }

    protected t0.d f() {
        return null;
    }

    protected d0 k() {
        return this.f3243a;
    }

    protected boolean l() {
        return !this.f3247e.d();
    }

    public Picture m() {
        float fE;
        o oVar = this.f3243a.f3310s;
        if (oVar == null) {
            return n(512, 512);
        }
        float fE2 = oVar.e(this.f3246d);
        d0 d0Var = this.f3243a;
        b bVar = d0Var.f3369p;
        if (bVar != null) {
            fE = (bVar.f3294d * fE2) / bVar.f3293c;
        } else {
            o oVar2 = d0Var.f3311t;
            fE = oVar2 != null ? oVar2.e(this.f3246d) : fE2;
        }
        return n((int) Math.ceil(fE2), (int) Math.ceil(fE));
    }

    public Picture n(int i11, int i12) {
        Picture picture = new Picture();
        new com.caverock.androidsvg.b(picture.beginRecording(i11, i12), new b(0.0f, 0.0f, i11, i12), this.f3246d).G0(this, null, null, false);
        picture.endRecording();
        return picture;
    }

    protected l0 o(String str) {
        if (str != null && str.length() > 1 && str.startsWith("#")) {
            return e(str.substring(1));
        }
        return null;
    }

    protected void p(String str) {
        this.f3245c = str;
    }

    protected void q(d0 d0Var) {
        this.f3243a = d0Var;
    }

    protected void r(String str) {
        this.f3244b = str;
    }

    protected static class o implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f3358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Unit f3359b;

        public o(float f11, Unit unit) {
            this.f3358a = 0.0f;
            Unit unit2 = Unit.px;
            this.f3358a = f11;
            this.f3359b = unit;
        }

        public float d() {
            return this.f3358a;
        }

        public float e(float f11) {
            int i11 = a.f3282a[this.f3359b.ordinal()];
            if (i11 == 1) {
                return this.f3358a;
            }
            switch (i11) {
                case 4:
                    return this.f3358a * f11;
                case 5:
                    return (this.f3358a * f11) / 2.54f;
                case 6:
                    return (this.f3358a * f11) / 25.4f;
                case 7:
                    return (this.f3358a * f11) / 72.0f;
                case 8:
                    return (this.f3358a * f11) / 6.0f;
                default:
                    return this.f3358a;
            }
        }

        public float f(com.caverock.androidsvg.b bVar) {
            if (this.f3359b != Unit.percent) {
                return h(bVar);
            }
            b bVarW = bVar.W();
            if (bVarW == null) {
                return this.f3358a;
            }
            float f11 = bVarW.f3293c;
            if (f11 == bVarW.f3294d) {
                return (this.f3358a * f11) / 100.0f;
            }
            return (this.f3358a * ((float) (Math.sqrt((f11 * f11) + (r6 * r6)) / 1.414213562373095d))) / 100.0f;
        }

        public float g(com.caverock.androidsvg.b bVar, float f11) {
            return this.f3359b == Unit.percent ? (this.f3358a * f11) / 100.0f : h(bVar);
        }

        public float h(com.caverock.androidsvg.b bVar) {
            switch (a.f3282a[this.f3359b.ordinal()]) {
                case 9:
                    b bVarW = bVar.W();
                    if (bVarW != null) {
                    }
                    break;
            }
            return this.f3358a;
        }

        public float j(com.caverock.androidsvg.b bVar) {
            if (this.f3359b != Unit.percent) {
                return h(bVar);
            }
            b bVarW = bVar.W();
            return bVarW == null ? this.f3358a : (this.f3358a * bVarW.f3294d) / 100.0f;
        }

        public boolean k() {
            return this.f3358a < 0.0f;
        }

        public boolean m() {
            return this.f3358a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f3358a) + this.f3359b;
        }

        public o(float f11) {
            this.f3358a = 0.0f;
            Unit unit = Unit.px;
            this.f3358a = f11;
            this.f3359b = unit;
        }
    }

    protected static class b0 extends j0 implements h0 {
        protected b0() {
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public List<l0> a() {
            return SVG.f3242f;
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public void i(l0 l0Var) throws SAXException {
        }
    }

    protected static class c0 extends j0 implements h0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Float f3304h;

        protected c0() {
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public List<l0> a() {
            return SVG.f3242f;
        }

        @Override // com.caverock.androidsvg.SVG.h0
        public void i(l0 l0Var) throws SAXException {
        }
    }
}
