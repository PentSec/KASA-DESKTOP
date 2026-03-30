package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: SubtitlePainter.java */
/* JADX INFO: loaded from: classes.dex */
final class t0 {
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;
    private Rect J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f6320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f6321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f6322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f6323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f6324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private CharSequence f6325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private Layout.Alignment f6326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Bitmap f6327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6330n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6331o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6332p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6335s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6336t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6337u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6341y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6342z;

    public t0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f6321e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f6320d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f6317a = fRound;
        this.f6318b = fRound;
        this.f6319c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f6322f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f6323g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f6324h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(@Nullable CharSequence first, @Nullable CharSequence second) {
        return first == second || (first != null && first.equals(second));
    }

    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f6327k, (Rect) null, this.J, this.f6324h);
    }

    private void d(Canvas canvas, boolean isTextCue) {
        if (isTextCue) {
            e(canvas);
            return;
        }
        com.google.android.exoplayer2.util.a.e(this.J);
        com.google.android.exoplayer2.util.a.e(this.f6327k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.f6337u) > 0) {
            this.f6323g.setColor(this.f6337u);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f6323g);
        }
        int i11 = this.f6339w;
        if (i11 == 1) {
            this.f6322f.setStrokeJoin(Paint.Join.ROUND);
            this.f6322f.setStrokeWidth(this.f6317a);
            this.f6322f.setColor(this.f6338v);
            this.f6322f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i11 == 2) {
            TextPaint textPaint = this.f6322f;
            float f11 = this.f6318b;
            float f12 = this.f6319c;
            textPaint.setShadowLayer(f11, f12, f12, this.f6338v);
        } else if (i11 == 3 || i11 == 4) {
            boolean z11 = i11 == 3;
            int i12 = z11 ? -1 : this.f6338v;
            int i13 = z11 ? this.f6338v : -1;
            float f13 = this.f6318b / 2.0f;
            this.f6322f.setColor(this.f6335s);
            this.f6322f.setStyle(Paint.Style.FILL);
            float f14 = -f13;
            this.f6322f.setShadowLayer(this.f6318b, f14, f14, i12);
            staticLayout2.draw(canvas);
            this.f6322f.setShadowLayer(this.f6318b, f13, f13, i13);
        }
        this.f6322f.setColor(this.f6335s);
        this.f6322f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f6322f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void f() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.f6327k
            int r1 = r7.C
            int r2 = r7.A
            int r1 = r1 - r2
            int r3 = r7.D
            int r4 = r7.B
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f6331o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.f6328l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.f6333q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.f6334r
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L2e
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L3f
        L2e:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L3f:
            int r3 = r7.f6332p
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L48
            float r3 = (float) r1
        L46:
            float r2 = r2 - r3
            goto L4e
        L48:
            if (r3 != r5) goto L4e
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L46
        L4e:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.f6330n
            if (r3 != r6) goto L59
            float r3 = (float) r0
        L57:
            float r4 = r4 - r3
            goto L5f
        L59:
            if (r3 != r5) goto L5f
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L57
        L5f:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.J = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.t0.f():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g() {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.t0.g():void");
    }

    public void b(h3.a cue, b style, float defaultTextSizePx, float cueTextSizePx, float bottomPaddingFraction, Canvas canvas, int cueBoxLeft, int cueBoxTop, int cueBoxRight, int cueBoxBottom) {
        int i11;
        boolean z11 = cue.f76985d == null;
        if (!z11) {
            i11 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(cue.f76982a)) {
            return;
        } else {
            i11 = cue.f76993l ? cue.f76994m : style.f6251c;
        }
        if (a(this.f6325i, cue.f76982a) && com.google.android.exoplayer2.util.s0.c(this.f6326j, cue.f76983b) && this.f6327k == cue.f76985d && this.f6328l == cue.f76986e && this.f6329m == cue.f76987f && com.google.android.exoplayer2.util.s0.c(Integer.valueOf(this.f6330n), Integer.valueOf(cue.f76988g)) && this.f6331o == cue.f76989h && com.google.android.exoplayer2.util.s0.c(Integer.valueOf(this.f6332p), Integer.valueOf(cue.f76990i)) && this.f6333q == cue.f76991j && this.f6334r == cue.f76992k && this.f6335s == style.f6249a && this.f6336t == style.f6250b && this.f6337u == i11 && this.f6339w == style.f6252d && this.f6338v == style.f6253e && com.google.android.exoplayer2.util.s0.c(this.f6322f.getTypeface(), style.f6254f) && this.f6340x == defaultTextSizePx && this.f6341y == cueTextSizePx && this.f6342z == bottomPaddingFraction && this.A == cueBoxLeft && this.B == cueBoxTop && this.C == cueBoxRight && this.D == cueBoxBottom) {
            d(canvas, z11);
            return;
        }
        this.f6325i = cue.f76982a;
        this.f6326j = cue.f76983b;
        this.f6327k = cue.f76985d;
        this.f6328l = cue.f76986e;
        this.f6329m = cue.f76987f;
        this.f6330n = cue.f76988g;
        this.f6331o = cue.f76989h;
        this.f6332p = cue.f76990i;
        this.f6333q = cue.f76991j;
        this.f6334r = cue.f76992k;
        this.f6335s = style.f6249a;
        this.f6336t = style.f6250b;
        this.f6337u = i11;
        this.f6339w = style.f6252d;
        this.f6338v = style.f6253e;
        this.f6322f.setTypeface(style.f6254f);
        this.f6340x = defaultTextSizePx;
        this.f6341y = cueTextSizePx;
        this.f6342z = bottomPaddingFraction;
        this.A = cueBoxLeft;
        this.B = cueBoxTop;
        this.C = cueBoxRight;
        this.D = cueBoxBottom;
        if (z11) {
            com.google.android.exoplayer2.util.a.e(this.f6325i);
            g();
        } else {
            com.google.android.exoplayer2.util.a.e(this.f6327k);
            f();
        }
        d(canvas, z11);
    }
}
