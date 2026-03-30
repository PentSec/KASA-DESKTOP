package com.tplink.libbaseui.base.widget.lightstrip;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.databinding.LayoutLightStripDetailBgBinding;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import rz.g;

/* JADX INFO: compiled from: LightStripDetailBgLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\n¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u001c\u0010 \u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0016\u0010#\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgLayout;", "Landroid/widget/FrameLayout;", "", "on", "Lpf0/j;", "e", "", AppEnvironment.ALPHA, "c", "", "", "colors", "f", DefaultStatesBean.KEY_BRIGHTNESS, "setStatusAndBrightness", "Landroid/view/View;", "view", "b", "Lcom/tplink/libbaseui/databinding/LayoutLightStripDetailBgBinding;", "a", "Lcom/tplink/libbaseui/databinding/LayoutLightStripDetailBgBinding;", "mBinding", "Lcom/tplink/libbaseui/base/widget/lightstrip/RippleRevealFrameLayout;", "Lcom/tplink/libbaseui/base/widget/lightstrip/RippleRevealFrameLayout;", "mRippleLayout", "", "J", "mAnimDuration", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "d", "Landroid/animation/ValueAnimator;", "mAlphaAnimator", "Z", "mLastStatus", "mFirstIn", "", "g", "Ljava/util/List;", "mAlphaChangeableViews", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripDetailBgLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutLightStripDetailBgBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final RippleRevealFrameLayout mRippleLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long mAnimDuration;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ValueAnimator mAlphaAnimator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mLastStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mFirstIn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<View> mAlphaChangeableViews;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f65177i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void c(float f11) {
        this.mBinding.f65349b.setAlpha(1 - f11);
        Iterator<T> it = this.mAlphaChangeableViews.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LightStripDetailBgLayout this$0, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.c(((Float) animatedValue).floatValue());
    }

    private final void e(boolean z11) {
        if (this.mLastStatus != z11 || this.mFirstIn) {
            this.mLastStatus = z11;
            if (this.mFirstIn) {
                this.mFirstIn = false;
                RippleRevealFrameLayout rippleRevealFrameLayout = this.mRippleLayout;
                if (z11) {
                    rippleRevealFrameLayout.d();
                } else {
                    rippleRevealFrameLayout.b();
                }
                this.mBinding.f65349b.setAlpha(z11 ? 0.0f : 1.0f);
                return;
            }
            this.mAlphaAnimator.cancel();
            if (z11) {
                this.mRippleLayout.c();
                this.mAlphaAnimator.setFloatValues(0.0f, 1.0f);
                this.mAlphaAnimator.start();
            } else {
                this.mRippleLayout.a();
                this.mAlphaAnimator.setFloatValues(1.0f, 0.0f);
                this.mAlphaAnimator.start();
            }
        }
    }

    public final void b(View view) {
        j.h(view, "view");
        if (this.mAlphaChangeableViews.contains(view)) {
            return;
        }
        this.mAlphaChangeableViews.add(view);
    }

    public final void f(List<Integer> colors) {
        j.h(colors, "colors");
        this.mBinding.f65350c.b(colors);
    }

    public final void setStatusAndBrightness(boolean z11, int i11) {
        e(z11);
        if (z11) {
            this.mBinding.f65351d.setAlpha(1 - (i11 / 100.0f));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripDetailBgLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f65177i = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), g.layout_light_strip_detail_bg, this, true);
        j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…ip_detail_bg, this, true)");
        LayoutLightStripDetailBgBinding layoutLightStripDetailBgBinding = (LayoutLightStripDetailBgBinding) viewDataBindingInflate;
        this.mBinding = layoutLightStripDetailBgBinding;
        RippleRevealFrameLayout rippleRevealFrameLayout = layoutLightStripDetailBgBinding.f65348a;
        j.g(rippleRevealFrameLayout, "mBinding.bgRippleLayout");
        this.mRippleLayout = rippleRevealFrameLayout;
        this.mAnimDuration = 800L;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.libbaseui.base.widget.lightstrip.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LightStripDetailBgLayout.d(this.f65202a, valueAnimator);
            }
        });
        this.mAlphaAnimator = valueAnimatorOfFloat;
        this.mFirstIn = true;
        this.mAlphaChangeableViews = new ArrayList();
        rippleRevealFrameLayout.setAnimDuration(800L);
    }

    public /* synthetic */ LightStripDetailBgLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
