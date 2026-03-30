package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tplink.libtpcontrols.g;
import com.tplink.libtpcontrols.h;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class IndicatorLayout extends FrameLayout implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f9547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f9548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f9549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animation f9550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Animation f9551e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9552a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f9552a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9552a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public IndicatorLayout(Context context, PullToRefreshBase.Mode mode) {
        int i11;
        int i12;
        super(context);
        this.f9549c = new ImageView(context);
        this.f9549c.setImageDrawable(getResources().getDrawable(h.indicator_arrow));
        int dimensionPixelSize = getResources().getDimensionPixelSize(g.indicator_internal_padding);
        this.f9549c.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        addView(this.f9549c);
        if (a.f9552a[mode.ordinal()] != 1) {
            i11 = com.tplink.libtpcontrols.b.slide_in_from_top;
            i12 = com.tplink.libtpcontrols.b.slide_out_to_top;
            setBackgroundResource(h.indicator_bg_top);
        } else {
            i11 = com.tplink.libtpcontrols.b.slide_in_from_bottom;
            int i13 = com.tplink.libtpcontrols.b.slide_out_to_bottom;
            setBackgroundResource(h.indicator_bg_bottom);
            this.f9549c.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix matrix = new Matrix();
            matrix.setRotate(180.0f, r0.getIntrinsicWidth() / 2.0f, r0.getIntrinsicHeight() / 2.0f);
            this.f9549c.setImageMatrix(matrix);
            i12 = i13;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i11);
        this.f9547a = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(this);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i12);
        this.f9548b = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(this);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f9550d = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f9551e = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
    }

    public void a() {
        startAnimation(this.f9548b);
    }

    public final boolean b() {
        Animation animation = getAnimation();
        return animation != null ? this.f9547a == animation : getVisibility() == 0;
    }

    public void c() {
        this.f9549c.startAnimation(this.f9551e);
    }

    public void d() {
        this.f9549c.startAnimation(this.f9550d);
    }

    public void e() {
        this.f9549c.clearAnimation();
        startAnimation(this.f9547a);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation == this.f9548b) {
            this.f9549c.clearAnimation();
            setVisibility(8);
        } else if (animation == this.f9547a) {
            setVisibility(0);
        }
        clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        setVisibility(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }
}
