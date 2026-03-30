package com.handmark.pulltorefresh.library.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tplink.libtpcontrols.h;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes2.dex */
public class RotateLoadingLayout extends LoadingLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Animation f9568s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Matrix f9569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f9570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f9571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f9572y;

    public RotateLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        super(context, mode, orientation, typedArray);
        this.f9572y = typedArray.getBoolean(n.PullToRefresh_ptrRotateDrawableWhilePulling, true);
        this.f9555b.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        this.f9569v = matrix;
        this.f9555b.setImageMatrix(matrix);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.f9568s = rotateAnimation;
        rotateAnimation.setInterpolator(LoadingLayout.f9553r);
        rotateAnimation.setDuration(1200L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
    }

    private void n() {
        Matrix matrix = this.f9569v;
        if (matrix != null) {
            matrix.reset();
            this.f9555b.setImageMatrix(this.f9569v);
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    public void b(Drawable drawable) {
        if (drawable != null) {
            this.f9570w = Math.round(drawable.getIntrinsicWidth() / 2.0f);
            this.f9571x = Math.round(drawable.getIntrinsicHeight() / 2.0f);
        }
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void d(float f11) {
        this.f9569v.setRotate(this.f9572y ? f11 * 90.0f : Math.max(0.0f, Math.min(180.0f, (f11 * 360.0f) - 180.0f)), this.f9570w, this.f9571x);
        this.f9555b.setImageMatrix(this.f9569v);
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected int getDefaultDrawableResId() {
        return h.default_ptr_rotate;
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void h() {
        this.f9555b.startAnimation(this.f9568s);
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void l() {
        this.f9555b.clearAnimation();
        n();
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void f() {
    }

    @Override // com.handmark.pulltorefresh.library.internal.LoadingLayout
    protected void j() {
    }
}
