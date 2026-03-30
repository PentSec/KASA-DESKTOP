package com.tplink.iot.devicefeature.autooff;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.PlaybackException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CountdownRingwithGuidePointView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0004\"%'*B'\b\u0007\u0012\u0006\u0010S\u001a\u00020R\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u0012\b\b\u0002\u0010V\u001a\u00020\u0013¢\u0006\u0004\bW\u0010XJ\u001c\u0010\u0006\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0017\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\tJ\u0010\u0010\u001a\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0013J\u0010\u0010\u001b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cJ\u0016\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010!\u001a\u00020\u0007R\u0016\u0010$\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u0010/\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010#R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00105R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00105R\u0014\u0010;\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00105R\u0014\u0010=\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u0010(R\u0016\u0010E\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u0010(R\u001c\u0010H\u001a\b\u0018\u00010\u0005R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010L\u001a\b\u0018\u00010IR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010#R\u0018\u0010Q\u001a\u00020\t*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006Z"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView;", "Landroid/view/View;", "", "millisInFuture", "totalMillis", "Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$c;", "h", "Lpf0/j;", "j", "", "percent", "setLightArcPercent", "o", "k", "i", "l", "Landroid/graphics/Canvas;", "canvas", "onDraw", "", "bgColor", "setRingBgColor", "color", "setRingColor", "width", "setRingWidth", "setLightArcColor", "setRemainPercent", "Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$a;", "callback", "setCallback", "remainMillis", "n", "p", "a", "I", "mRingBgColor", "b", "mRingColor", "c", "F", "mRingWidth", "d", "mLightArcColor", "e", "mSmallCircleWidth", "f", "mSmallCircleColor", "g", "mSmallCircleSolidColor", "mSmallCircleRadius", "mSmallCircleOffset", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mBgPaint", "mSmallCirclePaint", "q", "mSmallCircleSolidPaint", "r", "mRingPaint", "s", "mLightArcPaint", "Landroid/graphics/RectF;", "v", "Landroid/graphics/RectF;", "mArcRect", "w", "mRemainPercent", "x", "mLightArcPercent", "y", "Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$c;", "mCountdownTimer", "Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$d;", "z", "Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$d;", "mLightArcCountdownTimer", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mLightArcTimeMillisPerLap", "m", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "H", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CountdownRingwithGuidePointView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int mLightArcTimeMillisPerLap;
    public Map<Integer, View> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private int mRingBgColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private int mRingColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float mRingWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mLightArcColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float mSmallCircleWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mSmallCircleColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mSmallCircleSolidColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float mSmallCircleRadius;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float mSmallCircleOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint mBgPaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Paint mSmallCirclePaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Paint mSmallCircleSolidPaint;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Paint mRingPaint;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Paint mLightArcPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final RectF mArcRect;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @FloatRange(from = 0.0d, to = 1.0d)
    private float mRemainPercent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @FloatRange(from = 0.0d, to = 1.0d)
    private float mLightArcPercent;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private c mCountdownTimer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private d mLightArcCountdownTimer;

    /* JADX INFO: compiled from: CountdownRingwithGuidePointView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$a;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
    }

    /* JADX INFO: compiled from: CountdownRingwithGuidePointView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$d;", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "", "a", "F", "mTotalMillis", "<init>", "(Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class d extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float mTotalMillis;

        public d() {
            super(CountdownRingwithGuidePointView.this.mLightArcTimeMillisPerLap, 50L);
            this.mTotalMillis = CountdownRingwithGuidePointView.this.mLightArcTimeMillisPerLap;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CountdownRingwithGuidePointView.this.setLightArcPercent(0.0f);
            c cVar = CountdownRingwithGuidePointView.this.mCountdownTimer;
            boolean z11 = false;
            if (cVar != null && !cVar.getIsFinished()) {
                z11 = true;
            }
            if (z11) {
                CountdownRingwithGuidePointView.this.o();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            CountdownRingwithGuidePointView.this.setLightArcPercent((j11 / this.mTotalMillis) * 1.0f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownRingwithGuidePointView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public static final /* synthetic */ a c(CountdownRingwithGuidePointView countdownRingwithGuidePointView) {
        countdownRingwithGuidePointView.getClass();
        return null;
    }

    private final c h(long millisInFuture, long totalMillis) {
        return new c(this, millisInFuture, totalMillis, 0L, 4, null);
    }

    private final void i() {
        j();
        k();
    }

    private final void j() {
        c cVar = this.mCountdownTimer;
        if (cVar != null) {
            cVar.cancel();
            this.mCountdownTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        d dVar = this.mLightArcCountdownTimer;
        if (dVar != null) {
            dVar.cancel();
            this.mLightArcCountdownTimer = null;
        }
        setLightArcPercent(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            r6 = this;
            float r0 = r6.mRemainPercent
            r1 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r3 = 1
            r4 = 0
            if (r1 > 0) goto L12
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 > 0) goto L12
            r1 = r3
            goto L13
        L12:
            r1 = r4
        L13:
            if (r1 == 0) goto L18
            r0 = 1000(0x3e8, float:1.401E-42)
            goto L5f
        L18:
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r2 = 1048576000(0x3e800000, float:0.25)
            if (r1 > 0) goto L24
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 > 0) goto L24
            r1 = r3
            goto L25
        L24:
            r1 = r4
        L25:
            r5 = 2000(0x7d0, float:2.803E-42)
            if (r1 == 0) goto L2b
        L29:
            r0 = r5
            goto L5f
        L2b:
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r1 > 0) goto L37
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 > 0) goto L37
            r1 = r3
            goto L38
        L37:
            r1 = r4
        L38:
            if (r1 == 0) goto L3d
            r0 = 3000(0xbb8, float:4.204E-42)
            goto L5f
        L3d:
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r2 = 1061158912(0x3f400000, float:0.75)
            if (r1 > 0) goto L49
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 > 0) goto L49
            r1 = r3
            goto L4a
        L49:
            r1 = r4
        L4a:
            if (r1 == 0) goto L4f
            r0 = 4000(0xfa0, float:5.605E-42)
            goto L5f
        L4f:
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 > 0) goto L5a
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L5a
            goto L5b
        L5a:
            r3 = r4
        L5b:
            if (r3 == 0) goto L29
            r0 = 5000(0x1388, float:7.006E-42)
        L5f:
            r6.mLightArcTimeMillisPerLap = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devicefeature.autooff.CountdownRingwithGuidePointView.l():void");
    }

    private final float m(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        k();
        d dVar = new d();
        dVar.start();
        this.mLightArcCountdownTimer = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLightArcPercent(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.mLightArcPercent = Math.max(0.0f, Math.min(f11, 1.0f));
        invalidate();
    }

    public final void n(long j11, long j12) {
        setRingColor(Color.parseColor("#21CBB4"));
        i();
        if (j11 <= 0 || j12 <= 0) {
            setRemainPercent(0.0f);
            return;
        }
        if (j12 < j11) {
            setRemainPercent(1.0f);
            return;
        }
        setRemainPercent(j11 / j12);
        c cVarH = h(j11, j12);
        cVarH.start();
        this.mCountdownTimer = cVarH;
        d dVar = new d();
        dVar.start();
        this.mLightArcCountdownTimer = dVar;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) - this.mSmallCircleRadius;
        canvas.drawCircle(width, height, fMin, this.mBgPaint);
        float f11 = this.mRemainPercent * 360.0f;
        this.mArcRect.set(width - fMin, height - fMin, width + fMin, height + fMin);
        canvas.drawArc(this.mArcRect, -90.0f, f11, false, this.mRingPaint);
        c cVar = this.mCountdownTimer;
        if ((cVar == null || cVar.getIsFinished()) ? false : true) {
            float f12 = this.mLightArcPercent * 360.0f;
            if (0.0f <= f12 && f12 <= ((float) 30) + f11) {
                canvas.drawArc(this.mArcRect, Math.min(f12, f11) - 90.0f, -(f12 <= f11 ? Math.min(f12, 30.0f) : Math.min(30 - (f12 - f11), f11)), false, this.mLightArcPaint);
            }
        }
        double dAbs = (float) Math.abs(((double) (((this.mRemainPercent * 360.0f) + this.mSmallCircleOffset) / 180)) * 3.141592653589793d);
        float fAbs = Math.abs((((float) Math.sin(dAbs)) * fMin) + width);
        float fAbs2 = Math.abs(height - (((float) Math.cos(dAbs)) * fMin));
        canvas.drawCircle(fAbs, fAbs2, this.mSmallCircleRadius, this.mSmallCirclePaint);
        canvas.drawCircle(fAbs, fAbs2, this.mSmallCircleRadius - this.mSmallCircleWidth, this.mSmallCircleSolidPaint);
    }

    public final void p() {
        i();
        invalidate();
    }

    public final void setCallback(a callback) {
        j.h(callback, "callback");
    }

    public final void setLightArcColor(@ColorInt int i11) {
        this.mLightArcColor = i11;
        this.mLightArcPaint.setColor(i11);
        invalidate();
    }

    public final void setRemainPercent(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        this.mRemainPercent = Math.max(0.0f, Math.min(f11, 1.0f));
        invalidate();
    }

    public final void setRingBgColor(@ColorInt int i11) {
        this.mRingBgColor = i11;
        this.mBgPaint.setColor(i11);
        invalidate();
    }

    public final void setRingColor(@ColorInt int i11) {
        this.mRingColor = i11;
        this.mRingPaint.setColor(i11);
        invalidate();
    }

    public final void setRingWidth(float f11) {
        this.mRingWidth = f11;
        this.mBgPaint.setStrokeWidth(f11);
        this.mRingPaint.setStrokeWidth(f11);
        this.mLightArcPaint.setStrokeWidth(f11);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownRingwithGuidePointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownRingwithGuidePointView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.B = new LinkedHashMap();
        this.mRingBgColor = -1118482;
        this.mRingColor = -16711681;
        this.mRingWidth = m(6);
        this.mLightArcColor = 989855743;
        this.mSmallCircleWidth = m(1);
        this.mSmallCircleColor = -7829368;
        this.mSmallCircleSolidColor = -1;
        this.mSmallCircleRadius = m(14);
        this.mSmallCircleOffset = 0.7f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.CountdownRingwithGuidePointView);
        this.mRingBgColor = typedArrayObtainStyledAttributes.getColor(5, -1118482);
        this.mRingColor = typedArrayObtainStyledAttributes.getColor(6, -16711681);
        this.mRingWidth = typedArrayObtainStyledAttributes.getDimension(7, this.mRingWidth);
        this.mSmallCircleWidth = typedArrayObtainStyledAttributes.getDimension(3, this.mSmallCircleWidth);
        this.mSmallCircleColor = typedArrayObtainStyledAttributes.getColor(0, -7829368);
        this.mSmallCircleSolidColor = typedArrayObtainStyledAttributes.getColor(2, -1);
        this.mSmallCircleRadius = typedArrayObtainStyledAttributes.getDimension(1, this.mSmallCircleRadius);
        this.mLightArcColor = typedArrayObtainStyledAttributes.getColor(4, 989855743);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.mRingBgColor);
        paint.setStrokeWidth(this.mRingWidth);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        this.mBgPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.mSmallCircleColor);
        paint2.setStrokeWidth(this.mSmallCircleWidth);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStyle(Paint.Style.STROKE);
        this.mSmallCirclePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(this.mSmallCircleSolidColor);
        paint3.setStyle(Paint.Style.FILL);
        this.mSmallCircleSolidPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(this.mRingColor);
        paint4.setStrokeWidth(this.mRingWidth);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setStyle(Paint.Style.STROKE);
        this.mRingPaint = paint4;
        Paint paint5 = new Paint();
        paint5.setAntiAlias(true);
        paint5.setColor(this.mLightArcColor);
        paint5.setStrokeWidth(this.mRingWidth);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setMaskFilter(new BlurMaskFilter(48.0f, BlurMaskFilter.Blur.INNER));
        this.mLightArcPaint = paint5;
        this.mArcRect = new RectF();
        this.mRemainPercent = 1.0f;
        this.mLightArcPercent = 1.0f;
        this.mLightArcTimeMillisPerLap = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
    }

    /* JADX INFO: compiled from: CountdownRingwithGuidePointView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\b\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView$c;", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "Lpf0/j;", "onTick", "onFinish", "", "a", "F", "mTotalMillis", "", "<set-?>", "b", "Z", "()Z", "isFinished", "millisInFuture", "totalMillis", "countDownInterval", "<init>", "(Lcom/tplink/iot/devicefeature/autooff/CountdownRingwithGuidePointView;JJJ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class c extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float mTotalMillis;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean isFinished;

        public c(long j11, long j12, long j13) {
            super(j11, j13);
            this.mTotalMillis = j12;
            this.isFinished = true;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsFinished() {
            return this.isFinished;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CountdownRingwithGuidePointView.this.setRemainPercent(0.0f);
            this.isFinished = true;
            CountdownRingwithGuidePointView.this.k();
            CountdownRingwithGuidePointView.c(CountdownRingwithGuidePointView.this);
            qb0.a.q("CountdownRingView", "MyCountdownTimer onFinish");
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            this.isFinished = false;
            CountdownRingwithGuidePointView.this.setRemainPercent(j11 / this.mTotalMillis);
            CountdownRingwithGuidePointView.this.l();
        }

        public /* synthetic */ c(CountdownRingwithGuidePointView countdownRingwithGuidePointView, long j11, long j12, long j13, int i11, kotlin.jvm.internal.f fVar) {
            this(j11, j12, (i11 & 4) != 0 ? 100L : j13);
        }
    }

    public /* synthetic */ CountdownRingwithGuidePointView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
