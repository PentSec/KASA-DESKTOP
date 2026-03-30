package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.gif.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import r0.i;
import y.h;

/* JADX INFO: loaded from: classes.dex */
public class GifDrawable extends Drawable implements a.b, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3083g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3084i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f3085k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Rect f3086o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<Animatable2Compat.AnimationCallback> f3087p;

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @VisibleForTesting
        final com.bumptech.glide.load.resource.gif.a f3088a;

        a(com.bumptech.glide.load.resource.gif.a aVar) {
            this.f3088a = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context context, x.a aVar, h<Bitmap> hVar, int i11, int i12, Bitmap bitmap) {
        this(new a(new com.bumptech.glide.load.resource.gif.a(c.c(context), aVar, i11, i12, hVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f3086o == null) {
            this.f3086o = new Rect();
        }
        return this.f3086o;
    }

    private Paint h() {
        if (this.f3085k == null) {
            this.f3085k = new Paint(2);
        }
        return this.f3085k;
    }

    private void j() {
        List<Animatable2Compat.AnimationCallback> list = this.f3087p;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f3087p.get(i11).onAnimationEnd(this);
            }
        }
    }

    private void l() {
        this.f3082f = 0;
    }

    private void n() {
        i.a(!this.f3080d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f3077a.f3088a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f3078b) {
                return;
            }
            this.f3078b = true;
            this.f3077a.f3088a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f3078b = false;
        this.f3077a.f3088a.s(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.a.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f3082f++;
        }
        int i11 = this.f3083g;
        if (i11 == -1 || this.f3082f < i11) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f3077a.f3088a.b();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List<Animatable2Compat.AnimationCallback> list = this.f3087p;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f3080d) {
            return;
        }
        if (this.f3084i) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f3084i = false;
        }
        canvas.drawBitmap(this.f3077a.f3088a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f3077a.f3088a.e();
    }

    public int f() {
        return this.f3077a.f3088a.f();
    }

    public int g() {
        return this.f3077a.f3088a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3077a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3077a.f3088a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3077a.f3088a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f3077a.f3088a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f3078b;
    }

    public void k() {
        this.f3080d = true;
        this.f3077a.f3088a.a();
    }

    public void m(h<Bitmap> hVar, Bitmap bitmap) {
        this.f3077a.f3088a.o(hVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3084i = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f3087p == null) {
            this.f3087p = new ArrayList();
        }
        this.f3087p.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        h().setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        i.a(!this.f3080d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f3081e = z11;
        if (!z11) {
            o();
        } else if (this.f3079c) {
            n();
        }
        return super.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f3079c = true;
        l();
        if (this.f3081e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3079c = false;
        o();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        List<Animatable2Compat.AnimationCallback> list = this.f3087p;
        if (list == null || animationCallback == null) {
            return false;
        }
        return list.remove(animationCallback);
    }

    GifDrawable(a aVar) {
        this.f3081e = true;
        this.f3083g = -1;
        this.f3077a = (a) i.d(aVar);
    }
}
