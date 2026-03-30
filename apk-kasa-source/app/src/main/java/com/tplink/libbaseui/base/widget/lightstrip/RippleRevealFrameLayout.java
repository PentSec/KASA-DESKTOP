package com.tplink.libbaseui.base.widget.lightstrip;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RippleRevealFrameLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010-\u001a\u00020,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u0013H\u0014R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0016\u0010'\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u001c\u0010+\u001a\n )*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*¨\u00064"}, d2 = {"Lcom/tplink/libbaseui/base/widget/lightstrip/RippleRevealFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Landroid/animation/Animator$AnimatorListener;", "", "start", "end", "Lpf0/j;", "e", "fraction", "setRevealFraction", "Landroid/animation/ValueAnimator;", "animation", "onAnimationUpdate", "Landroid/animation/Animator;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "onAnimationCancel", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "setAnimDuration", "c", "d", "a", "b", "Landroid/graphics/Canvas;", "canvas", "Landroid/view/View;", "child", "drawingTime", "", "drawChild", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "mRipplePath", "F", "mRevealFraction", "Z", "mRunning", "mRevealing", "kotlin.jvm.PlatformType", "Landroid/animation/ValueAnimator;", "mValueAnimator", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RippleRevealFrameLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Path mRipplePath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mRevealFraction;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mRunning;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mRevealing;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ValueAnimator mValueAnimator;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f65198f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RippleRevealFrameLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void e(float f11, float f12) {
        if (this.mRunning) {
            this.mValueAnimator.reverse();
        } else {
            this.mValueAnimator.setFloatValues(f11, f12);
            this.mValueAnimator.start();
        }
    }

    private final void setRevealFraction(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.mRevealFraction = f11;
        setAlpha(f11);
        invalidate();
    }

    public final void a() {
        if (this.mRevealing) {
            this.mRevealing = false;
            e(1.0f, 0.0f);
        }
    }

    public final void b() {
        this.mRevealing = false;
        setRevealFraction(0.0f);
    }

    public final void c() {
        if (this.mRevealing) {
            return;
        }
        this.mRevealing = true;
        e(0.0f, 1.0f);
    }

    public final void d() {
        this.mRevealing = true;
        setRevealFraction(1.0f);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        j.h(canvas, "canvas");
        if (!this.mRunning) {
            return super.drawChild(canvas, child, drawingTime);
        }
        float height = getHeight() * (1.0f - this.mRevealFraction);
        Path path = this.mRipplePath;
        path.reset();
        path.moveTo(0.0f, getHeight());
        path.lineTo(0.0f, height);
        path.rCubicTo(0.0f, 0.0f, getWidth() / 2.0f, -150.0f, getWidth(), 0.0f);
        path.lineTo(getWidth(), getHeight());
        path.lineTo(0.0f, getHeight());
        canvas.save();
        canvas.clipPath(this.mRipplePath);
        boolean zDrawChild = super.drawChild(canvas, child, drawingTime);
        canvas.restore();
        return zDrawChild;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        j.h(animation, "animation");
        this.mRunning = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        j.h(animation, "animation");
        this.mRunning = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        j.h(animation, "animation");
        this.mRunning = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        j.h(animation, "animation");
        this.mRunning = true;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        j.h(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        setRevealFraction(((Float) animatedValue).floatValue());
    }

    public final void setAnimDuration(long j11) {
        this.mValueAnimator.setDuration(j11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RippleRevealFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RippleRevealFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f65198f = new LinkedHashMap();
        this.mRipplePath = new Path();
        this.mRevealFraction = 1.0f;
        this.mRevealing = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(this);
        valueAnimatorOfFloat.addListener(this);
        this.mValueAnimator = valueAnimatorOfFloat;
    }

    public /* synthetic */ RippleRevealFrameLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
