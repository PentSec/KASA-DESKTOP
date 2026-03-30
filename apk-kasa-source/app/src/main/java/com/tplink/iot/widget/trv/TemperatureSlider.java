package com.tplink.iot.widget.trv;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import u00.a;

/* JADX INFO: compiled from: TemperatureSlider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u00013B'\b\u0007\u0012\u0006\u0010k\u001a\u00020j\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l\u0012\b\b\u0002\u0010n\u001a\u00020\f¢\u0006\u0004\bo\u0010pJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0014J0\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0014J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\tH\u0016J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0017J\b\u0010$\u001a\u00020\u0003H\u0016J\u0006\u0010%\u001a\u00020\fJ\u0006\u0010&\u001a\u00020\fJ\u0006\u0010'\u001a\u00020\fJ\u0006\u0010(\u001a\u00020\fJ\u0006\u0010)\u001a\u00020\fJ\u0016\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\fJ\u0010\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-J\u0018\u00101\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u00100\u001a\u00020\tJ\u0010\u00102\u001a\u00020\u00062\b\b\u0002\u00100\u001a\u00020\tR\u0014\u00105\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00109\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104R\u0014\u0010;\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010LR\u0016\u0010N\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010LR\u0014\u0010P\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010LR\u0016\u0010Q\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010LR\u0016\u0010R\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010T\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00104R\u0016\u0010[\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00104R\u0018\u0010^\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010SR\u0016\u0010b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00104R\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u00020\u0003*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006q"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSlider;", "Landroid/widget/FrameLayout;", "Lu00/a$a;", "", "g", "deltaPercent", "Lpf0/j;", "r", "o", "", "onStop", "h", "", "j", "value", "k", "f", "Landroid/animation/ValueAnimator;", "l", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setEnabled", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "getCurrentRawFactor", "getProgress", "getMaxProgress", "getMinProgress", "getMaxValue", "getMinValue", "minVal", "maxVal", "s", "Lcom/tplink/iot/widget/trv/TemperatureSlider$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSliderChangeListener", "anim", "setProgressFromValue", "q", "a", "F", "mMaxWidth", "b", "mMinHeight", "c", "mMaxHeight", "d", "mCornerRadius", "Landroid/graphics/drawable/GradientDrawable;", "e", "Lpf0/f;", "getMBgGradientDrawable", "()Landroid/graphics/drawable/GradientDrawable;", "mBgGradientDrawable", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mRoundRectF", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "mRoundRectPath", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "mSliderPaint", "I", "mMinValue", "mMaxValue", "p", "mMinProgress", "mMaxProgress", "mProgress", "Z", "mOffFlag", "v", "Lcom/tplink/iot/widget/trv/TemperatureSlider$a;", "mSliderChangeListener", "w", "mLastTouchY", "x", "mSlidePercent", "y", "Landroid/animation/ValueAnimator;", "mSliderAnimator", "z", "mIsSliding", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mRawPercentWhenSliding", "Lu00/b;", "B", "Lu00/b;", "mElasticScaleEffectHelper", "n", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureSlider extends FrameLayout implements a.InterfaceC0742a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float mRawPercentWhenSliding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final u00.b mElasticScaleEffectHelper;
    public Map<Integer, View> H;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mMinHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float mCornerRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBgGradientDrawable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final RectF mRoundRectF;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Path mRoundRectPath;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mSliderPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mMinValue;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mMaxValue;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mMinProgress;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mMaxProgress;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mProgress;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean mOffFlag;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private a mSliderChangeListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private float mLastTouchY;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float mSlidePercent;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator mSliderAnimator;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSliding;

    /* JADX INFO: compiled from: TemperatureSlider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSlider$a;", "", "", NotificationCompat.CATEGORY_PROGRESS, "value", "Lpf0/j;", "B9", "f3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void B9(int i11, int i12);

        void f3(int i11, int i12);
    }

    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t¸\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
            TemperatureSlider.this.mSlidePercent = 0.0f;
            TemperatureSlider temperatureSlider = TemperatureSlider.this;
            temperatureSlider.mProgress = temperatureSlider.mMinProgress;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.j.h(animator, "animator");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSlider(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final float f() {
        int i11 = this.mProgress;
        int i12 = this.mMinProgress;
        float f11 = (i11 - i12) / (this.mMaxProgress - i12);
        this.mSlidePercent = f11;
        return f11;
    }

    private final float g() {
        return (1.0f - this.mSlidePercent) * getHeight();
    }

    private final GradientDrawable getMBgGradientDrawable() {
        return (GradientDrawable) this.mBgGradientDrawable.getValue();
    }

    private final void h(boolean z11) {
        a aVar;
        a aVar2 = this.mSliderChangeListener;
        if (aVar2 != null) {
            aVar2.B9(this.mProgress, j());
        }
        if (!z11 || (aVar = this.mSliderChangeListener) == null) {
            return;
        }
        aVar.f3(this.mProgress, j());
    }

    static /* synthetic */ void i(TemperatureSlider temperatureSlider, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        temperatureSlider.h(z11);
    }

    private final int j() {
        return this.mOffFlag ? (this.mProgress + this.mMinValue) - 1 : this.mProgress + this.mMinValue;
    }

    private final int k(int value) {
        return this.mOffFlag ? (value - this.mMinValue) + 1 : value - this.mMinValue;
    }

    private final ValueAnimator l() {
        ValueAnimator valueAnimator = this.mSliderAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator ensureSliderAnimator$lambda$6 = ValueAnimator.ofFloat(this.mSlidePercent, 0.0f);
        ensureSliderAnimator$lambda$6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.widget.trv.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TemperatureSlider.m(this.f63884a, valueAnimator2);
            }
        });
        kotlin.jvm.internal.j.g(ensureSliderAnimator$lambda$6, "ensureSliderAnimator$lambda$6");
        ensureSliderAnimator$lambda$6.addListener(new b());
        ensureSliderAnimator$lambda$6.setDuration(200L);
        this.mSliderAnimator = ensureSliderAnimator$lambda$6;
        kotlin.jvm.internal.j.g(ensureSliderAnimator$lambda$6, "ofFloat(mSlidePercent, 0…ator = this\n            }");
        return ensureSliderAnimator$lambda$6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(TemperatureSlider this$0, ValueAnimator it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mSlidePercent = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final float n(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final void o() {
        int i11 = this.mProgress;
        float f11 = i11 == this.mMinProgress ? 0.0f : i11 == this.mMaxProgress ? 1.0f : this.mSlidePercent;
        this.mSlidePercent = f11;
        this.mRawPercentWhenSliding = f11;
        invalidate();
        h(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(TemperatureSlider this$0, ValueAnimator it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mSlidePercent = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final void r(float f11) {
        float f12 = this.mRawPercentWhenSliding + f11;
        this.mRawPercentWhenSliding = f12;
        float fMin = Math.min(Math.max(0.0f, f12), 1.0f);
        this.mSlidePercent = fMin;
        this.mProgress = ag0.c.b(fMin * (this.mMaxProgress - this.mMinProgress));
        invalidate();
        i(this, false, 1, null);
    }

    public static /* synthetic */ void setProgressFromValue$default(TemperatureSlider temperatureSlider, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        temperatureSlider.setProgressFromValue(i11, z11);
    }

    @Override // u00.a.InterfaceC0742a
    /* JADX INFO: renamed from: getCurrentRawFactor, reason: from getter */
    public float getMRawPercentWhenSliding() {
        return this.mRawPercentWhenSliding;
    }

    @Override // u00.a.InterfaceC0742a
    public float getLowerLimitFactor() {
        return a.InterfaceC0742a.C0743a.a(this);
    }

    @Override // u00.a.InterfaceC0742a
    public float getMaxEffectFactor() {
        return a.InterfaceC0742a.C0743a.b(this);
    }

    /* JADX INFO: renamed from: getMaxProgress, reason: from getter */
    public final int getMMaxProgress() {
        return this.mMaxProgress;
    }

    /* JADX INFO: renamed from: getMaxValue, reason: from getter */
    public final int getMMaxValue() {
        return this.mMaxValue;
    }

    /* JADX INFO: renamed from: getMinProgress, reason: from getter */
    public final int getMMinProgress() {
        return this.mMinProgress;
    }

    /* JADX INFO: renamed from: getMinValue, reason: from getter */
    public final int getMMinValue() {
        return this.mMinValue;
    }

    /* JADX INFO: renamed from: getProgress, reason: from getter */
    public final int getMProgress() {
        return this.mProgress;
    }

    @Override // u00.a.InterfaceC0742a
    public float getUpperLimitFactor() {
        return a.InterfaceC0742a.C0743a.c(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        canvas.clipPath(this.mRoundRectPath);
        getMBgGradientDrawable().draw(canvas);
        canvas.drawRect(0.0f, g(), getWidth(), getHeight(), this.mSliderPaint);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.mRoundRectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.mRoundRectPath.reset();
        Path path = this.mRoundRectPath;
        RectF rectF = this.mRoundRectF;
        float f11 = this.mCornerRadius;
        path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(Math.min(getMeasuredWidth(), (int) this.mMaxWidth), Math.max((int) this.mMinHeight, Math.min(getMeasuredHeight(), (int) this.mMaxHeight)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.j.h(r5, r0)
            boolean r0 = r4.isEnabled()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            int r0 = r5.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L46
            if (r0 == r2) goto L36
            r3 = 2
            if (r0 == r3) goto L1d
            r3 = 3
            if (r0 == r3) goto L36
            goto L59
        L1d:
            r4.mIsSliding = r2
            float r0 = r4.mLastTouchY
            float r1 = r5.getY()
            float r0 = r0 - r1
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            r4.r(r0)
            float r0 = r5.getY()
            r4.mLastTouchY = r0
            goto L59
        L36:
            r4.mIsSliding = r1
            r0 = 0
            r4.mLastTouchY = r0
            r4.o()
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L59
        L46:
            r4.mIsSliding = r2
            float r0 = r5.getY()
            r4.mLastTouchY = r0
            float r0 = r4.mSlidePercent
            r4.mRawPercentWhenSliding = r0
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L59:
            u00.b r0 = r4.mElasticScaleEffectHelper
            r0.e(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.trv.TemperatureSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void q(boolean z11) {
        if (z11) {
            ValueAnimator valueAnimatorL = l();
            valueAnimatorL.setFloatValues(this.mSlidePercent, 0.0f);
            valueAnimatorL.start();
        } else {
            ValueAnimator valueAnimator = this.mSliderAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.mSlidePercent = 0.0f;
            this.mProgress = this.mMinProgress;
            invalidate();
        }
    }

    public final void s(int i11, int i12) {
        if (i11 > i12) {
            return;
        }
        this.mMinValue = i11;
        this.mMaxValue = i12;
        this.mMaxProgress = this.mOffFlag ? (i12 - i11) + 1 : i12 - i11;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        setAlpha(z11 ? 1.0f : 0.6f);
    }

    public final void setOnSliderChangeListener(a aVar) {
        this.mSliderChangeListener = aVar;
    }

    public final void setProgressFromValue(int i11, boolean z11) {
        if (this.mIsSliding) {
            return;
        }
        if (i11 <= this.mMaxValue && this.mMinValue <= i11) {
            this.mProgress = k(i11);
            if (!z11) {
                f();
                invalidate();
            } else {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mSlidePercent, f());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.widget.trv.w
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        TemperatureSlider.p(this.f63885a, valueAnimator);
                    }
                });
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureSlider(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.H = new LinkedHashMap();
        this.mMaxWidth = n(BR.onBoardingViewModel);
        this.mMinHeight = n(200);
        this.mMaxHeight = n(360);
        this.mCornerRadius = n(16);
        this.mBgGradientDrawable = kotlin.b.b(new yf0.a<GradientDrawable>() { // from class: com.tplink.iot.widget.trv.TemperatureSlider$mBgGradientDrawable$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final GradientDrawable invoke() {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{335544320, 503316480});
                TemperatureSlider temperatureSlider = this.this$0;
                gradientDrawable.setBounds(0, 0, temperatureSlider.getWidth(), temperatureSlider.getHeight());
                return gradientDrawable;
            }
        });
        this.mRoundRectF = new RectF();
        this.mRoundRectPath = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        this.mSliderPaint = paint;
        this.mOffFlag = true;
        this.mRawPercentWhenSliding = this.mSlidePercent;
        this.mElasticScaleEffectHelper = new u00.b(this, this, null, 4, null);
        setWillNotDraw(false);
        s(5, 30);
    }

    public /* synthetic */ TemperatureSlider(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
