package h3;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.p;

/* JADX INFO: compiled from: Cue.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f76980r = new b().o("").a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.android.exoplayer2.h<a> f76981s = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final CharSequence f76982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f76983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f76984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Bitmap f76985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f76986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f76988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f76990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f76991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f76992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f76993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f76994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f76995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f76996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f76997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f76998q;

    /* JADX INFO: compiled from: Cue.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private CharSequence f76999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Bitmap f77000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Layout.Alignment f77001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private Layout.Alignment f77002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f77003e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f77004f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f77005g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f77006h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f77007i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f77008j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f77009k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f77010l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f77011m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f77012n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @ColorInt
        private int f77013o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f77014p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f77015q;

        public a a() {
            return new a(this.f76999a, this.f77001c, this.f77002d, this.f77000b, this.f77003e, this.f77004f, this.f77005g, this.f77006h, this.f77007i, this.f77008j, this.f77009k, this.f77010l, this.f77011m, this.f77012n, this.f77013o, this.f77014p, this.f77015q);
        }

        public b b() {
            this.f77012n = false;
            return this;
        }

        public int c() {
            return this.f77005g;
        }

        public int d() {
            return this.f77007i;
        }

        @Nullable
        public CharSequence e() {
            return this.f76999a;
        }

        public b f(Bitmap bitmap) {
            this.f77000b = bitmap;
            return this;
        }

        public b g(float bitmapHeight) {
            this.f77011m = bitmapHeight;
            return this;
        }

        public b h(float line, int lineType) {
            this.f77003e = line;
            this.f77004f = lineType;
            return this;
        }

        public b i(int lineAnchor) {
            this.f77005g = lineAnchor;
            return this;
        }

        public b j(@Nullable Layout.Alignment multiRowAlignment) {
            this.f77002d = multiRowAlignment;
            return this;
        }

        public b k(float position) {
            this.f77006h = position;
            return this;
        }

        public b l(int positionAnchor) {
            this.f77007i = positionAnchor;
            return this;
        }

        public b m(float shearDegrees) {
            this.f77015q = shearDegrees;
            return this;
        }

        public b n(float size) {
            this.f77010l = size;
            return this;
        }

        public b o(CharSequence text) {
            this.f76999a = text;
            return this;
        }

        public b p(@Nullable Layout.Alignment textAlignment) {
            this.f77001c = textAlignment;
            return this;
        }

        public b q(float textSize, int textSizeType) {
            this.f77009k = textSize;
            this.f77008j = textSizeType;
            return this;
        }

        public b r(int verticalType) {
            this.f77014p = verticalType;
            return this;
        }

        public b s(@ColorInt int windowColor) {
            this.f77013o = windowColor;
            this.f77012n = true;
            return this;
        }

        public b() {
            this.f76999a = null;
            this.f77000b = null;
            this.f77001c = null;
            this.f77002d = null;
            this.f77003e = -3.4028235E38f;
            this.f77004f = Integer.MIN_VALUE;
            this.f77005g = Integer.MIN_VALUE;
            this.f77006h = -3.4028235E38f;
            this.f77007i = Integer.MIN_VALUE;
            this.f77008j = Integer.MIN_VALUE;
            this.f77009k = -3.4028235E38f;
            this.f77010l = -3.4028235E38f;
            this.f77011m = -3.4028235E38f;
            this.f77012n = false;
            this.f77013o = ViewCompat.MEASURED_STATE_MASK;
            this.f77014p = Integer.MIN_VALUE;
        }

        private b(a cue) {
            this.f76999a = cue.f76982a;
            this.f77000b = cue.f76985d;
            this.f77001c = cue.f76983b;
            this.f77002d = cue.f76984c;
            this.f77003e = cue.f76986e;
            this.f77004f = cue.f76987f;
            this.f77005g = cue.f76988g;
            this.f77006h = cue.f76989h;
            this.f77007i = cue.f76990i;
            this.f77008j = cue.f76995n;
            this.f77009k = cue.f76996o;
            this.f77010l = cue.f76991j;
            this.f77011m = cue.f76992k;
            this.f77012n = cue.f76993l;
            this.f77013o = cue.f76994m;
            this.f77014p = cue.f76997p;
            this.f77015q = cue.f76998q;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f76982a, aVar.f76982a) && this.f76983b == aVar.f76983b && this.f76984c == aVar.f76984c && ((bitmap = this.f76985d) != null ? !((bitmap2 = aVar.f76985d) == null || !bitmap.sameAs(bitmap2)) : aVar.f76985d == null) && this.f76986e == aVar.f76986e && this.f76987f == aVar.f76987f && this.f76988g == aVar.f76988g && this.f76989h == aVar.f76989h && this.f76990i == aVar.f76990i && this.f76991j == aVar.f76991j && this.f76992k == aVar.f76992k && this.f76993l == aVar.f76993l && this.f76994m == aVar.f76994m && this.f76995n == aVar.f76995n && this.f76996o == aVar.f76996o && this.f76997p == aVar.f76997p && this.f76998q == aVar.f76998q;
    }

    public int hashCode() {
        return com.google.common.base.i.b(this.f76982a, this.f76983b, this.f76984c, this.f76985d, Float.valueOf(this.f76986e), Integer.valueOf(this.f76987f), Integer.valueOf(this.f76988g), Float.valueOf(this.f76989h), Integer.valueOf(this.f76990i), Float.valueOf(this.f76991j), Float.valueOf(this.f76992k), Boolean.valueOf(this.f76993l), Integer.valueOf(this.f76994m), Integer.valueOf(this.f76995n), Float.valueOf(this.f76996o), Integer.valueOf(this.f76997p), Float.valueOf(this.f76998q));
    }

    private a(@Nullable CharSequence text, @Nullable Layout.Alignment textAlignment, @Nullable Layout.Alignment multiRowAlignment, @Nullable Bitmap bitmap, float line, int lineType, int lineAnchor, float position, int positionAnchor, int textSizeType, float textSize, float size, float bitmapHeight, boolean windowColorSet, int windowColor, int verticalType, float shearDegrees) {
        if (text == null) {
            com.google.android.exoplayer2.util.a.e(bitmap);
        } else {
            com.google.android.exoplayer2.util.a.a(bitmap == null);
        }
        if (text instanceof Spanned) {
            this.f76982a = SpannedString.valueOf(text);
        } else if (text != null) {
            this.f76982a = text.toString();
        } else {
            this.f76982a = null;
        }
        this.f76983b = textAlignment;
        this.f76984c = multiRowAlignment;
        this.f76985d = bitmap;
        this.f76986e = line;
        this.f76987f = lineType;
        this.f76988g = lineAnchor;
        this.f76989h = position;
        this.f76990i = positionAnchor;
        this.f76991j = size;
        this.f76992k = bitmapHeight;
        this.f76993l = windowColorSet;
        this.f76994m = windowColor;
        this.f76995n = textSizeType;
        this.f76996o = textSize;
        this.f76997p = verticalType;
        this.f76998q = shearDegrees;
    }
}
