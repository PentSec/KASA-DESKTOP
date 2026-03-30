package com.tplink.iot.kasadevices.kasaswitch.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.p;

/* JADX INFO: compiled from: MinLightLevelAdjustView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001)B'\b\u0007\u0012\u0006\u0010j\u001a\u00020i\u0012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010k\u0012\b\b\u0002\u0010m\u001a\u00020\u0002¢\u0006\u0004\bn\u0010oJ2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\nH\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J0\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0014J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0017J\u0006\u0010#\u001a\u00020\u0002J\u0018\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010J\u000e\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*R\u0014\u0010.\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u00100\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00106R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u0014\u0010:\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00106R\u0014\u0010C\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010BR\u0014\u0010G\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bF\u0010*R\u0014\u0010I\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u0010*R\u0014\u0010K\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010*R\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bP\u0010BR\u0014\u0010S\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010BR\u0014\u0010U\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bT\u0010BR\u0016\u0010W\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010BR\u0016\u0010Z\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010YR\u0016\u0010]\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010*R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010*\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u00020\b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010g¨\u0006p"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/widget/MinLightLevelAdjustView;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "d", "", "deltaPercent", "Lpf0/j;", "h", "g", "mSlidePercent", "b", "endPercent", "", "anim", "i", "e", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "getBrightness", DefaultStatesBean.KEY_BRIGHTNESS, "setBrightness", "Lcom/tplink/iot/kasadevices/kasaswitch/widget/MinLightLevelAdjustView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBrightnessChangeListener", "a", "F", "mMaxWidth", "mMinHeight", "c", "mMaxHeight", "mInnerCornerRadius", "mIndicatorLineWidth", "Landroid/graphics/RectF;", "f", "Landroid/graphics/RectF;", "mBgRect", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mBgPaint", "mContainerPaint", "k", "mSliderPathRect", "Landroid/graphics/Path;", "o", "Landroid/graphics/Path;", "mSliderPath", "p", "mSliderIndicatorPaint", "q", "I", "mSliderColor", "r", "mIndicatorColor", "s", "mMinPercent", "v", "mMaxPercent", "w", "mLevelPercent", "", "x", "Ljava/util/List;", "mLevelList", "y", "mMinBrightness", "z", "mMaxBrightness", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mTotalBrightness", "B", "mBrightness", "H", "Z", "mIsClose", "mIsSliding", "L", "mLastTouchY", "M", "getMSlidePercent", "()F", "setMSlidePercent", "(F)V", "Landroid/animation/ValueAnimator;", "P", "Landroid/animation/ValueAnimator;", "mAnimator", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MinLightLevelAdjustView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final int mTotalBrightness;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int mBrightness;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean mIsClose;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean mIsSliding;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private float mLastTouchY;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private float mSlidePercent;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private ValueAnimator mAnimator;
    public Map<Integer, View> Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mMinHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float mInnerCornerRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float mIndicatorLineWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final RectF mBgRect;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Paint mBgPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint mContainerPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RectF mSliderPathRect;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Path mSliderPath;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Paint mSliderIndicatorPaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mSliderColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mIndicatorColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final float mMinPercent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final float mMaxPercent;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final float mLevelPercent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private List<Integer> mLevelList;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final int mMinBrightness;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final int mMaxBrightness;

    /* JADX INFO: compiled from: MinLightLevelAdjustView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/widget/MinLightLevelAdjustView$a;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinLightLevelAdjustView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final float b(float mSlidePercent) {
        float f11;
        float f12;
        float f13 = this.mTotalBrightness * mSlidePercent;
        int i11 = 0;
        for (Object obj : this.mLevelList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            int iIntValue = ((Number) obj).intValue();
            float f14 = iIntValue;
            if (f14 == f13) {
                return this.mLevelPercent * i11 * this.mMaxPercent;
            }
            if (f14 > f13 && i11 > 0) {
                int i13 = i11 - 1;
                if (Math.abs(f14 - f13) > Math.abs(f13 - this.mLevelList.get(i13).intValue())) {
                    this.mBrightness = this.mLevelList.get(i13).intValue();
                    f11 = this.mLevelPercent * i13;
                    f12 = this.mMaxPercent;
                } else {
                    this.mBrightness = iIntValue;
                    f11 = this.mLevelPercent * i11;
                    f12 = this.mMaxPercent;
                }
                return f11 * f12;
            }
            i11 = i12;
        }
        return mSlidePercent;
    }

    private final float c(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final int d(int i11, int i12, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i11 : size : pVar.mo6invoke(Integer.valueOf(i11), Integer.valueOf(size)).intValue();
    }

    private final void e() {
        if (this.mAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300L);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.widget.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    MinLightLevelAdjustView.f(this.f43141a, valueAnimator2);
                }
            });
            this.mAnimator = valueAnimator;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(MinLightLevelAdjustView this$0, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mSlidePercent = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final void g() {
        float f11 = this.mSlidePercent;
        float fB = this.mMaxPercent;
        if (f11 >= fB) {
            this.mBrightness = this.mMaxBrightness;
        } else {
            fB = this.mMinPercent;
            if (f11 <= fB) {
                this.mBrightness = this.mMinBrightness;
            } else {
                fB = b(f11);
            }
        }
        this.mSlidePercent = fB;
        invalidate();
    }

    private final void h(float f11) {
        this.mSlidePercent = Math.min(Math.max(this.mMinPercent, this.mSlidePercent + f11), this.mMaxPercent);
        invalidate();
    }

    private final void i(float f11, boolean z11) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z11) {
            this.mSlidePercent = f11;
            invalidate();
            return;
        }
        e();
        ValueAnimator valueAnimator2 = this.mAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.setFloatValues(this.mSlidePercent, f11);
            valueAnimator2.start();
        }
    }

    public static /* synthetic */ void setBrightness$default(MinLightLevelAdjustView minLightLevelAdjustView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        minLightLevelAdjustView.setBrightness(i11, z11);
    }

    /* JADX INFO: renamed from: getBrightness, reason: from getter */
    public final int getMBrightness() {
        return this.mBrightness;
    }

    public final float getMSlidePercent() {
        return this.mSlidePercent;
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
        float height = getHeight() * (1.0f - this.mSlidePercent);
        canvas.clipPath(this.mSliderPath);
        canvas.drawRect(0.0f, height, getWidth(), getHeight(), this.mSliderIndicatorPaint);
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
        setMeasuredDimension(d((int) this.mMaxWidth, i11, MinLightLevelAdjustView$onMeasure$widthSize$1.INSTANCE), Math.max(Math.min(d((int) this.mMinHeight, i12, MinLightLevelAdjustView$onMeasure$heightSize$1.INSTANCE), (int) this.mMaxHeight), (int) this.mMinHeight));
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
            if (r0 == 0) goto L3f
            if (r0 == r2) goto L36
            r3 = 2
            if (r0 == r3) goto L1d
            r5 = 3
            if (r0 == r5) goto L36
            goto L50
        L1d:
            r4.mIsSliding = r2
            float r0 = r4.mLastTouchY
            float r1 = r5.getY()
            float r0 = r0 - r1
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            r4.h(r0)
            float r5 = r5.getY()
            r4.mLastTouchY = r5
            goto L50
        L36:
            r4.mIsSliding = r1
            r5 = 0
            r4.mLastTouchY = r5
            r4.g()
            goto L50
        L3f:
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r4.mIsClose = r1
            r4.mIsSliding = r2
            float r5 = r5.getY()
            r4.mLastTouchY = r5
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.widget.MinLightLevelAdjustView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBrightness(int i11, boolean z11) {
        if (this.mIsSliding) {
            return;
        }
        int iMax = Math.max(this.mMinBrightness, Math.min(i11, this.mMaxBrightness));
        this.mBrightness = iMax;
        float fMax = Math.max(this.mMinPercent, Math.min(iMax / this.mTotalBrightness, this.mMaxPercent));
        setEnabled(true);
        this.mIsClose = false;
        i(fMax, z11);
    }

    public final void setMSlidePercent(float f11) {
        this.mSlidePercent = f11;
    }

    public final void setOnBrightnessChangeListener(a listener) {
        j.h(listener, "listener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinLightLevelAdjustView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinLightLevelAdjustView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.Q = new LinkedHashMap();
        this.mMaxWidth = c(BR.onBoardingViewModel);
        this.mMinHeight = c(240);
        this.mMaxHeight = c(360);
        this.mInnerCornerRadius = c(12);
        float fC = c(4);
        this.mIndicatorLineWidth = fC;
        this.mBgRect = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-21811);
        this.mBgPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(339626587);
        this.mContainerPaint = paint2;
        this.mSliderPathRect = new RectF();
        this.mSliderPath = new Path();
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setStrokeWidth(fC);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        this.mSliderIndicatorPaint = paint3;
        this.mSliderColor = -7532;
        this.mIndicatorColor = ViewCompat.MEASURED_STATE_MASK;
        this.mMinPercent = 0.01f;
        this.mMaxPercent = 0.8f;
        this.mLevelPercent = 0.05263158f;
        this.mLevelList = new ArrayList();
        this.mMinBrightness = 1;
        this.mMaxBrightness = 80;
        this.mTotalBrightness = 100;
        this.mBrightness = 1;
        this.mSlidePercent = 0.5f;
        for (int i12 = 0; i12 < 20; i12++) {
            if (i12 == 0) {
                this.mLevelList.add(1);
            } else if (i12 != 19) {
                this.mLevelList.add(Integer.valueOf((int) (1 + (i12 * 4.1578946f))));
            } else {
                this.mLevelList.add(80);
            }
        }
    }

    public /* synthetic */ MinLightLevelAdjustView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
