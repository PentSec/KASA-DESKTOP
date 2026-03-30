package com.tplink.iot.devices.wifiswitch.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u00.a;
import yf0.p;

/* JADX INFO: compiled from: BrightnessControllerView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001,B'\b\u0007\u0012\u0006\u0010w\u001a\u00020v\u0012\n\b\u0002\u0010y\u001a\u0004\u0018\u00010x\u0012\b\b\u0002\u0010z\u001a\u00020\u0003¢\u0006\u0004\b{\u0010|J2\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0014J0\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0014J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0017J\b\u0010#\u001a\u00020\u000bH\u0016J\u0006\u0010$\u001a\u00020\u0003J\u0018\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\tJ\u0010\u0010'\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\tJ\u0010\u0010(\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\tJ\u000e\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)R\u0014\u0010.\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u00100\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010-R\u0014\u00102\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00103\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u00104\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u00106\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010D\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010;R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010?R\u0014\u0010M\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bN\u0010LR\u0014\u0010Q\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bP\u0010-R\u0014\u0010S\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010LR\u0014\u0010U\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bT\u0010LR\u0016\u0010W\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010LR\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010-R\u0016\u0010_\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010-R\u0018\u0010b\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010-R\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010p\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\bm\u0010-\u001a\u0004\bn\u0010oR\u001a\u0010s\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\bq\u0010-\u001a\u0004\br\u0010oR\u0018\u0010u\u001a\u00020\u000b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010t¨\u0006}"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView;", "Landroid/view/View;", "Lu00/a$a;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "e", "", "b", "", "deltaPercent", "Lpf0/j;", "i", "h", "endPercent", "anim", "k", "f", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "getCurrentRawFactor", "getBrightness", DefaultStatesBean.KEY_BRIGHTNESS, "setBrightness", "j", "c", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBrightnessChangeListener", "a", "F", "mMaxWidth", "mMinHeight", "mMaxHeight", "d", "mInnerCornerRadius", "mIndicatorWidth", "mIndicatorTop", "g", "mIndicatorLineWidth", "Landroid/graphics/PorterDuffXfermode;", "Landroid/graphics/PorterDuffXfermode;", "mXfermode", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mBgRect", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "mBgPaint", "p", "mContainerPaint", "q", "mSliderPathRect", "Landroid/graphics/Path;", "r", "Landroid/graphics/Path;", "mSliderPath", "s", "mSliderIndicatorPaint", "v", "I", "mSliderColor", "w", "mIndicatorColor", "x", "mMinPercent", "y", "mMinBrightness", "z", "mMaxBrightness", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mBrightness", "B", "Z", "mIsClose", "H", "mIsSliding", "mLastTouchY", "L", "mSlidePercent", "M", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView$a;", "mListener", "Landroid/animation/ValueAnimator;", "P", "Landroid/animation/ValueAnimator;", "mAnimator", "Q", "mRawPercentWhenSliding", "Lu00/b;", ExifInterface.LONGITUDE_WEST, "Lu00/b;", "mElasticScaleEffectHelper", "p0", "getMaxEffectFactor", "()F", "maxEffectFactor", "b1", "getLowerLimitFactor", "lowerLimitFactor", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BrightnessControllerView extends View implements a.InterfaceC0742a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int mBrightness;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean mIsClose;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean mIsSliding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private float mLastTouchY;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private float mSlidePercent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private a mListener;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private ValueAnimator mAnimator;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private float mRawPercentWhenSliding;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final u00.b mElasticScaleEffectHelper;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mMinHeight;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final float lowerLimitFactor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float mInnerCornerRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float mIndicatorWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float mIndicatorTop;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float mIndicatorLineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final PorterDuffXfermode mXfermode;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f42046i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RectF mBgRect;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint mBgPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Paint mContainerPaint;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final float maxEffectFactor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final RectF mSliderPathRect;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Path mSliderPath;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Paint mSliderIndicatorPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mSliderColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mIndicatorColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final float mMinPercent;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int mMinBrightness;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final int mMaxBrightness;

    /* JADX INFO: compiled from: BrightnessControllerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerView$a;", "", "", DefaultStatesBean.KEY_BRIGHTNESS, "Lpf0/j;", "c", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();

        void c(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrightnessControllerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final boolean b() {
        return ((float) getHeight()) * this.mSlidePercent >= this.mIndicatorLineWidth + (this.mIndicatorTop * 2.0f);
    }

    private final float d(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final int e(int i11, int i12, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i11 : size : pVar.mo6invoke(Integer.valueOf(i11), Integer.valueOf(size)).intValue();
    }

    private final void f() {
        if (this.mAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300L);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.devices.wifiswitch.widget.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    BrightnessControllerView.g(this.f42091a, valueAnimator2);
                }
            });
            this.mAnimator = valueAnimator;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(BrightnessControllerView this$0, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mSlidePercent = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final void h() {
        int i11 = this.mBrightness;
        float f11 = i11 == this.mMinBrightness ? this.mMinPercent : i11 == this.mMaxBrightness ? 1.0f : this.mSlidePercent;
        this.mSlidePercent = f11;
        this.mRawPercentWhenSliding = f11;
        invalidate();
    }

    private final void i(float f11) {
        float f12 = this.mRawPercentWhenSliding + f11;
        this.mRawPercentWhenSliding = f12;
        float fMin = Math.min(Math.max(this.mMinPercent, f12), 1.0f);
        this.mSlidePercent = fMin;
        int i11 = (int) (fMin * this.mMaxBrightness);
        this.mBrightness = i11;
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.c(i11);
        }
        invalidate();
    }

    private final void k(float f11, boolean z11) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z11) {
            this.mSlidePercent = f11;
            invalidate();
            return;
        }
        f();
        ValueAnimator valueAnimator2 = this.mAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.setFloatValues(this.mSlidePercent, f11);
            valueAnimator2.start();
        }
    }

    public static /* synthetic */ void setBrightness$default(BrightnessControllerView brightnessControllerView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        brightnessControllerView.setBrightness(i11, z11);
    }

    public final void c(boolean z11) {
        setEnabled(false);
        this.mIsClose = true;
        j(z11);
    }

    /* JADX INFO: renamed from: getBrightness, reason: from getter */
    public final int getMBrightness() {
        return this.mBrightness;
    }

    @Override // u00.a.InterfaceC0742a
    /* JADX INFO: renamed from: getCurrentRawFactor, reason: from getter */
    public float getMRawPercentWhenSliding() {
        return this.mRawPercentWhenSliding;
    }

    @Override // u00.a.InterfaceC0742a
    public float getLowerLimitFactor() {
        return this.lowerLimitFactor;
    }

    @Override // u00.a.InterfaceC0742a
    public float getMaxEffectFactor() {
        return this.maxEffectFactor;
    }

    @Override // u00.a.InterfaceC0742a
    public float getUpperLimitFactor() {
        return a.InterfaceC0742a.C0743a.c(this);
    }

    public final void j(boolean z11) {
        this.mBrightness = 0;
        k(0.0f, z11);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        super.onDraw(canvas);
        this.mBgRect.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.mBgRect;
        float f11 = this.mInnerCornerRadius;
        canvas.drawRoundRect(rectF, f11, f11, this.mContainerPaint);
        int iSaveLayer = canvas.saveLayer(null, null, 31);
        this.mSliderIndicatorPaint.setColor(this.mSliderColor);
        this.mSliderIndicatorPaint.setStrokeWidth(0.0f);
        float height = getHeight() * (1.0f - this.mSlidePercent);
        canvas.clipPath(this.mSliderPath);
        canvas.drawRect(0.0f, height, getWidth(), getHeight(), this.mSliderIndicatorPaint);
        if (b()) {
            this.mSliderIndicatorPaint.setColor(this.mIndicatorColor);
            this.mSliderIndicatorPaint.setStrokeWidth(this.mIndicatorLineWidth);
            this.mSliderIndicatorPaint.setXfermode(this.mXfermode);
            float width = getWidth();
            float f12 = this.mIndicatorWidth;
            float f13 = (width - f12) / 2.0f;
            float f14 = height + this.mIndicatorTop + (this.mIndicatorLineWidth / 2.0f);
            canvas.drawLine(f13, f14, f13 + f12, f14, this.mSliderIndicatorPaint);
            this.mSliderIndicatorPaint.setXfermode(null);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.mSliderPathRect.set(0.0f, 0.0f, getWidth(), getHeight());
        this.mSliderPath.reset();
        Path path = this.mSliderPath;
        RectF rectF = this.mSliderPathRect;
        float f11 = this.mInnerCornerRadius;
        path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        setMeasuredDimension(e((int) this.mMaxWidth, i11, BrightnessControllerView$onMeasure$widthSize$1.INSTANCE), Math.max(Math.min(e((int) this.mMinHeight, i12, BrightnessControllerView$onMeasure$heightSize$1.INSTANCE), (int) this.mMaxHeight), (int) this.mMinHeight));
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
            goto L62
        L1d:
            r4.mIsSliding = r2
            float r0 = r4.mLastTouchY
            float r1 = r5.getY()
            float r0 = r0 - r1
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            r4.i(r0)
            float r0 = r5.getY()
            r4.mLastTouchY = r0
            goto L62
        L36:
            r4.mIsSliding = r1
            r0 = 0
            r4.mLastTouchY = r0
            r4.h()
            com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView$a r0 = r4.mListener
            if (r0 == 0) goto L62
            r0.b()
            goto L62
        L46:
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r4.mIsClose = r1
            r4.mIsSliding = r2
            float r0 = r5.getY()
            r4.mLastTouchY = r0
            com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView$a r0 = r4.mListener
            if (r0 == 0) goto L5e
            r0.a()
        L5e:
            float r0 = r4.mSlidePercent
            r4.mRawPercentWhenSliding = r0
        L62:
            u00.b r0 = r4.mElasticScaleEffectHelper
            r0.e(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBrightness(int i11, boolean z11) {
        if (this.mIsSliding) {
            return;
        }
        int iMax = Math.max(this.mMinBrightness, Math.min(i11, this.mMaxBrightness));
        this.mBrightness = iMax;
        float fMax = Math.max(this.mMinPercent, Math.min(iMax / this.mMaxBrightness, 1.0f));
        setEnabled(true);
        this.mIsClose = false;
        k(fMax, z11);
    }

    public final void setOnBrightnessChangeListener(a listener) {
        j.h(listener, "listener");
        this.mListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrightnessControllerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessControllerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f42046i1 = new LinkedHashMap();
        this.mMaxWidth = d(BR.onBoardingViewModel);
        this.mMinHeight = d(240);
        this.mMaxHeight = d(360);
        this.mInnerCornerRadius = d(18);
        this.mIndicatorWidth = d(28);
        this.mIndicatorTop = d(4);
        float fD = d(4);
        this.mIndicatorLineWidth = fD;
        this.mXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.mBgRect = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-21811);
        this.mBgPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(335544320);
        this.mContainerPaint = paint2;
        this.mSliderPathRect = new RectF();
        this.mSliderPath = new Path();
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeWidth(fD);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        this.mSliderIndicatorPaint = paint3;
        this.mSliderColor = -1;
        this.mIndicatorColor = ViewCompat.MEASURED_STATE_MASK;
        this.mMinPercent = 0.01f;
        this.mMinBrightness = 1;
        this.mMaxBrightness = 100;
        this.mBrightness = 1;
        this.mSlidePercent = 0.5f;
        this.mRawPercentWhenSliding = 0.5f;
        this.mElasticScaleEffectHelper = new u00.b(this, this, null, 4, null);
        this.maxEffectFactor = 0.8f;
        this.lowerLimitFactor = 0.01f;
    }

    public /* synthetic */ BrightnessControllerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
