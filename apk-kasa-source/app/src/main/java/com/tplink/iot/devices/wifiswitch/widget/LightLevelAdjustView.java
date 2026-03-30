package com.tplink.iot.devices.wifiswitch.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pf0.h;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: LightLevelAdjustView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00019B.\b\u0007\u0012\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001\u0012\f\b\u0002\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001\u0012\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J2\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J3\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014*\b\u0012\u0004\u0012\u00020\u00030\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014H\u0082\u0002J-\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0014*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00142\u0006\u0010\u0017\u001a\u00020\u0002H\u0082\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J\u001a\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H\u0014J0\u0010(\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0014J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0014J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0017J\u000e\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0003J\u0006\u00101\u001a\u00020\u0003J\u001a\u00104\u001a\u00020\u000b2\b\b\u0003\u00102\u001a\u00020\u00032\b\b\u0003\u00103\u001a\u00020\u0003J\u0018\u00105\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u000eJ\u000e\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u000206R\u0014\u0010;\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010:R\u0014\u0010=\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0014\u0010?\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010:R\u0014\u0010@\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010:R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010ER\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ER\u0014\u0010I\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010BR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010ER\u0014\u0010P\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010OR\u0014\u0010R\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010T\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bS\u0010:R\u0014\u0010V\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\bU\u0010:R\u0014\u0010X\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010:R\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00030\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b\\\u0010OR\u0014\u0010_\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b^\u0010OR\u0014\u0010a\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b`\u0010OR\"\u0010g\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010:\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010k\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bh\u0010O\"\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010lR\u0016\u0010o\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010q\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010:R\u0018\u0010t\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010OR\u0014\u0010|\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b{\u0010OR\"\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0082\u0001\u001a\u00020\u0002*\u00020\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView;", "Landroid/view/View;", "", "", "m", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "i", "deltaPercent", "Lpf0/j;", "p", FirebaseAnalytics.Param.LEVEL, "", "isInListRange", "c", "percent", "e", "", "Lkotlin/Pair;", "pair", "g", "value", "f", DefaultStatesBean.KEY_BRIGHTNESS, "l", "n", "endPercent", "anim", "q", "j", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "increaseLevel", "b", "getBrightness", "min", "max", "setRange", "setBrightness", "Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBrightnessChangeListener", "a", "F", "mMaxWidth", "mMinHeight", "mMaxHeight", "d", "mInnerCornerRadius", "mIndicatorLineWidth", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mBgRect", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mBgPaint", "mContainerPaint", "k", "mSliderPathRect", "Landroid/graphics/Path;", "o", "Landroid/graphics/Path;", "mSliderPath", "mSliderIndicatorPaint", "I", "mSliderColor", "r", "mIndicatorColor", "s", "mMinPercent", "v", "mMaxPercent", "w", "mLevelPercent", "x", "Ljava/util/List;", "mLevelList", "y", "mMinBrightness", "z", "mMaxBrightness", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mTotalBrightness", "B", "getMSlidePercent", "()F", "setMSlidePercent", "(F)V", "mSlidePercent", "H", "setMBrightness", "(I)V", "mBrightness", "Z", "mIsClose", "L", "mIsSliding", "M", "mLastTouchY", "P", "Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", "mListener", "Landroid/animation/ValueAnimator;", "Q", "Landroid/animation/ValueAnimator;", "mAnimator", ExifInterface.LONGITUDE_WEST, "mCurrentLevelIndex", "p0", "step", "b1", "Lkotlin/Pair;", "constraintLevelIndexRange", "h", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightLevelAdjustView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final int mTotalBrightness;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float mSlidePercent;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int mBrightness;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean mIsClose;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean mIsSliding;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private float mLastTouchY;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private a mListener;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private ValueAnimator mAnimator;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private int mCurrentLevelIndex;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float mMinHeight;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private Pair<Integer, Integer> constraintLevelIndexRange;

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

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f42068i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RectF mSliderPathRect;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Path mSliderPath;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Paint mSliderIndicatorPaint;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final int step;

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

    /* JADX INFO: compiled from: LightLevelAdjustView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/widget/LightLevelAdjustView$a;", "", "", "percent", "Lpf0/j;", "c", "a", "", DefaultStatesBean.KEY_BRIGHTNESS, "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b(int i11, float f11);

        void c(float f11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightLevelAdjustView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final int c(int level, boolean isInListRange) {
        Pair<Integer, Integer> pairA = isInListRange ? h.a(0, Integer.valueOf(this.mLevelList.size() - 1)) : this.constraintLevelIndexRange;
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        return level >= iIntValue2 ? iIntValue2 : level <= iIntValue ? iIntValue : level;
    }

    static /* synthetic */ int d(LightLevelAdjustView lightLevelAdjustView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        return lightLevelAdjustView.c(i11, z11);
    }

    private final float e(float percent) {
        Pair<Float, Float> pairF = f(g(this.mLevelList, this.constraintLevelIndexRange), this.mMaxBrightness);
        float fFloatValue = pairF.component1().floatValue();
        float fFloatValue2 = pairF.component2().floatValue();
        return percent >= fFloatValue2 ? fFloatValue2 : percent <= fFloatValue ? fFloatValue : percent;
    }

    private final Pair<Float, Float> f(Pair<Integer, Integer> pair, float f11) {
        j.h(pair, "<this>");
        return h.a(Float.valueOf(pair.getFirst().floatValue() / f11), Float.valueOf(pair.getSecond().floatValue() / f11));
    }

    private final Pair<Integer, Integer> g(List<Integer> list, Pair<Integer, Integer> pair) {
        j.h(list, "<this>");
        return h.a(list.get(pair.getFirst().intValue()), list.get(pair.getSecond().intValue()));
    }

    private final float h(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final int i(int i11, int i12, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i11 : size : pVar.mo6invoke(Integer.valueOf(i11), Integer.valueOf(size)).intValue();
    }

    private final void j() {
        if (this.mAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300L);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.devices.wifiswitch.widget.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    LightLevelAdjustView.k(this.f42092a, valueAnimator2);
                }
            });
            this.mAnimator = valueAnimator;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(LightLevelAdjustView this$0, ValueAnimator it) {
        j.h(this$0, "this$0");
        j.h(it, "it");
        Object animatedValue = it.getAnimatedValue();
        j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mSlidePercent = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final void l(int i11) {
        setMBrightness(i11);
        this.mSlidePercent = this.mBrightness / this.mMaxBrightness;
        invalidate();
    }

    private final int m(float f11) {
        int i11 = (int) f11;
        return f11 > ((float) i11) ? i11 + 1 : i11;
    }

    private final int n(final int value, boolean isInListRange) {
        int iH = r.h(this.mLevelList, 0, 0, new l<Integer, Integer>() { // from class: com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView$searchIndex$searchResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Integer invoke(int i11) {
                int i12 = value;
                return Integer.valueOf(i11 > i12 ? 1 : i11 == i12 ? 0 : -1);
            }
        }, 3, null);
        if (iH < 0) {
            iH = -(iH + 1);
        }
        return c(iH, isInListRange);
    }

    static /* synthetic */ int o(LightLevelAdjustView lightLevelAdjustView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        return lightLevelAdjustView.n(i11, z11);
    }

    private final void p(float f11) {
        float fE = e(this.mSlidePercent + f11);
        this.mSlidePercent = fE;
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.c(fE);
        }
        invalidate();
    }

    private final void q(float f11, boolean z11) {
        ValueAnimator valueAnimator = this.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z11) {
            this.mSlidePercent = f11;
            invalidate();
            return;
        }
        j();
        ValueAnimator valueAnimator2 = this.mAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.setFloatValues(this.mSlidePercent, f11);
            valueAnimator2.start();
        }
    }

    public static /* synthetic */ void setBrightness$default(LightLevelAdjustView lightLevelAdjustView, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        lightLevelAdjustView.setBrightness(i11, z11);
    }

    private final void setMBrightness(int i11) {
        int iIntValue;
        if (i11 >= this.mMaxBrightness) {
            this.mCurrentLevelIndex = this.mLevelList.size() - 1;
            iIntValue = this.mMaxBrightness;
        } else {
            int i12 = this.mMinBrightness;
            if (i11 <= i12) {
                this.mCurrentLevelIndex = 0;
                iIntValue = i12;
            } else {
                int iO = o(this, i11, false, 2, null);
                this.mCurrentLevelIndex = iO;
                iIntValue = this.mLevelList.get(iO).intValue();
            }
        }
        this.mBrightness = iIntValue;
    }

    public static /* synthetic */ void setRange$default(LightLevelAdjustView lightLevelAdjustView, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 1;
        }
        if ((i13 & 2) != 0) {
            i12 = 100;
        }
        lightLevelAdjustView.setRange(i11, i12);
    }

    public final void b(int i11) {
        int iD = d(this, this.mCurrentLevelIndex + i11, false, 2, null);
        this.mCurrentLevelIndex = iD;
        l(this.mLevelList.get(iD).intValue());
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.b(this.mBrightness, this.mSlidePercent);
        }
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
        int iSaveLayer = canvas.saveLayer(null, null);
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
        setMeasuredDimension(i((int) this.mMaxWidth, i11, LightLevelAdjustView$onMeasure$widthSize$1.INSTANCE), Math.max(Math.min(i((int) this.mMinHeight, i12, LightLevelAdjustView$onMeasure$heightSize$1.INSTANCE), (int) this.mMaxHeight), (int) this.mMinHeight));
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
            if (r0 == 0) goto L51
            if (r0 == r2) goto L36
            r3 = 2
            if (r0 == r3) goto L1d
            r5 = 3
            if (r0 == r5) goto L36
            goto L69
        L1d:
            r4.mIsSliding = r2
            float r0 = r4.mLastTouchY
            float r1 = r5.getY()
            float r0 = r0 - r1
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            r4.p(r0)
            float r5 = r5.getY()
            r4.mLastTouchY = r5
            goto L69
        L36:
            r4.mIsSliding = r1
            r5 = 0
            r4.mLastTouchY = r5
            float r5 = r4.mSlidePercent
            int r0 = r4.mMaxBrightness
            float r0 = (float) r0
            float r5 = r5 * r0
            int r5 = (int) r5
            r4.l(r5)
            com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView$a r5 = r4.mListener
            if (r5 == 0) goto L69
            int r0 = r4.mBrightness
            float r1 = r4.mSlidePercent
            r5.b(r0, r1)
            goto L69
        L51:
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r4.mIsClose = r1
            r4.mIsSliding = r2
            float r5 = r5.getY()
            r4.mLastTouchY = r5
            com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView$a r5 = r4.mListener
            if (r5 == 0) goto L69
            r5.a()
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBrightness(int i11, boolean z11) {
        if (this.mIsSliding) {
            return;
        }
        setMBrightness(Math.max(this.mMinBrightness, Math.min(i11, this.mMaxBrightness)));
        float fMax = Math.max(this.mMinPercent, Math.min(this.mBrightness / this.mTotalBrightness, this.mMaxPercent));
        setEnabled(true);
        this.mIsClose = false;
        q(fMax, z11);
    }

    public final void setMSlidePercent(float f11) {
        this.mSlidePercent = f11;
    }

    public final void setOnBrightnessChangeListener(a listener) {
        j.h(listener, "listener");
        this.mListener = listener;
    }

    public final void setRange(@IntRange(from = 1, to = 100) int i11, @IntRange(from = 80, to = 100) int i12) {
        this.constraintLevelIndexRange = h.a(Integer.valueOf(n(i11, true)), Integer.valueOf(n(i12, true)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightLevelAdjustView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightLevelAdjustView(Context context, AttributeSet attributeSet, int i11) {
        int i12;
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f42068i1 = new LinkedHashMap();
        this.mMaxWidth = h(BR.onBoardingViewModel);
        this.mMinHeight = h(240);
        this.mMaxHeight = h(360);
        this.mInnerCornerRadius = h(12);
        float fH = h(4);
        this.mIndicatorLineWidth = fH;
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
        paint3.setStrokeWidth(fH);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        this.mSliderIndicatorPaint = paint3;
        this.mSliderColor = -7532;
        this.mIndicatorColor = ViewCompat.MEASURED_STATE_MASK;
        this.mMinPercent = 0.01f;
        this.mMaxPercent = 1.0f;
        this.mMinBrightness = 1;
        this.mMaxBrightness = 100;
        this.mTotalBrightness = 100;
        this.mSlidePercent = 0.5f;
        this.mBrightness = 1;
        this.step = 4;
        int iM = m((100 - 1) / 4);
        this.mLevelPercent = 1 / iM;
        int i13 = iM + 1;
        ArrayList arrayList = new ArrayList(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            if (i14 == 0) {
                i12 = 1;
            } else if (i14 == iM) {
                i12 = this.mTotalBrightness;
            } else {
                i12 = this.step * i14;
            }
            arrayList.add(Integer.valueOf(i12));
        }
        this.mLevelList = arrayList;
        this.constraintLevelIndexRange = h.a(0, Integer.valueOf(this.mLevelList.size() - 1));
    }

    public /* synthetic */ LightLevelAdjustView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
